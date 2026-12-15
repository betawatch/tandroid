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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class mj0 implements fj0 {
    public static final n99 k;
    public static rx8 l;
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
        s33 s33Var = new s33();
        s33Var.b = "subs";
        s33Var.a = "telegram_premium";
        k = s33Var.a();
    }

    public mj0(Context context) {
        ej0 dydVar;
        nk nkVar = new nk(context);
        nkVar.a = new ule();
        nkVar.c = this;
        if (context == null) {
            gi6.j("Please provide a valid Context.");
            throw null;
        }
        if (((mj0) nkVar.c) == null) {
            gi6.j("Please provide a valid listener for purchases updates.");
            throw null;
        }
        if (((ule) nkVar.a) == null) {
            gi6.j("Pending purchases for one-time products must be supported.");
            throw null;
        }
        ((ule) nkVar.a).getClass();
        mj0 mj0Var = (mj0) nkVar.c;
        ule uleVar = (ule) nkVar.a;
        if (mj0Var != null) {
            mj0 mj0Var2 = (mj0) nkVar.c;
            dydVar = nkVar.a() ? new dyd(uleVar, context, mj0Var2, nkVar) : new ej0(uleVar, context, mj0Var2, nkVar);
        } else {
            dydVar = nkVar.a() ? new dyd(uleVar, context, nkVar) : new ej0(uleVar, context, nkVar);
        }
        this.d = dydVar;
    }

    public static String f(String str, int i, long j, boolean z) {
        if (str == null || str.isEmpty()) {
            return String.valueOf(j);
        }
        if ("TON".equalsIgnoreCase(str)) {
            return "TON " + (j / 1.0E9d);
        }
        if ("XTR".equalsIgnoreCase(str)) {
            return "XTR ".concat(hi6.E(j, ','));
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
        rv7.e().m(rv7.o5, new Object[0]);
    }

    @Override // fj0
    public final void a(qj0 qj0Var) {
        bg4.b("Billing: Setup finished with result " + qj0Var);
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
            bg4.g(e, true);
        }
        byte b = 2;
        p("inapp", new ij0(this, b));
        p("subs", new ij0(this, b));
        ArrayList arrayList = this.i;
        if (arrayList.isEmpty()) {
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            bm.f3((Runnable) arrayList.get(i));
        }
        arrayList.clear();
    }

    @Override // fj0
    public final void b() {
        bg4.b("Billing: Service disconnected");
        int i = this.g ? 15000 : 5000;
        this.g = true;
        bm.g3(new hj0(this, (byte) 1), i);
    }

    public final void c(String str, fw2 fw2Var) {
        this.a.put(str, fw2Var);
    }

    public final void d(Purchase purchase, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, Runnable runnable) {
        if ((inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiftCode) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiveaway) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentAuthCode)) {
            bg4.b("BillingController consumeGiftPurchase " + inputStorePaymentPurpose + " " + purchase.a() + " " + purchase.b());
            String b = purchase.b();
            if (b == null) {
                gi6.j("Purchase token must be set");
                return;
            }
            cw2 cw2Var = new cw2();
            cw2Var.a = b;
            this.d.a(cw2Var, new cf((Object) inputStorePaymentPurpose, (Object) purchase, (Object) runnable, (byte) 4));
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
            bg4.b("BillingController.launchBillingFlow, checking consumables");
            p("inapp", new ei(this, activity, k5Var, inputStorePaymentPurpose, list, oj0Var));
            return;
        }
        if (z) {
            bg4.b("BillingController.launchBillingFlow, consumables checked, launching flow...");
        }
        boolean o2 = dlc.h(k5Var.a).o();
        int i = k5Var.a;
        boolean z2 = false;
        String encodeToString = o2 ? Base64.encodeToString(String.valueOf(dlc.h(i).e()).getBytes(xl1.a), 0) : Base64.encodeToString(ps9.j(i, "account-").getBytes(xl1.a), 0);
        long nextLong = Utilities.b.nextLong();
        bg4.b("BillingUtilities.savePurpose id=" + nextLong + " paymentPurpose=" + inputStorePaymentPurpose);
        SerializedData serializedData = new SerializedData(8);
        serializedData.writeInt64(nextLong);
        String f = Utilities.f(serializedData.toByteArray());
        serializedData.cleanup();
        bg4.b("BillingUtilities.savePurpose id_hex=" + f + " paymentPurpose=" + inputStorePaymentPurpose);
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
            bg4.b("BillingUtilities.savePurpose: sending short version, original size is " + rj0Var.getObjectSize() + " bytes");
            rj0Var.a = 0;
            rj0Var.c = null;
        }
        SerializedData serializedData3 = new SerializedData(rj0Var.getObjectSize());
        rj0Var.serializeToStream(serializedData3);
        String f3 = Utilities.f(serializedData3.toByteArray());
        serializedData3.cleanup();
        a.b.getSharedPreferences("purchases", 0).edit().putString(f, f2).apply();
        bg4.b("BillingUtilities.savePurpose: saved {" + f2 + "} under " + f);
        StringBuilder sb = new StringBuilder("BillingUtilities.savePurpose: but sending {");
        sb.append(f3);
        sb.append("}");
        bg4.b(sb.toString());
        ee3 ee3Var = new ee3();
        ee3Var.b = (byte) 0;
        ee3Var.a = true;
        ArrayList arrayList = new ArrayList(list);
        if (oj0Var != null) {
            ee3Var = new ee3();
            ee3Var.c = (String) oj0Var.b;
            ee3Var.b = oj0Var.a;
        }
        ej0 ej0Var = this.d;
        boolean isEmpty = arrayList.isEmpty();
        if (isEmpty) {
            gi6.j("Details of the products must be provided.");
            return;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((nj0) obj) == null) {
                gi6.j("ProductDetailsParams cannot be null.");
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
        boolean isEmpty2 = TextUtils.isEmpty((String) ee3Var.c);
        if (ee3Var.a || !isEmpty2) {
            oj0Var2 = new oj0();
            oj0Var2.b = (String) ee3Var.c;
            oj0Var2.a = ee3Var.b;
        } else {
            gi6.j("Old SKU purchase information(token/id) or original external transaction id must be provided.");
        }
        pj0Var.d = oj0Var2;
        pj0Var.f = new ArrayList();
        pj0Var.e = wud.p(arrayList);
        int i3 = ej0Var.b(activity, pj0Var).a;
        if (i3 != 0) {
            StringBuilder sb2 = new StringBuilder("Billing: Launch Error: ");
            sb2.append(i3);
            sb2.append(", ");
            sb2.append(encodeToString);
            sb2.append(", ");
            ps9.r(f3, sb2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x017f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(qj0 qj0Var, List list, final iy6 iy6Var) {
        byte b;
        int i;
        mj0 mj0Var;
        TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose;
        k5 a;
        g68 g68Var;
        k5 k5Var;
        mj0 mj0Var2 = this;
        final qj0 qj0Var2 = qj0Var;
        bg4.b("Billing: Purchases updated: " + qj0Var2 + ", " + list);
        int i2 = qj0Var2.a;
        byte b2 = 0;
        int i3 = 1;
        if (i2 != 0) {
            if (i2 == 1) {
                TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
                TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
                tL_inputAppEvent.time = ConnectionsManager.getInstance(dlc.t0).getCurrentTime();
                tL_inputAppEvent.type = "premium.promo_screen_fail";
                tL_inputAppEvent.data = new TLRPC.TL_jsonNull();
                tL_help_saveAppLog.events.add(tL_inputAppEvent);
                ConnectionsManager.getInstance(dlc.t0).sendRequest(tL_help_saveAppLog, new eh2(b2));
            }
            Runnable runnable = mj0Var2.h;
            if (runnable != null) {
                runnable.run();
                mj0Var2.h = null;
            }
            if (iy6Var != null) {
                iy6Var.run();
                return;
            }
            return;
        }
        if (list == null || list.isEmpty()) {
            if (iy6Var != null) {
                iy6Var.run();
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
                bg4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is already requesting...");
            } else if (jSONObject.optInt("purchaseState", i3) != 4) {
                String optString = jSONObject.optString("obfuscatedAccountId");
                String optString2 = jSONObject.optString("obfuscatedProfileId");
                j5 j5Var = (optString == null && optString2 == null) ? null : new j5(optString, optString2, b2);
                if (j5Var == null) {
                    bg4.b("Billing: Extract payload. No AccountIdentifiers");
                } else {
                    String str = j5Var.b;
                    String str2 = j5Var.c;
                    if (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) {
                        bg4.b("Billing: Extract payload. Empty AccountIdentifiers");
                    } else {
                        try {
                            inputStorePaymentPurpose = sj0.b(str2);
                        } catch (Exception e) {
                            bg4.e("Billing: Extract payload, failed to get purpose", e);
                            inputStorePaymentPurpose = null;
                        }
                        String str3 = new String(Base64.decode(str, b2), xl1.a);
                        bg4.b("Billing: Extract payload. obfuscatedAccountIdString=".concat(str3));
                        if (str3.startsWith("account-")) {
                            try {
                                a = k5.a(Integer.parseInt(str3.substring(8)));
                            } catch (Exception e2) {
                                bg4.e("Billing: Extract Payload", e2);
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
                                if (dlc.h(k5Var.a).e() == parseLong) {
                                    break;
                                } else {
                                    i4++;
                                }
                            }
                            if (k5Var == null) {
                                bg4.b("Billing: Extract payload. AccountInstance not found, accountId=" + parseLong);
                            } else {
                                a = k5Var;
                            }
                        }
                        g68Var = new g68(a, inputStorePaymentPurpose);
                        if (g68Var != null) {
                            Object obj = g68Var.a;
                            Object obj2 = g68Var.b;
                            if (obj != null && obj2 != null) {
                                if (jSONObject.optBoolean("acknowledged", true)) {
                                    mj0Var = this;
                                    bg4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased and acknowledged: consuming");
                                    atomicInteger.incrementAndGet();
                                    b = 0;
                                    mj0Var.d(purchase, (TLRPC.InputStorePaymentPurpose) obj2, new kj0(atomicInteger2, atomicInteger, iy6Var, b));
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
                                    bg4.b(sb.toString());
                                    set.add(purchase.b());
                                    final TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = new TLRPC.TL_payments_assignPlayMarketTransaction();
                                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                    tL_payments_assignPlayMarketTransaction.receipt = tL_dataJSON;
                                    tL_dataJSON.data = purchase.a;
                                    tL_payments_assignPlayMarketTransaction.purpose = (TLRPC.InputStorePaymentPurpose) obj2;
                                    final de[] deVarArr = new de[1];
                                    bm.f3(new gj0(deVarArr, (byte) 0));
                                    atomicInteger.incrementAndGet();
                                    int i6 = tL_payments_assignPlayMarketTransaction.purpose instanceof TLRPC.TL_inputStorePaymentAuthCode ? 65608 : 65600;
                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                                    RequestDelegate requestDelegate = new RequestDelegate() { // from class: jj0
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            mj0 mj0Var3 = mj0.this;
                                            de[] deVarArr2 = deVarArr;
                                            Purchase purchase2 = purchase;
                                            TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction2 = tL_payments_assignPlayMarketTransaction;
                                            k5 k5Var3 = k5Var2;
                                            qj0 qj0Var3 = qj0Var2;
                                            AtomicInteger atomicInteger3 = atomicInteger2;
                                            AtomicInteger atomicInteger4 = atomicInteger;
                                            iy6 iy6Var2 = iy6Var;
                                            bm.f3(new gj0(deVarArr2, (byte) 1));
                                            mj0Var3.b.remove(purchase2.b());
                                            if (!(tLObject instanceof TLRPC.Updates)) {
                                                StringBuilder sb2 = new StringBuilder("BillingController.onPurchasesUpdatedInternal: ");
                                                sb2.append(purchase2.a());
                                                sb2.append(" purchase is purchased and failed to assign: ");
                                                ps9.r(tL_error == null ? null : tL_error.text, sb2);
                                                Runnable runnable2 = mj0Var3.h;
                                                if (runnable2 != null) {
                                                    runnable2.run();
                                                    mj0Var3.h = null;
                                                }
                                                if (tL_error != null) {
                                                    rv7.e().m(rv7.p5, tL_payments_assignPlayMarketTransaction2, tL_error);
                                                }
                                                bm.f3(new kj0(atomicInteger3, atomicInteger4, iy6Var2, (byte) 2));
                                                return;
                                            }
                                            bg4.b("BillingController.onPurchasesUpdatedInternal: " + purchase2.a() + " purchase is purchased and now assigned");
                                            if (tL_payments_assignPlayMarketTransaction2.purpose instanceof TLRPC.TL_inputStorePaymentAuthCode) {
                                                ArrayList z0 = lj7.z0((TLRPC.Updates) tLObject, TL_update.TL_updateSentPhoneCode.class);
                                                int size = z0.size();
                                                int i7 = 0;
                                                while (i7 < size) {
                                                    Object obj3 = z0.get(i7);
                                                    i7++;
                                                    bm.f3(new iy6(k5Var3, tL_payments_assignPlayMarketTransaction2, (TL_update.TL_updateSentPhoneCode) obj3, (byte) 17));
                                                }
                                            }
                                            lj7.s1(k5Var3.a).Z3((TLRPC.Updates) tLObject, false);
                                            ArrayList c2 = purchase2.c();
                                            int size2 = c2.size();
                                            int i8 = 0;
                                            while (i8 < size2) {
                                                Object obj4 = c2.get(i8);
                                                i8++;
                                                fw2 fw2Var = (fw2) mj0Var3.a.remove((String) obj4);
                                                if (fw2Var != null) {
                                                    fw2Var.accept(qj0Var3);
                                                }
                                            }
                                            mj0Var3.d(purchase2, tL_payments_assignPlayMarketTransaction2.purpose, new kj0(atomicInteger3, atomicInteger4, iy6Var2, (byte) 1));
                                            JSONObject jSONObject2 = purchase2.c;
                                            String optString3 = jSONObject2.optString("obfuscatedAccountId");
                                            String optString4 = jSONObject2.optString("obfuscatedProfileId");
                                            String str4 = ((optString3 == null && optString4 == null) ? null : new j5(optString3, optString4, (byte) 0)).c;
                                            try {
                                                bg4.b("BillingUtilities.clearPurpose: got {" + str4 + "}");
                                                SerializedData serializedData = new SerializedData(Utilities.v(str4));
                                                rj0 a2 = rj0.a(serializedData.readInt32(true), serializedData);
                                                SerializedData serializedData2 = new SerializedData(8);
                                                serializedData2.writeInt64(a2.b);
                                                String f = Utilities.f(serializedData2.toByteArray());
                                                serializedData2.cleanup();
                                                bg4.b("BillingUtilities.clearPurpose: id_hex = ".concat(f));
                                                a.b.getSharedPreferences("purchases", 0).edit().remove(f).apply();
                                            } catch (Exception e3) {
                                                bg4.g(e3, true);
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
                        bg4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased, but failed to extract saved payload");
                        mj0Var2 = this;
                        b2 = (byte) 0;
                        i3 = 1;
                        qj0Var2 = qj0Var;
                    }
                }
                g68Var = null;
                if (g68Var != null) {
                }
                bg4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased, but failed to extract saved payload");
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
                ps9.r(")", sb2);
            }
            mj0Var2 = mj0Var;
            i3 = i;
            b2 = b;
            qj0Var2 = qj0Var;
        }
        if (atomicInteger.get() != 0 || iy6Var == null) {
            return;
        }
        iy6Var.run();
    }

    public final void n(qj0 qj0Var, List list) {
        bg4.b("Billing: Query product details finished " + qj0Var + ", " + list);
        byte b = 0;
        if (qj0Var.a != 0) {
            r();
            int i = this.j - 1;
            this.j = i;
            if (i > 0) {
                bm.g3(new hj0(this, b), i == 2 ? 1000L : 10000L);
                return;
            }
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            rx8 rx8Var = (rx8) it.next();
            if (rx8Var.c.equals("telegram_premium")) {
                l = rx8Var;
            }
        }
        if (l == null) {
            r();
            return;
        }
        boolean z = n;
        int i2 = rv7.o5;
        if (z) {
            n = false;
            rv7.e().m(i2, new Object[0]);
        }
        rv7.e().m(i2, new Object[0]);
    }

    public final void o(List list, lj0 lj0Var) {
        if (!j()) {
            prb.b("Billing: Controller should be ready for this call!");
            return;
        }
        kx8 kx8Var = new kx8((byte) 4);
        if (list == null || list.isEmpty()) {
            gi6.j("Product list cannot be empty.");
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            n99 n99Var = (n99) it.next();
            if (!"play_pass_subs".equals(n99Var.b)) {
                hashSet.add(n99Var.b);
            }
        }
        if (hashSet.size() > 1) {
            gi6.j("All products should be of the same product type.");
            return;
        }
        wud p = wud.p(list);
        kx8Var.b = p;
        if (p == null) {
            gi6.j("Product list must be set to a non empty list.");
            return;
        }
        this.d.c(new zz8(kx8Var), new mh0(lj0Var, (byte) 2));
    }

    public final void p(String str, l79 l79Var) {
        ej0 ej0Var = this.d;
        ej0Var.getClass();
        if (ej0.f(new hkd(ej0Var, l79Var, str), 30000L, new vw4((Object) ej0Var, (Object) l79Var, (byte) 18), ej0Var.r(), ej0Var.e()) == null) {
            qj0 u = ej0Var.u();
            ej0Var.y(25, 9, u);
            kud kudVar = wud.b;
            l79Var.a(u, exd.e);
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
            bg4.g(e, true);
        }
    }
}
