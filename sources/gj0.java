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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class gj0 implements zi0 {
    public static final m79 k;
    public static sv8 l;
    public static gj0 m;
    public static boolean n;
    public static NumberFormat o;
    public final yi0 d;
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
        b33 b33Var = new b33();
        b33Var.b = "subs";
        b33Var.a = "telegram_premium";
        k = b33Var.a();
    }

    public gj0(Context context) {
        yi0 pvdVar;
        hk hkVar = new hk(context);
        hkVar.a = new fje();
        hkVar.c = this;
        if (context == null) {
            eg6.i("Please provide a valid Context.");
            throw null;
        }
        if (((gj0) hkVar.c) == null) {
            eg6.i("Please provide a valid listener for purchases updates.");
            throw null;
        }
        if (((fje) hkVar.a) == null) {
            eg6.i("Pending purchases for one-time products must be supported.");
            throw null;
        }
        ((fje) hkVar.a).getClass();
        gj0 gj0Var = (gj0) hkVar.c;
        fje fjeVar = (fje) hkVar.a;
        if (gj0Var != null) {
            gj0 gj0Var2 = (gj0) hkVar.c;
            pvdVar = hkVar.a() ? new pvd(fjeVar, context, gj0Var2, hkVar) : new yi0(fjeVar, context, gj0Var2, hkVar);
        } else {
            pvdVar = hkVar.a() ? new pvd(fjeVar, context, hkVar) : new yi0(fjeVar, context, hkVar);
        }
        this.d = pvdVar;
    }

    public static String f(String str, int i, long j, boolean z) {
        if (str == null || str.isEmpty()) {
            return String.valueOf(j);
        }
        if ("TON".equalsIgnoreCase(str)) {
            return "TON " + (j / 1.0E9d);
        }
        if ("XTR".equalsIgnoreCase(str)) {
            return "XTR ".concat(fg6.E(j, ','));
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

    public static gj0 h() {
        gj0 gj0Var = m;
        if (gj0Var != null) {
            return gj0Var;
        }
        gj0 gj0Var2 = new gj0(a.b);
        m = gj0Var2;
        return gj0Var2;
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
        yt7.e().m(yt7.o5, new Object[0]);
    }

    @Override // zi0
    public final void a(kj0 kj0Var) {
        if4.b("Billing: Setup finished with result " + kj0Var);
        if (kj0Var.a != 0) {
            if (this.g) {
                return;
            }
            r();
            return;
        }
        this.g = false;
        this.j = 3;
        try {
            o(Collections.singletonList(k), new cj0(this, (byte) 1));
        } catch (Exception e) {
            if4.g(e, true);
        }
        byte b = 2;
        p("inapp", new cj0(this, b));
        p("subs", new cj0(this, b));
        ArrayList arrayList = this.i;
        if (arrayList.isEmpty()) {
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            ul.e3((Runnable) arrayList.get(i));
        }
        arrayList.clear();
    }

    @Override // zi0
    public final void b() {
        if4.b("Billing: Service disconnected");
        int i = this.g ? 15000 : 5000;
        this.g = true;
        ul.f3(new bj0(this, (byte) 1), i);
    }

    public final void c(String str, pv2 pv2Var) {
        this.a.put(str, pv2Var);
    }

    public final void d(Purchase purchase, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, Runnable runnable) {
        if ((inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiftCode) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiveaway) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentAuthCode)) {
            if4.b("BillingController consumeGiftPurchase " + inputStorePaymentPurpose + " " + purchase.a() + " " + purchase.b());
            String b = purchase.b();
            if (b == null) {
                eg6.i("Purchase token must be set");
                return;
            }
            mv2 mv2Var = new mv2();
            mv2Var.a = b;
            this.d.a(mv2Var, new we((Object) inputStorePaymentPurpose, (Object) purchase, (Object) runnable, (byte) 4));
        }
    }

    public final String e(long j, String str) {
        return f(str, g(str), j, false);
    }

    public final int g(String str) {
        HashMap hashMap = this.c;
        mj0.a(hashMap);
        return ((Integer) Map.-EL.getOrDefault(hashMap, str, 0)).intValue();
    }

    public final boolean j() {
        yi0 yi0Var = this.d;
        yi0Var.getClass();
        return yi0Var.o();
    }

    public final void k(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list) {
        l(activity, k5Var, inputStorePaymentPurpose, list, null, false);
    }

    public final void l(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, ij0 ij0Var, boolean z) {
        if (!j() || activity == null) {
            return;
        }
        if (((inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift)) && !z) {
            if4.b("BillingController.launchBillingFlow, checking consumables");
            p("inapp", new yh(this, activity, k5Var, inputStorePaymentPurpose, list, ij0Var));
            return;
        }
        if (z) {
            if4.b("BillingController.launchBillingFlow, consumables checked, launching flow...");
        }
        boolean o2 = uic.h(k5Var.a).o();
        int i = k5Var.a;
        boolean z2 = false;
        String encodeToString = o2 ? Base64.encodeToString(String.valueOf(uic.h(i).e()).getBytes(sl1.a), 0) : Base64.encodeToString(to9.k(i, "account-").getBytes(sl1.a), 0);
        long nextLong = Utilities.b.nextLong();
        if4.b("BillingUtilities.savePurpose id=" + nextLong + " paymentPurpose=" + inputStorePaymentPurpose);
        SerializedData serializedData = new SerializedData(8);
        serializedData.writeInt64(nextLong);
        String f = Utilities.f(serializedData.toByteArray());
        serializedData.cleanup();
        if4.b("BillingUtilities.savePurpose id_hex=" + f + " paymentPurpose=" + inputStorePaymentPurpose);
        lj0 lj0Var = new lj0();
        lj0Var.b = nextLong;
        lj0Var.a = 1;
        lj0Var.c = inputStorePaymentPurpose;
        SerializedData serializedData2 = new SerializedData(lj0Var.getObjectSize());
        lj0Var.serializeToStream(serializedData2);
        String f2 = Utilities.f(serializedData2.toByteArray());
        serializedData2.cleanup();
        ij0 ij0Var2 = null;
        if (lj0Var.getObjectSize() > 28) {
            if4.b("BillingUtilities.savePurpose: sending short version, original size is " + lj0Var.getObjectSize() + " bytes");
            lj0Var.a = 0;
            lj0Var.c = null;
        }
        SerializedData serializedData3 = new SerializedData(lj0Var.getObjectSize());
        lj0Var.serializeToStream(serializedData3);
        String f3 = Utilities.f(serializedData3.toByteArray());
        serializedData3.cleanup();
        a.b.getSharedPreferences("purchases", 0).edit().putString(f, f2).apply();
        if4.b("BillingUtilities.savePurpose: saved {" + f2 + "} under " + f);
        StringBuilder sb = new StringBuilder("BillingUtilities.savePurpose: but sending {");
        sb.append(f3);
        sb.append("}");
        if4.b(sb.toString());
        nd3 nd3Var = new nd3();
        nd3Var.b = (byte) 0;
        nd3Var.a = true;
        ArrayList arrayList = new ArrayList(list);
        if (ij0Var != null) {
            nd3Var = new nd3();
            nd3Var.c = (String) ij0Var.b;
            nd3Var.b = ij0Var.a;
        }
        yi0 yi0Var = this.d;
        boolean isEmpty = arrayList.isEmpty();
        if (isEmpty) {
            eg6.i("Details of the products must be provided.");
            return;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((hj0) obj) == null) {
                eg6.i("ProductDetailsParams cannot be null.");
                return;
            }
        }
        jj0 jj0Var = new jj0();
        if (!isEmpty && !((hj0) arrayList.get(0)).a.b.optString("packageName").isEmpty()) {
            z2 = true;
        }
        jj0Var.b = z2;
        jj0Var.a = encodeToString;
        jj0Var.c = f3;
        boolean isEmpty2 = TextUtils.isEmpty((String) nd3Var.c);
        if (nd3Var.a || !isEmpty2) {
            ij0Var2 = new ij0();
            ij0Var2.b = (String) nd3Var.c;
            ij0Var2.a = nd3Var.b;
        } else {
            eg6.i("Old SKU purchase information(token/id) or original external transaction id must be provided.");
        }
        jj0Var.d = ij0Var2;
        jj0Var.f = new ArrayList();
        jj0Var.e = jsd.p(arrayList);
        int i3 = yi0Var.b(activity, jj0Var).a;
        if (i3 != 0) {
            StringBuilder sb2 = new StringBuilder("Billing: Launch Error: ");
            sb2.append(i3);
            sb2.append(", ");
            sb2.append(encodeToString);
            sb2.append(", ");
            to9.s(f3, sb2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x017f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(kj0 kj0Var, List list, final rw6 rw6Var) {
        byte b;
        int i;
        gj0 gj0Var;
        TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose;
        k5 a;
        f48 f48Var;
        k5 k5Var;
        gj0 gj0Var2 = this;
        final kj0 kj0Var2 = kj0Var;
        if4.b("Billing: Purchases updated: " + kj0Var2 + ", " + list);
        int i2 = kj0Var2.a;
        byte b2 = 0;
        int i3 = 1;
        if (i2 != 0) {
            if (i2 == 1) {
                TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
                TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
                tL_inputAppEvent.time = ConnectionsManager.getInstance(uic.t0).getCurrentTime();
                tL_inputAppEvent.type = "premium.promo_screen_fail";
                tL_inputAppEvent.data = new TLRPC.TL_jsonNull();
                tL_help_saveAppLog.events.add(tL_inputAppEvent);
                ConnectionsManager.getInstance(uic.t0).sendRequest(tL_help_saveAppLog, new sg2(b2));
            }
            Runnable runnable = gj0Var2.h;
            if (runnable != null) {
                runnable.run();
                gj0Var2.h = null;
            }
            if (rw6Var != null) {
                rw6Var.run();
                return;
            }
            return;
        }
        if (list == null || list.isEmpty()) {
            if (rw6Var != null) {
                rw6Var.run();
                return;
            }
            return;
        }
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        final AtomicInteger atomicInteger2 = new AtomicInteger(0);
        gj0Var2.e = null;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final Purchase purchase = (Purchase) it.next();
            ArrayList c = purchase.c();
            JSONObject jSONObject = purchase.c;
            if (c.contains("telegram_premium")) {
                gj0Var2.e = purchase.a();
                gj0Var2.f = purchase.b();
            }
            String b3 = purchase.b();
            Set set = gj0Var2.b;
            if (set.contains(b3)) {
                b = b2;
                i = i3;
                gj0Var = gj0Var2;
                if4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is already requesting...");
            } else if (jSONObject.optInt("purchaseState", i3) != 4) {
                String optString = jSONObject.optString("obfuscatedAccountId");
                String optString2 = jSONObject.optString("obfuscatedProfileId");
                j5 j5Var = (optString == null && optString2 == null) ? null : new j5(optString, optString2, b2);
                if (j5Var == null) {
                    if4.b("Billing: Extract payload. No AccountIdentifiers");
                } else {
                    String str = j5Var.b;
                    String str2 = j5Var.c;
                    if (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) {
                        if4.b("Billing: Extract payload. Empty AccountIdentifiers");
                    } else {
                        try {
                            inputStorePaymentPurpose = mj0.b(str2);
                        } catch (Exception e) {
                            if4.e("Billing: Extract payload, failed to get purpose", e);
                            inputStorePaymentPurpose = null;
                        }
                        String str3 = new String(Base64.decode(str, b2), sl1.a);
                        if4.b("Billing: Extract payload. obfuscatedAccountIdString=".concat(str3));
                        if (str3.startsWith("account-")) {
                            try {
                                a = k5.a(Integer.parseInt(str3.substring(8)));
                            } catch (Exception e2) {
                                if4.e("Billing: Extract Payload", e2);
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
                                if (uic.h(k5Var.a).e() == parseLong) {
                                    break;
                                } else {
                                    i4++;
                                }
                            }
                            if (k5Var == null) {
                                if4.b("Billing: Extract payload. AccountInstance not found, accountId=" + parseLong);
                            } else {
                                a = k5Var;
                            }
                        }
                        f48Var = new f48(a, inputStorePaymentPurpose);
                        if (f48Var != null) {
                            Object obj = f48Var.a;
                            Object obj2 = f48Var.b;
                            if (obj != null && obj2 != null) {
                                if (jSONObject.optBoolean("acknowledged", true)) {
                                    gj0Var = this;
                                    if4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased and acknowledged: consuming");
                                    atomicInteger.incrementAndGet();
                                    b = 0;
                                    gj0Var.d(purchase, (TLRPC.InputStorePaymentPurpose) obj2, new ej0(atomicInteger2, atomicInteger, rw6Var, b));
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
                                    if4.b(sb.toString());
                                    set.add(purchase.b());
                                    final TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = new TLRPC.TL_payments_assignPlayMarketTransaction();
                                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                    tL_payments_assignPlayMarketTransaction.receipt = tL_dataJSON;
                                    tL_dataJSON.data = purchase.a;
                                    tL_payments_assignPlayMarketTransaction.purpose = (TLRPC.InputStorePaymentPurpose) obj2;
                                    final wd[] wdVarArr = new wd[1];
                                    ul.e3(new aj0(wdVarArr, (byte) 0));
                                    atomicInteger.incrementAndGet();
                                    int i6 = tL_payments_assignPlayMarketTransaction.purpose instanceof TLRPC.TL_inputStorePaymentAuthCode ? 65608 : 65600;
                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                                    RequestDelegate requestDelegate = new RequestDelegate() { // from class: dj0
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            gj0 gj0Var3 = gj0.this;
                                            wd[] wdVarArr2 = wdVarArr;
                                            Purchase purchase2 = purchase;
                                            TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction2 = tL_payments_assignPlayMarketTransaction;
                                            k5 k5Var3 = k5Var2;
                                            kj0 kj0Var3 = kj0Var2;
                                            AtomicInteger atomicInteger3 = atomicInteger2;
                                            AtomicInteger atomicInteger4 = atomicInteger;
                                            rw6 rw6Var2 = rw6Var;
                                            ul.e3(new aj0(wdVarArr2, (byte) 1));
                                            gj0Var3.b.remove(purchase2.b());
                                            if (!(tLObject instanceof TLRPC.Updates)) {
                                                StringBuilder sb2 = new StringBuilder("BillingController.onPurchasesUpdatedInternal: ");
                                                sb2.append(purchase2.a());
                                                sb2.append(" purchase is purchased and failed to assign: ");
                                                to9.s(tL_error == null ? null : tL_error.text, sb2);
                                                Runnable runnable2 = gj0Var3.h;
                                                if (runnable2 != null) {
                                                    runnable2.run();
                                                    gj0Var3.h = null;
                                                }
                                                if (tL_error != null) {
                                                    yt7.e().m(yt7.p5, tL_payments_assignPlayMarketTransaction2, tL_error);
                                                }
                                                ul.e3(new ej0(atomicInteger3, atomicInteger4, rw6Var2, (byte) 2));
                                                return;
                                            }
                                            if4.b("BillingController.onPurchasesUpdatedInternal: " + purchase2.a() + " purchase is purchased and now assigned");
                                            if (tL_payments_assignPlayMarketTransaction2.purpose instanceof TLRPC.TL_inputStorePaymentAuthCode) {
                                                ArrayList z0 = qh7.z0((TLRPC.Updates) tLObject, TL_update.TL_updateSentPhoneCode.class);
                                                int size = z0.size();
                                                int i7 = 0;
                                                while (i7 < size) {
                                                    Object obj3 = z0.get(i7);
                                                    i7++;
                                                    ul.e3(new rw6((Object) k5Var3, (Object) tL_payments_assignPlayMarketTransaction2, obj3, (byte) 18));
                                                }
                                            }
                                            qh7.s1(k5Var3.a).Z3((TLRPC.Updates) tLObject, false);
                                            ArrayList c2 = purchase2.c();
                                            int size2 = c2.size();
                                            int i8 = 0;
                                            while (i8 < size2) {
                                                Object obj4 = c2.get(i8);
                                                i8++;
                                                pv2 pv2Var = (pv2) gj0Var3.a.remove((String) obj4);
                                                if (pv2Var != null) {
                                                    pv2Var.accept(kj0Var3);
                                                }
                                            }
                                            gj0Var3.d(purchase2, tL_payments_assignPlayMarketTransaction2.purpose, new ej0(atomicInteger3, atomicInteger4, rw6Var2, (byte) 1));
                                            JSONObject jSONObject2 = purchase2.c;
                                            String optString3 = jSONObject2.optString("obfuscatedAccountId");
                                            String optString4 = jSONObject2.optString("obfuscatedProfileId");
                                            String str4 = ((optString3 == null && optString4 == null) ? null : new j5(optString3, optString4, (byte) 0)).c;
                                            try {
                                                if4.b("BillingUtilities.clearPurpose: got {" + str4 + "}");
                                                SerializedData serializedData = new SerializedData(Utilities.v(str4));
                                                lj0 a2 = lj0.a(serializedData.readInt32(true), serializedData);
                                                SerializedData serializedData2 = new SerializedData(8);
                                                serializedData2.writeInt64(a2.b);
                                                String f = Utilities.f(serializedData2.toByteArray());
                                                serializedData2.cleanup();
                                                if4.b("BillingUtilities.clearPurpose: id_hex = ".concat(f));
                                                a.b.getSharedPreferences("purchases", 0).edit().remove(f).apply();
                                            } catch (Exception e3) {
                                                if4.g(e3, true);
                                            }
                                        }
                                    };
                                    gj0Var = this;
                                    connectionsManager.sendRequest(tL_payments_assignPlayMarketTransaction, requestDelegate, i6);
                                    b = 0;
                                }
                                i = 1;
                            }
                        }
                        if4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased, but failed to extract saved payload");
                        gj0Var2 = this;
                        b2 = (byte) 0;
                        i3 = 1;
                        kj0Var2 = kj0Var;
                    }
                }
                f48Var = null;
                if (f48Var != null) {
                }
                if4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased, but failed to extract saved payload");
                gj0Var2 = this;
                b2 = (byte) 0;
                i3 = 1;
                kj0Var2 = kj0Var;
            } else {
                b = b2;
                gj0Var = gj0Var2;
                StringBuilder sb2 = new StringBuilder("BillingController.onPurchasesUpdatedInternal: ");
                sb2.append(purchase.a());
                sb2.append(" purchase is (state=");
                i = 1;
                sb2.append(jSONObject.optInt("purchaseState", 1) != 4 ? 1 : 2);
                sb2.append("), (isAcknowledged=");
                sb2.append(jSONObject.optBoolean("acknowledged", true));
                to9.s(")", sb2);
            }
            gj0Var2 = gj0Var;
            i3 = i;
            b2 = b;
            kj0Var2 = kj0Var;
        }
        if (atomicInteger.get() != 0 || rw6Var == null) {
            return;
        }
        rw6Var.run();
    }

    public final void n(kj0 kj0Var, List list) {
        if4.b("Billing: Query product details finished " + kj0Var + ", " + list);
        byte b = 0;
        if (kj0Var.a != 0) {
            r();
            int i = this.j - 1;
            this.j = i;
            if (i > 0) {
                ul.f3(new bj0(this, b), i == 2 ? 1000L : 10000L);
                return;
            }
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sv8 sv8Var = (sv8) it.next();
            if (sv8Var.c.equals("telegram_premium")) {
                l = sv8Var;
            }
        }
        if (l == null) {
            r();
            return;
        }
        boolean z = n;
        int i2 = yt7.o5;
        if (z) {
            n = false;
            yt7.e().m(i2, new Object[0]);
        }
        yt7.e().m(i2, new Object[0]);
    }

    public final void o(List list, fj0 fj0Var) {
        if (!j()) {
            fpb.c("Billing: Controller should be ready for this call!");
            return;
        }
        byte b = 1;
        n59 n59Var = new n59(b, false);
        if (list == null || list.isEmpty()) {
            eg6.i("Product list cannot be empty.");
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m79 m79Var = (m79) it.next();
            if (!"play_pass_subs".equals(m79Var.b)) {
                hashSet.add(m79Var.b);
            }
        }
        if (hashSet.size() > 1) {
            eg6.i("All products should be of the same product type.");
            return;
        }
        jsd p = jsd.p(list);
        n59Var.b = p;
        if (p == null) {
            eg6.i("Product list must be set to a non empty list.");
            return;
        }
        this.d.c(new xu4(n59Var), new wh0(fj0Var, b));
    }

    public final void p(String str, j59 j59Var) {
        yi0 yi0Var = this.d;
        yi0Var.getClass();
        if (yi0.f(new thd(yi0Var, j59Var, str), 30000L, new dw4((Object) yi0Var, (Object) j59Var, (byte) 18), yi0Var.r(), yi0Var.e()) == null) {
            kj0 u = yi0Var.u();
            yi0Var.y(25, 9, u);
            xrd xrdVar = jsd.b;
            j59Var.a(u, rud.e);
        }
    }

    public final void q() {
        if (j()) {
            return;
        }
        try {
            mj0.a(this.c);
            if (j21.b()) {
                return;
            }
            this.d.d(this);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
