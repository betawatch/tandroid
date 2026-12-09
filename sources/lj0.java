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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class lj0 implements ej0 {
    public static final s89 k;
    public static xw8 l;
    public static lj0 m;
    public static boolean n;
    public static NumberFormat o;
    public final dj0 d;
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
        h33 h33Var = new h33();
        h33Var.b = "subs";
        h33Var.a = "telegram_premium";
        k = h33Var.a();
    }

    public lj0(Context context) {
        dj0 iwdVar;
        nk nkVar = new nk(context);
        nkVar.a = new yje();
        nkVar.c = this;
        if (context == null) {
            jh6.j("Please provide a valid Context.");
            throw null;
        }
        if (((lj0) nkVar.c) == null) {
            jh6.j("Please provide a valid listener for purchases updates.");
            throw null;
        }
        if (((yje) nkVar.a) == null) {
            jh6.j("Pending purchases for one-time products must be supported.");
            throw null;
        }
        ((yje) nkVar.a).getClass();
        lj0 lj0Var = (lj0) nkVar.c;
        yje yjeVar = (yje) nkVar.a;
        if (lj0Var != null) {
            lj0 lj0Var2 = (lj0) nkVar.c;
            iwdVar = nkVar.a() ? new iwd(yjeVar, context, lj0Var2, nkVar) : new dj0(yjeVar, context, lj0Var2, nkVar);
        } else {
            iwdVar = nkVar.a() ? new iwd(yjeVar, context, nkVar) : new dj0(yjeVar, context, nkVar);
        }
        this.d = iwdVar;
    }

    public static String f(String str, int i, long j, boolean z) {
        if (str == null || str.isEmpty()) {
            return String.valueOf(j);
        }
        if ("TON".equalsIgnoreCase(str)) {
            return "TON " + (j / 1.0E9d);
        }
        if ("XTR".equalsIgnoreCase(str)) {
            return "XTR ".concat(kh6.E(j, ','));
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

    public static lj0 h() {
        lj0 lj0Var = m;
        if (lj0Var != null) {
            return lj0Var;
        }
        lj0 lj0Var2 = new lj0(a.b);
        m = lj0Var2;
        return lj0Var2;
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
        dv7.e().m(dv7.o5, new Object[0]);
    }

    @Override // ej0
    public final void a(pj0 pj0Var) {
        mf4.b("Billing: Setup finished with result " + pj0Var);
        if (pj0Var.a != 0) {
            if (this.g) {
                return;
            }
            r();
            return;
        }
        this.g = false;
        this.j = 3;
        try {
            o(Collections.singletonList(k), new hj0(this, (byte) 1));
        } catch (Exception e) {
            mf4.g(e, true);
        }
        byte b = 2;
        p("inapp", new hj0(this, b));
        p("subs", new hj0(this, b));
        ArrayList arrayList = this.i;
        if (arrayList.isEmpty()) {
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            bm.f3((Runnable) arrayList.get(i));
        }
        arrayList.clear();
    }

    @Override // ej0
    public final void b() {
        mf4.b("Billing: Service disconnected");
        int i = this.g ? 15000 : 5000;
        this.g = true;
        bm.g3(new gj0(this, (byte) 1), i);
    }

    public final void c(String str, vv2 vv2Var) {
        this.a.put(str, vv2Var);
    }

    public final void d(Purchase purchase, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, Runnable runnable) {
        if ((inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiftCode) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiveaway) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentAuthCode)) {
            mf4.b("BillingController consumeGiftPurchase " + inputStorePaymentPurpose + " " + purchase.a() + " " + purchase.b());
            String b = purchase.b();
            if (b == null) {
                jh6.j("Purchase token must be set");
                return;
            }
            sv2 sv2Var = new sv2((byte) 0);
            sv2Var.b = b;
            this.d.a(sv2Var, new cf((Object) inputStorePaymentPurpose, (Object) purchase, (Object) runnable, (byte) 4));
        }
    }

    public final String e(long j, String str) {
        return f(str, g(str), j, false);
    }

    public final int g(String str) {
        HashMap hashMap = this.c;
        rj0.a(hashMap);
        return ((Integer) Map.-EL.getOrDefault(hashMap, str, 0)).intValue();
    }

    public final boolean j() {
        dj0 dj0Var = this.d;
        dj0Var.getClass();
        return dj0Var.o();
    }

    public final void k(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list) {
        l(activity, k5Var, inputStorePaymentPurpose, list, null, false);
    }

    public final void l(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, nj0 nj0Var, boolean z) {
        if (!j() || activity == null) {
            return;
        }
        if (((inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift)) && !z) {
            mf4.b("BillingController.launchBillingFlow, checking consumables");
            p("inapp", new ei(this, activity, k5Var, inputStorePaymentPurpose, list, nj0Var));
            return;
        }
        if (z) {
            mf4.b("BillingController.launchBillingFlow, consumables checked, launching flow...");
        }
        boolean o2 = njc.h(k5Var.a).o();
        int i = k5Var.a;
        boolean z2 = false;
        String encodeToString = o2 ? Base64.encodeToString(String.valueOf(njc.h(i).e()).getBytes(xl1.a), 0) : Base64.encodeToString(op9.k(i, "account-").getBytes(xl1.a), 0);
        long nextLong = Utilities.b.nextLong();
        mf4.b("BillingUtilities.savePurpose id=" + nextLong + " paymentPurpose=" + inputStorePaymentPurpose);
        SerializedData serializedData = new SerializedData(8);
        serializedData.writeInt64(nextLong);
        String f = Utilities.f(serializedData.toByteArray());
        serializedData.cleanup();
        mf4.b("BillingUtilities.savePurpose id_hex=" + f + " paymentPurpose=" + inputStorePaymentPurpose);
        qj0 qj0Var = new qj0();
        qj0Var.b = nextLong;
        qj0Var.a = 1;
        qj0Var.c = inputStorePaymentPurpose;
        SerializedData serializedData2 = new SerializedData(qj0Var.getObjectSize());
        qj0Var.serializeToStream(serializedData2);
        String f2 = Utilities.f(serializedData2.toByteArray());
        serializedData2.cleanup();
        nj0 nj0Var2 = null;
        if (qj0Var.getObjectSize() > 28) {
            mf4.b("BillingUtilities.savePurpose: sending short version, original size is " + qj0Var.getObjectSize() + " bytes");
            qj0Var.a = 0;
            qj0Var.c = null;
        }
        SerializedData serializedData3 = new SerializedData(qj0Var.getObjectSize());
        qj0Var.serializeToStream(serializedData3);
        String f3 = Utilities.f(serializedData3.toByteArray());
        serializedData3.cleanup();
        a.b.getSharedPreferences("purchases", 0).edit().putString(f, f2).apply();
        mf4.b("BillingUtilities.savePurpose: saved {" + f2 + "} under " + f);
        StringBuilder sb = new StringBuilder("BillingUtilities.savePurpose: but sending {");
        sb.append(f3);
        sb.append("}");
        mf4.b(sb.toString());
        sd3 sd3Var = new sd3();
        sd3Var.b = (byte) 0;
        sd3Var.a = true;
        ArrayList arrayList = new ArrayList(list);
        if (nj0Var != null) {
            sd3Var = new sd3();
            sd3Var.c = (String) nj0Var.b;
            sd3Var.b = nj0Var.a;
        }
        dj0 dj0Var = this.d;
        boolean isEmpty = arrayList.isEmpty();
        if (isEmpty) {
            jh6.j("Details of the products must be provided.");
            return;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((mj0) obj) == null) {
                jh6.j("ProductDetailsParams cannot be null.");
                return;
            }
        }
        oj0 oj0Var = new oj0();
        if (!isEmpty && !((mj0) arrayList.get(0)).a.b.optString("packageName").isEmpty()) {
            z2 = true;
        }
        oj0Var.b = z2;
        oj0Var.a = encodeToString;
        oj0Var.c = f3;
        boolean isEmpty2 = TextUtils.isEmpty((String) sd3Var.c);
        if (sd3Var.a || !isEmpty2) {
            nj0Var2 = new nj0();
            nj0Var2.b = (String) sd3Var.c;
            nj0Var2.a = sd3Var.b;
        } else {
            jh6.j("Old SKU purchase information(token/id) or original external transaction id must be provided.");
        }
        oj0Var.d = nj0Var2;
        oj0Var.f = new ArrayList();
        oj0Var.e = btd.p(arrayList);
        int i3 = dj0Var.b(activity, oj0Var).a;
        if (i3 != 0) {
            StringBuilder sb2 = new StringBuilder("Billing: Launch Error: ");
            sb2.append(i3);
            sb2.append(", ");
            sb2.append(encodeToString);
            sb2.append(", ");
            op9.s(f3, sb2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x017f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(pj0 pj0Var, List list, final wx6 wx6Var) {
        byte b;
        int i;
        lj0 lj0Var;
        TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose;
        k5 a;
        n58 n58Var;
        k5 k5Var;
        lj0 lj0Var2 = this;
        final pj0 pj0Var2 = pj0Var;
        mf4.b("Billing: Purchases updated: " + pj0Var2 + ", " + list);
        int i2 = pj0Var2.a;
        byte b2 = 0;
        int i3 = 1;
        if (i2 != 0) {
            if (i2 == 1) {
                TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
                TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
                tL_inputAppEvent.time = ConnectionsManager.getInstance(njc.t0).getCurrentTime();
                tL_inputAppEvent.type = "premium.promo_screen_fail";
                tL_inputAppEvent.data = new TLRPC.TL_jsonNull();
                tL_help_saveAppLog.events.add(tL_inputAppEvent);
                ConnectionsManager.getInstance(njc.t0).sendRequest(tL_help_saveAppLog, new wg2(b2));
            }
            Runnable runnable = lj0Var2.h;
            if (runnable != null) {
                runnable.run();
                lj0Var2.h = null;
            }
            if (wx6Var != null) {
                wx6Var.run();
                return;
            }
            return;
        }
        if (list == null || list.isEmpty()) {
            if (wx6Var != null) {
                wx6Var.run();
                return;
            }
            return;
        }
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        final AtomicInteger atomicInteger2 = new AtomicInteger(0);
        lj0Var2.e = null;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final Purchase purchase = (Purchase) it.next();
            ArrayList c = purchase.c();
            JSONObject jSONObject = purchase.c;
            if (c.contains("telegram_premium")) {
                lj0Var2.e = purchase.a();
                lj0Var2.f = purchase.b();
            }
            String b3 = purchase.b();
            Set set = lj0Var2.b;
            if (set.contains(b3)) {
                b = b2;
                i = i3;
                lj0Var = lj0Var2;
                mf4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is already requesting...");
            } else if (jSONObject.optInt("purchaseState", i3) != 4) {
                String optString = jSONObject.optString("obfuscatedAccountId");
                String optString2 = jSONObject.optString("obfuscatedProfileId");
                j5 j5Var = (optString == null && optString2 == null) ? null : new j5(optString, optString2, b2);
                if (j5Var == null) {
                    mf4.b("Billing: Extract payload. No AccountIdentifiers");
                } else {
                    String str = j5Var.b;
                    String str2 = j5Var.c;
                    if (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) {
                        mf4.b("Billing: Extract payload. Empty AccountIdentifiers");
                    } else {
                        try {
                            inputStorePaymentPurpose = rj0.b(str2);
                        } catch (Exception e) {
                            mf4.e("Billing: Extract payload, failed to get purpose", e);
                            inputStorePaymentPurpose = null;
                        }
                        String str3 = new String(Base64.decode(str, b2), xl1.a);
                        mf4.b("Billing: Extract payload. obfuscatedAccountIdString=".concat(str3));
                        if (str3.startsWith("account-")) {
                            try {
                                a = k5.a(Integer.parseInt(str3.substring(8)));
                            } catch (Exception e2) {
                                mf4.e("Billing: Extract Payload", e2);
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
                                if (njc.h(k5Var.a).e() == parseLong) {
                                    break;
                                } else {
                                    i4++;
                                }
                            }
                            if (k5Var == null) {
                                mf4.b("Billing: Extract payload. AccountInstance not found, accountId=" + parseLong);
                            } else {
                                a = k5Var;
                            }
                        }
                        n58Var = new n58(a, inputStorePaymentPurpose);
                        if (n58Var != null) {
                            Object obj = n58Var.a;
                            Object obj2 = n58Var.b;
                            if (obj != null && obj2 != null) {
                                if (jSONObject.optBoolean("acknowledged", true)) {
                                    lj0Var = this;
                                    mf4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased and acknowledged: consuming");
                                    atomicInteger.incrementAndGet();
                                    b = 0;
                                    lj0Var.d(purchase, (TLRPC.InputStorePaymentPurpose) obj2, new jj0(atomicInteger2, atomicInteger, wx6Var, b));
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
                                    mf4.b(sb.toString());
                                    set.add(purchase.b());
                                    final TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = new TLRPC.TL_payments_assignPlayMarketTransaction();
                                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                    tL_payments_assignPlayMarketTransaction.receipt = tL_dataJSON;
                                    tL_dataJSON.data = purchase.a;
                                    tL_payments_assignPlayMarketTransaction.purpose = (TLRPC.InputStorePaymentPurpose) obj2;
                                    final de[] deVarArr = new de[1];
                                    bm.f3(new fj0(deVarArr, (byte) 0));
                                    atomicInteger.incrementAndGet();
                                    int i6 = tL_payments_assignPlayMarketTransaction.purpose instanceof TLRPC.TL_inputStorePaymentAuthCode ? 65608 : 65600;
                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                                    RequestDelegate requestDelegate = new RequestDelegate() { // from class: ij0
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            lj0 lj0Var3 = lj0.this;
                                            de[] deVarArr2 = deVarArr;
                                            Purchase purchase2 = purchase;
                                            TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction2 = tL_payments_assignPlayMarketTransaction;
                                            k5 k5Var3 = k5Var2;
                                            pj0 pj0Var3 = pj0Var2;
                                            AtomicInteger atomicInteger3 = atomicInteger2;
                                            AtomicInteger atomicInteger4 = atomicInteger;
                                            wx6 wx6Var2 = wx6Var;
                                            bm.f3(new fj0(deVarArr2, (byte) 1));
                                            lj0Var3.b.remove(purchase2.b());
                                            if (!(tLObject instanceof TLRPC.Updates)) {
                                                StringBuilder sb2 = new StringBuilder("BillingController.onPurchasesUpdatedInternal: ");
                                                sb2.append(purchase2.a());
                                                sb2.append(" purchase is purchased and failed to assign: ");
                                                op9.s(tL_error == null ? null : tL_error.text, sb2);
                                                Runnable runnable2 = lj0Var3.h;
                                                if (runnable2 != null) {
                                                    runnable2.run();
                                                    lj0Var3.h = null;
                                                }
                                                if (tL_error != null) {
                                                    dv7.e().m(dv7.p5, tL_payments_assignPlayMarketTransaction2, tL_error);
                                                }
                                                bm.f3(new jj0(atomicInteger3, atomicInteger4, wx6Var2, (byte) 2));
                                                return;
                                            }
                                            mf4.b("BillingController.onPurchasesUpdatedInternal: " + purchase2.a() + " purchase is purchased and now assigned");
                                            if (tL_payments_assignPlayMarketTransaction2.purpose instanceof TLRPC.TL_inputStorePaymentAuthCode) {
                                                ArrayList z0 = xi7.z0((TLRPC.Updates) tLObject, TL_update.TL_updateSentPhoneCode.class);
                                                int size = z0.size();
                                                int i7 = 0;
                                                while (i7 < size) {
                                                    Object obj3 = z0.get(i7);
                                                    i7++;
                                                    bm.f3(new wx6(k5Var3, tL_payments_assignPlayMarketTransaction2, (TL_update.TL_updateSentPhoneCode) obj3, (byte) 18));
                                                }
                                            }
                                            xi7.s1(k5Var3.a).Z3((TLRPC.Updates) tLObject, false);
                                            ArrayList c2 = purchase2.c();
                                            int size2 = c2.size();
                                            int i8 = 0;
                                            while (i8 < size2) {
                                                Object obj4 = c2.get(i8);
                                                i8++;
                                                vv2 vv2Var = (vv2) lj0Var3.a.remove((String) obj4);
                                                if (vv2Var != null) {
                                                    vv2Var.accept(pj0Var3);
                                                }
                                            }
                                            lj0Var3.d(purchase2, tL_payments_assignPlayMarketTransaction2.purpose, new jj0(atomicInteger3, atomicInteger4, wx6Var2, (byte) 1));
                                            JSONObject jSONObject2 = purchase2.c;
                                            String optString3 = jSONObject2.optString("obfuscatedAccountId");
                                            String optString4 = jSONObject2.optString("obfuscatedProfileId");
                                            String str4 = ((optString3 == null && optString4 == null) ? null : new j5(optString3, optString4, (byte) 0)).c;
                                            try {
                                                mf4.b("BillingUtilities.clearPurpose: got {" + str4 + "}");
                                                SerializedData serializedData = new SerializedData(Utilities.v(str4));
                                                qj0 a2 = qj0.a(serializedData.readInt32(true), serializedData);
                                                SerializedData serializedData2 = new SerializedData(8);
                                                serializedData2.writeInt64(a2.b);
                                                String f = Utilities.f(serializedData2.toByteArray());
                                                serializedData2.cleanup();
                                                mf4.b("BillingUtilities.clearPurpose: id_hex = ".concat(f));
                                                a.b.getSharedPreferences("purchases", 0).edit().remove(f).apply();
                                            } catch (Exception e3) {
                                                mf4.g(e3, true);
                                            }
                                        }
                                    };
                                    lj0Var = this;
                                    connectionsManager.sendRequest(tL_payments_assignPlayMarketTransaction, requestDelegate, i6);
                                    b = 0;
                                }
                                i = 1;
                            }
                        }
                        mf4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased, but failed to extract saved payload");
                        lj0Var2 = this;
                        b2 = (byte) 0;
                        i3 = 1;
                        pj0Var2 = pj0Var;
                    }
                }
                n58Var = null;
                if (n58Var != null) {
                }
                mf4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased, but failed to extract saved payload");
                lj0Var2 = this;
                b2 = (byte) 0;
                i3 = 1;
                pj0Var2 = pj0Var;
            } else {
                b = b2;
                lj0Var = lj0Var2;
                StringBuilder sb2 = new StringBuilder("BillingController.onPurchasesUpdatedInternal: ");
                sb2.append(purchase.a());
                sb2.append(" purchase is (state=");
                i = 1;
                sb2.append(jSONObject.optInt("purchaseState", 1) != 4 ? 1 : 2);
                sb2.append("), (isAcknowledged=");
                sb2.append(jSONObject.optBoolean("acknowledged", true));
                op9.s(")", sb2);
            }
            lj0Var2 = lj0Var;
            i3 = i;
            b2 = b;
            pj0Var2 = pj0Var;
        }
        if (atomicInteger.get() != 0 || wx6Var == null) {
            return;
        }
        wx6Var.run();
    }

    public final void n(pj0 pj0Var, List list) {
        mf4.b("Billing: Query product details finished " + pj0Var + ", " + list);
        byte b = 0;
        if (pj0Var.a != 0) {
            r();
            int i = this.j - 1;
            this.j = i;
            if (i > 0) {
                bm.g3(new gj0(this, b), i == 2 ? 1000L : 10000L);
                return;
            }
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            xw8 xw8Var = (xw8) it.next();
            if (xw8Var.c.equals("telegram_premium")) {
                l = xw8Var;
            }
        }
        if (l == null) {
            r();
            return;
        }
        boolean z = n;
        int i2 = dv7.o5;
        if (z) {
            n = false;
            dv7.e().m(i2, new Object[0]);
        }
        dv7.e().m(i2, new Object[0]);
    }

    public final void o(List list, kj0 kj0Var) {
        if (!j()) {
            bqb.d("Billing: Controller should be ready for this call!");
            return;
        }
        wl8 wl8Var = new wl8((byte) 5, false);
        if (list == null || list.isEmpty()) {
            jh6.j("Product list cannot be empty.");
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            s89 s89Var = (s89) it.next();
            if (!"play_pass_subs".equals(s89Var.b)) {
                hashSet.add(s89Var.b);
            }
        }
        if (hashSet.size() > 1) {
            jh6.j("All products should be of the same product type.");
            return;
        }
        btd p = btd.p(list);
        wl8Var.b = p;
        if (p == null) {
            jh6.j("Product list must be set to a non empty list.");
            return;
        }
        this.d.c(new n19(wl8Var), new lh0(kj0Var, (byte) 2));
    }

    public final void p(String str, r69 r69Var) {
        dj0 dj0Var = this.d;
        dj0Var.getClass();
        if (dj0.f(new mid(dj0Var, r69Var, str), 30000L, new iw4((Object) dj0Var, (Object) r69Var, (byte) 18), dj0Var.r(), dj0Var.e()) == null) {
            pj0 u = dj0Var.u();
            dj0Var.y(25, 9, u);
            psd psdVar = btd.b;
            r69Var.a(u, jvd.e);
        }
    }

    public final void q() {
        if (j()) {
            return;
        }
        try {
            rj0.a(this.c);
            if (o21.b()) {
                return;
            }
            this.d.d(this);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
