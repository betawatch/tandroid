// default package

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.android.billingclient.api.Purchase;
import j$.util.Map;
import j$.util.concurrent.ConcurrentHashMap;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Currency;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class mj0 implements fj0 {
    public static final j89 k;
    public static ow8 l;
    public static mj0 m;
    public static boolean n;
    public static NumberFormat o;
    public final ej0 d;
    public String e;
    public String f;
    public boolean g;
    public Runnable h;
    public final HashMap a = new HashMap();
    public final Set b = Collections.newSetFromMap(new ConcurrentHashMap());
    public final HashMap c = new HashMap();
    public final ArrayList i = new ArrayList();
    public int j = 0;

    static {
        f33 f33Var = new f33();
        f33Var.b = "subs";
        f33Var.a = "telegram_premium";
        k = f33Var.a();
    }

    public mj0(Context context) {
        ej0 bwdVar;
        mk mkVar = new mk(context);
        mkVar.a = new rje();
        mkVar.c = this;
        if (context == null) {
            ih6.i("Please provide a valid Context.");
            throw null;
        }
        if (((mj0) mkVar.c) == null) {
            ih6.i("Please provide a valid listener for purchases updates.");
            throw null;
        }
        if (((rje) mkVar.a) == null) {
            ih6.i("Pending purchases for one-time products must be supported.");
            throw null;
        }
        ((rje) mkVar.a).getClass();
        mj0 mj0Var = (mj0) mkVar.c;
        rje rjeVar = (rje) mkVar.a;
        if (mj0Var != null) {
            mj0 mj0Var2 = (mj0) mkVar.c;
            bwdVar = mkVar.a() ? new bwd(rjeVar, context, mj0Var2, mkVar) : new ej0(rjeVar, context, mj0Var2, mkVar);
        } else {
            bwdVar = mkVar.a() ? new bwd(rjeVar, context, mkVar) : new ej0(rjeVar, context, mkVar);
        }
        this.d = bwdVar;
    }

    public static String f(String str, int i, long j, boolean z) {
        if (str == null || str.isEmpty()) {
            return String.valueOf(j);
        }
        if ("TON".equalsIgnoreCase(str)) {
            return "TON " + (j / 1.0E9d);
        }
        if ("XTR".equalsIgnoreCase(str)) {
            return "XTR ".concat(jh6.E(j, ','));
        }
        Currency currency = Currency.getInstance(str);
        if (currency == null) {
            return j + " " + str;
        }
        NumberFormat numberFormat = o;
        if (numberFormat == null) {
            numberFormat = NumberFormat.getCurrencyInstance();
            o = numberFormat;
        }
        numberFormat.setCurrency(currency);
        if (z) {
            o.setMaximumFractionDigits(0);
            o.setMinimumFractionDigits(0);
            return o.format(Math.round(j / Math.pow(10.0d, i)));
        }
        int defaultFractionDigits = currency.getDefaultFractionDigits();
        o.setMinimumFractionDigits(defaultFractionDigits);
        o.setMaximumFractionDigits(defaultFractionDigits);
        return o.format(j / Math.pow(10.0d, i));
    }

    public static mj0 h() {
        mj0 mj0Var = m;
        if (mj0Var != null) {
            return mj0Var;
        }
        mj0 mj0Var2 = new mj0(a.b);
        m = mj0Var2;
        return mj0Var2;
    }

    public static String i(int i) {
        if (i == 12) {
            return "NETWORK_ERROR";
        }
        switch (i) {
            case -3:
                return "SERVICE_TIMEOUT";
            case -2:
                return "FEATURE_NOT_SUPPORTED";
            case -1:
                return "SERVICE_DISCONNECTED";
            case 0:
                return "OK";
            case 1:
                return "USER_CANCELED";
            case 2:
                return "SERVICE_UNAVAILABLE";
            case 3:
                return "BILLING_UNAVAILABLE";
            case 4:
                return "ITEM_UNAVAILABLE";
            case 5:
                return "DEVELOPER_ERROR";
            case 6:
                return "ERROR";
            case 7:
                return "ITEM_ALREADY_OWNED";
            case 8:
                return "ITEM_NOT_OWNED";
            default:
                return "BILLING_UNKNOWN_ERROR";
        }
    }

    public static void r() {
        if (n) {
            return;
        }
        n = true;
        ru7.e().m(ru7.o5, new Object[0]);
    }

    @Override // fj0
    public final void a(qj0 qj0Var) {
        lf4.b("Billing: Setup finished with result " + qj0Var);
        if (qj0Var.a != 0) {
            if (this.g) {
                return;
            }
            r();
            return;
        }
        this.g = false;
        this.j = 3;
        try {
            o(Collections.singletonList(k), new ij0(this, (byte) 1));
        } catch (Exception e) {
            lf4.g(e, true);
        }
        byte b = 2;
        p("inapp", new ij0(this, b));
        p("subs", new ij0(this, b));
        ArrayList arrayList = this.i;
        if (arrayList.isEmpty()) {
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            am.f3((Runnable) arrayList.get(i));
        }
        arrayList.clear();
    }

    @Override // fj0
    public final void b() {
        lf4.b("Billing: Service disconnected");
        int i = this.g ? 15000 : 5000;
        this.g = true;
        am.g3(new hj0(this, (byte) 1), i);
    }

    public final void c(String str, tv2 tv2Var) {
        this.a.put(str, tv2Var);
    }

    public final void d(Purchase purchase, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, Runnable runnable) {
        if ((inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiftCode) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiveaway) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentAuthCode)) {
            lf4.b("BillingController consumeGiftPurchase " + inputStorePaymentPurpose + " " + purchase.a() + " " + purchase.b());
            String b = purchase.b();
            if (b == null) {
                ih6.i("Purchase token must be set");
                return;
            }
            qv2 qv2Var = new qv2((byte) 0);
            qv2Var.b = b;
            this.d.a(qv2Var, new bf((Object) inputStorePaymentPurpose, (Object) purchase, (Object) runnable, (byte) 4));
        }
    }

    public final String e(long j, String str) {
        return f(str, g(str), j, false);
    }

    public final int g(String str) {
        HashMap hashMap = this.c;
        sj0.a(hashMap);
        return ((Integer) Map.-EL.getOrDefault(hashMap, str, 0)).intValue();
    }

    public final boolean j() {
        ej0 ej0Var = this.d;
        ej0Var.getClass();
        return ej0Var.o();
    }

    public final void k(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list) {
        l(activity, k5Var, inputStorePaymentPurpose, list, null, false);
    }

    public final void l(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, oj0 oj0Var, boolean z) {
        if (!j() || activity == null) {
            return;
        }
        if (((inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift)) && !z) {
            lf4.b("BillingController.launchBillingFlow, checking consumables");
            p("inapp", new di(this, activity, k5Var, inputStorePaymentPurpose, list, oj0Var));
            return;
        }
        if (z) {
            lf4.b("BillingController.launchBillingFlow, consumables checked, launching flow...");
        }
        boolean o2 = djc.h(k5Var.a).o();
        int i = k5Var.a;
        boolean z2 = false;
        String encodeToString = o2 ? Base64.encodeToString(String.valueOf(djc.h(i).e()).getBytes(ul1.a), 0) : Base64.encodeToString(gp9.k(i, "account-").getBytes(ul1.a), 0);
        long nextLong = Utilities.b.nextLong();
        lf4.b("BillingUtilities.savePurpose id=" + nextLong + " paymentPurpose=" + inputStorePaymentPurpose);
        SerializedData serializedData = new SerializedData(8);
        serializedData.writeInt64(nextLong);
        String f = Utilities.f(serializedData.toByteArray());
        serializedData.cleanup();
        lf4.b("BillingUtilities.savePurpose id_hex=" + f + " paymentPurpose=" + inputStorePaymentPurpose);
        rj0 rj0Var = new rj0();
        rj0Var.b = nextLong;
        rj0Var.a = 1;
        rj0Var.c = inputStorePaymentPurpose;
        SerializedData serializedData2 = new SerializedData(rj0Var.getObjectSize());
        rj0Var.serializeToStream(serializedData2);
        String f2 = Utilities.f(serializedData2.toByteArray());
        serializedData2.cleanup();
        oj0 oj0Var2 = null;
        if (rj0Var.getObjectSize() > 28) {
            lf4.b("BillingUtilities.savePurpose: sending short version, original size is " + rj0Var.getObjectSize() + " bytes");
            rj0Var.a = 0;
            rj0Var.c = null;
        }
        SerializedData serializedData3 = new SerializedData(rj0Var.getObjectSize());
        rj0Var.serializeToStream(serializedData3);
        String f3 = Utilities.f(serializedData3.toByteArray());
        serializedData3.cleanup();
        a.b.getSharedPreferences("purchases", 0).edit().putString(f, f2).apply();
        lf4.b("BillingUtilities.savePurpose: saved {" + f2 + "} under " + f);
        StringBuilder sb = new StringBuilder("BillingUtilities.savePurpose: but sending {");
        sb.append(f3);
        sb.append("}");
        lf4.b(sb.toString());
        qd3 qd3Var = new qd3();
        qd3Var.b = (byte) 0;
        qd3Var.a = true;
        ArrayList arrayList = new ArrayList(list);
        if (oj0Var != null) {
            qd3Var = new qd3();
            qd3Var.c = (String) oj0Var.b;
            qd3Var.b = oj0Var.a;
        }
        ej0 ej0Var = this.d;
        boolean isEmpty = arrayList.isEmpty();
        if (isEmpty) {
            ih6.i("Details of the products must be provided.");
            return;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((nj0) obj) == null) {
                ih6.i("ProductDetailsParams cannot be null.");
                return;
            }
        }
        pj0 pj0Var = new pj0();
        if (!isEmpty && !((nj0) arrayList.get(0)).a.b.optString("packageName").isEmpty()) {
            z2 = true;
        }
        pj0Var.b = z2;
        pj0Var.a = encodeToString;
        pj0Var.c = f3;
        boolean isEmpty2 = TextUtils.isEmpty((String) qd3Var.c);
        if (qd3Var.a || !isEmpty2) {
            oj0Var2 = new oj0();
            oj0Var2.b = (String) qd3Var.c;
            oj0Var2.a = qd3Var.b;
        } else {
            ih6.i("Old SKU purchase information(token/id) or original external transaction id must be provided.");
        }
        pj0Var.d = oj0Var2;
        pj0Var.f = new ArrayList();
        pj0Var.e = vsd.p(arrayList);
        int i3 = ej0Var.b(activity, pj0Var).a;
        if (i3 != 0) {
            StringBuilder sb2 = new StringBuilder("Billing: Launch Error: ");
            sb2.append(i3);
            sb2.append(", ");
            sb2.append(encodeToString);
            sb2.append(", ");
            gp9.s(f3, sb2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x017f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(qj0 qj0Var, List list, final kx6 kx6Var) {
        byte b;
        int i;
        mj0 mj0Var;
        TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose;
        k5 a;
        c58 c58Var;
        k5 k5Var;
        mj0 mj0Var2 = this;
        final qj0 qj0Var2 = qj0Var;
        lf4.b("Billing: Purchases updated: " + qj0Var2 + ", " + list);
        int i2 = qj0Var2.a;
        byte b2 = 0;
        int i3 = 1;
        if (i2 != 0) {
            if (i2 == 1) {
                TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
                TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
                tL_inputAppEvent.time = ConnectionsManager.getInstance(djc.t0).getCurrentTime();
                tL_inputAppEvent.type = "premium.promo_screen_fail";
                tL_inputAppEvent.data = new TLRPC.TL_jsonNull();
                tL_help_saveAppLog.events.add(tL_inputAppEvent);
                ConnectionsManager.getInstance(djc.t0).sendRequest(tL_help_saveAppLog, new vg2(b2));
            }
            Runnable runnable = mj0Var2.h;
            if (runnable != null) {
                runnable.run();
                mj0Var2.h = null;
            }
            if (kx6Var != null) {
                kx6Var.run();
                return;
            }
            return;
        }
        if (list == null || list.isEmpty()) {
            if (kx6Var != null) {
                kx6Var.run();
                return;
            }
            return;
        }
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        final AtomicInteger atomicInteger2 = new AtomicInteger(0);
        mj0Var2.e = null;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final Purchase purchase = (Purchase) it.next();
            ArrayList c = purchase.c();
            JSONObject jSONObject = purchase.c;
            if (c.contains("telegram_premium")) {
                mj0Var2.e = purchase.a();
                mj0Var2.f = purchase.b();
            }
            String b3 = purchase.b();
            Set set = mj0Var2.b;
            if (set.contains(b3)) {
                b = b2;
                i = i3;
                mj0Var = mj0Var2;
                lf4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is already requesting...");
            } else if (jSONObject.optInt("purchaseState", i3) != 4) {
                String optString = jSONObject.optString("obfuscatedAccountId");
                String optString2 = jSONObject.optString("obfuscatedProfileId");
                j5 j5Var = (optString == null && optString2 == null) ? null : new j5(optString, optString2, b2);
                if (j5Var == null) {
                    lf4.b("Billing: Extract payload. No AccountIdentifiers");
                } else {
                    String str = j5Var.b;
                    String str2 = j5Var.c;
                    if (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) {
                        lf4.b("Billing: Extract payload. Empty AccountIdentifiers");
                    } else {
                        try {
                            inputStorePaymentPurpose = sj0.b(str2);
                        } catch (Exception e) {
                            lf4.e("Billing: Extract payload, failed to get purpose", e);
                            inputStorePaymentPurpose = null;
                        }
                        String str3 = new String(Base64.decode(str, b2), ul1.a);
                        lf4.b("Billing: Extract payload. obfuscatedAccountIdString=".concat(str3));
                        if (str3.startsWith("account-")) {
                            try {
                                a = k5.a(Integer.parseInt(str3.substring(8)));
                            } catch (Exception e2) {
                                lf4.e("Billing: Extract Payload", e2);
                            }
                        } else {
                            long parseLong = Long.parseLong(str3);
                            int i4 = 0;
                            while (true) {
                                if (i4 >= 4) {
                                    k5Var = null;
                                    break;
                                }
                                k5Var = k5.a(i4);
                                if (djc.h(k5Var.a).e() == parseLong) {
                                    break;
                                } else {
                                    i4++;
                                }
                            }
                            if (k5Var == null) {
                                lf4.b("Billing: Extract payload. AccountInstance not found, accountId=" + parseLong);
                            } else {
                                a = k5Var;
                            }
                        }
                        c58Var = new c58(a, inputStorePaymentPurpose);
                        if (c58Var != null) {
                            Object obj = c58Var.a;
                            Object obj2 = c58Var.b;
                            if (obj != null && obj2 != null) {
                                if (jSONObject.optBoolean("acknowledged", true)) {
                                    mj0Var = this;
                                    lf4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased and acknowledged: consuming");
                                    atomicInteger.incrementAndGet();
                                    b = 0;
                                    mj0Var.d(purchase, (TLRPC.InputStorePaymentPurpose) obj2, new kj0(atomicInteger2, atomicInteger, kx6Var, b));
                                } else {
                                    StringBuilder sb = new StringBuilder("BillingController.onPurchasesUpdatedInternal: ");
                                    sb.append(purchase.a());
                                    sb.append(" purchase is purchased and not acknowledged: assigning (accountId=");
                                    final k5 k5Var2 = (k5) obj;
                                    int i5 = k5Var2.a;
                                    sb.append(i5);
                                    sb.append(") (purpose=");
                                    sb.append(obj2);
                                    sb.append(")");
                                    lf4.b(sb.toString());
                                    set.add(purchase.b());
                                    final TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = new TLRPC.TL_payments_assignPlayMarketTransaction();
                                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                    tL_payments_assignPlayMarketTransaction.receipt = tL_dataJSON;
                                    tL_dataJSON.data = purchase.a;
                                    tL_payments_assignPlayMarketTransaction.purpose = (TLRPC.InputStorePaymentPurpose) obj2;
                                    final ce[] ceVarArr = new ce[1];
                                    am.f3(new gj0(ceVarArr, (byte) 0));
                                    atomicInteger.incrementAndGet();
                                    int i6 = tL_payments_assignPlayMarketTransaction.purpose instanceof TLRPC.TL_inputStorePaymentAuthCode ? 65608 : 65600;
                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                                    RequestDelegate requestDelegate = new RequestDelegate() { // from class: jj0
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            mj0 mj0Var3 = mj0.this;
                                            ce[] ceVarArr2 = ceVarArr;
                                            Purchase purchase2 = purchase;
                                            TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction2 = tL_payments_assignPlayMarketTransaction;
                                            k5 k5Var3 = k5Var2;
                                            qj0 qj0Var3 = qj0Var2;
                                            AtomicInteger atomicInteger3 = atomicInteger2;
                                            AtomicInteger atomicInteger4 = atomicInteger;
                                            kx6 kx6Var2 = kx6Var;
                                            am.f3(new gj0(ceVarArr2, (byte) 1));
                                            mj0Var3.b.remove(purchase2.b());
                                            if (!(tLObject instanceof TLRPC.Updates)) {
                                                StringBuilder sb2 = new StringBuilder("BillingController.onPurchasesUpdatedInternal: ");
                                                sb2.append(purchase2.a());
                                                sb2.append(" purchase is purchased and failed to assign: ");
                                                gp9.s(tL_error == null ? null : tL_error.text, sb2);
                                                Runnable runnable2 = mj0Var3.h;
                                                if (runnable2 != null) {
                                                    runnable2.run();
                                                    mj0Var3.h = null;
                                                }
                                                if (tL_error != null) {
                                                    ru7.e().m(ru7.p5, tL_payments_assignPlayMarketTransaction2, tL_error);
                                                }
                                                am.f3(new kj0(atomicInteger3, atomicInteger4, kx6Var2, (byte) 2));
                                                return;
                                            }
                                            lf4.b("BillingController.onPurchasesUpdatedInternal: " + purchase2.a() + " purchase is purchased and now assigned");
                                            if (tL_payments_assignPlayMarketTransaction2.purpose instanceof TLRPC.TL_inputStorePaymentAuthCode) {
                                                ArrayList z0 = li7.z0((TLRPC.Updates) tLObject, TL_update.TL_updateSentPhoneCode.class);
                                                int size = z0.size();
                                                int i7 = 0;
                                                while (i7 < size) {
                                                    Object obj3 = z0.get(i7);
                                                    i7++;
                                                    am.f3(new kx6(k5Var3, tL_payments_assignPlayMarketTransaction2, (TL_update.TL_updateSentPhoneCode) obj3, (byte) 17));
                                                }
                                            }
                                            li7.s1(k5Var3.a).Z3((TLRPC.Updates) tLObject, false);
                                            ArrayList c2 = purchase2.c();
                                            int size2 = c2.size();
                                            int i8 = 0;
                                            while (i8 < size2) {
                                                Object obj4 = c2.get(i8);
                                                i8++;
                                                tv2 tv2Var = (tv2) mj0Var3.a.remove((String) obj4);
                                                if (tv2Var != null) {
                                                    tv2Var.accept(qj0Var3);
                                                }
                                            }
                                            mj0Var3.d(purchase2, tL_payments_assignPlayMarketTransaction2.purpose, new kj0(atomicInteger3, atomicInteger4, kx6Var2, (byte) 1));
                                            JSONObject jSONObject2 = purchase2.c;
                                            String optString3 = jSONObject2.optString("obfuscatedAccountId");
                                            String optString4 = jSONObject2.optString("obfuscatedProfileId");
                                            String str4 = ((optString3 == null && optString4 == null) ? null : new j5(optString3, optString4, (byte) 0)).c;
                                            try {
                                                lf4.b("BillingUtilities.clearPurpose: got {" + str4 + "}");
                                                SerializedData serializedData = new SerializedData(Utilities.v(str4));
                                                rj0 a2 = rj0.a(serializedData.readInt32(true), serializedData);
                                                SerializedData serializedData2 = new SerializedData(8);
                                                serializedData2.writeInt64(a2.b);
                                                String f = Utilities.f(serializedData2.toByteArray());
                                                serializedData2.cleanup();
                                                lf4.b("BillingUtilities.clearPurpose: id_hex = ".concat(f));
                                                a.b.getSharedPreferences("purchases", 0).edit().remove(f).apply();
                                            } catch (Exception e3) {
                                                lf4.g(e3, true);
                                            }
                                        }
                                    };
                                    mj0Var = this;
                                    connectionsManager.sendRequest(tL_payments_assignPlayMarketTransaction, requestDelegate, i6);
                                    b = 0;
                                }
                                i = 1;
                            }
                        }
                        lf4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased, but failed to extract saved payload");
                        mj0Var2 = this;
                        b2 = (byte) 0;
                        i3 = 1;
                        qj0Var2 = qj0Var;
                    }
                }
                c58Var = null;
                if (c58Var != null) {
                }
                lf4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased, but failed to extract saved payload");
                mj0Var2 = this;
                b2 = (byte) 0;
                i3 = 1;
                qj0Var2 = qj0Var;
            } else {
                b = b2;
                mj0Var = mj0Var2;
                StringBuilder sb2 = new StringBuilder("BillingController.onPurchasesUpdatedInternal: ");
                sb2.append(purchase.a());
                sb2.append(" purchase is (state=");
                i = 1;
                sb2.append(jSONObject.optInt("purchaseState", 1) != 4 ? 1 : 2);
                sb2.append("), (isAcknowledged=");
                sb2.append(jSONObject.optBoolean("acknowledged", true));
                gp9.s(")", sb2);
            }
            mj0Var2 = mj0Var;
            i3 = i;
            b2 = b;
            qj0Var2 = qj0Var;
        }
        if (atomicInteger.get() != 0 || kx6Var == null) {
            return;
        }
        kx6Var.run();
    }

    public final void n(qj0 qj0Var, List list) {
        lf4.b("Billing: Query product details finished " + qj0Var + ", " + list);
        byte b = 0;
        if (qj0Var.a != 0) {
            r();
            int i = this.j - 1;
            this.j = i;
            if (i > 0) {
                am.g3(new hj0(this, b), i == 2 ? 1000L : 10000L);
                return;
            }
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ow8 ow8Var = (ow8) it.next();
            if (ow8Var.c.equals("telegram_premium")) {
                l = ow8Var;
            }
        }
        if (l == null) {
            r();
            return;
        }
        boolean z = n;
        int i2 = ru7.o5;
        if (z) {
            n = false;
            ru7.e().m(i2, new Object[0]);
        }
        ru7.e().m(i2, new Object[0]);
    }

    public final void o(List list, lj0 lj0Var) {
        if (!j()) {
            xpb.d("Billing: Controller should be ready for this call!");
            return;
        }
        tf8 tf8Var = new tf8((byte) 8);
        if (list == null || list.isEmpty()) {
            ih6.i("Product list cannot be empty.");
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            j89 j89Var = (j89) it.next();
            if (!"play_pass_subs".equals(j89Var.b)) {
                hashSet.add(j89Var.b);
            }
        }
        if (hashSet.size() > 1) {
            ih6.i("All products should be of the same product type.");
            return;
        }
        vsd p = vsd.p(list);
        tf8Var.b = p;
        if (p == null) {
            ih6.i("Product list must be set to a non empty list.");
            return;
        }
        this.d.c(new fu8(tf8Var), new mh0(lj0Var, (byte) 2));
    }

    public final void p(String str, h69 h69Var) {
        ej0 ej0Var = this.d;
        ej0Var.getClass();
        if (ej0.f(new eid(ej0Var, h69Var, str), 30000L, new gw4((Object) ej0Var, (Object) h69Var, (byte) 18), ej0Var.r(), ej0Var.e()) == null) {
            qj0 u = ej0Var.u();
            ej0Var.y(25, 9, u);
            jsd jsdVar = vsd.b;
            h69Var.a(u, dvd.e);
        }
    }

    public final void q() {
        if (j()) {
            return;
        }
        try {
            sj0.a(this.c);
            if (o21.b()) {
                return;
            }
            this.d.d(this);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
