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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class aj0 implements ti0 {
    public static final t59 k;
    public static fu8 l;
    public static aj0 m;
    public static boolean n;
    public static NumberFormat o;
    public final si0 d;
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
        j5 j5Var = new j5();
        j5Var.b = "subs";
        j5Var.a = "telegram_premium";
        k = j5Var.a();
    }

    public aj0(Context context) {
        si0 utdVar;
        ak akVar = new ak(context);
        akVar.a = new khe();
        akVar.c = this;
        if (context == null) {
            nf6.i("Please provide a valid Context.");
            throw null;
        }
        if (((aj0) akVar.c) == null) {
            nf6.i("Please provide a valid listener for purchases updates.");
            throw null;
        }
        if (((khe) akVar.a) == null) {
            nf6.i("Pending purchases for one-time products must be supported.");
            throw null;
        }
        ((khe) akVar.a).getClass();
        aj0 aj0Var = (aj0) akVar.c;
        khe kheVar = (khe) akVar.a;
        if (aj0Var != null) {
            aj0 aj0Var2 = (aj0) akVar.c;
            utdVar = akVar.a() ? new utd(kheVar, context, aj0Var2, akVar) : new si0(kheVar, context, aj0Var2, akVar);
        } else {
            utdVar = akVar.a() ? new utd(kheVar, context, akVar) : new si0(kheVar, context, akVar);
        }
        this.d = utdVar;
    }

    public static String f(String str, int i, long j, boolean z) {
        if (str == null || str.isEmpty()) {
            return String.valueOf(j);
        }
        if ("TON".equalsIgnoreCase(str)) {
            return "TON " + (j / 1.0E9d);
        }
        if ("XTR".equalsIgnoreCase(str)) {
            return "XTR ".concat(of6.E(j, ','));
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

    public static aj0 h() {
        aj0 aj0Var = m;
        if (aj0Var != null) {
            return aj0Var;
        }
        aj0 aj0Var2 = new aj0(a.b);
        m = aj0Var2;
        return aj0Var2;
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
        ds7.e().m(ds7.m5, new Object[0]);
    }

    @Override // ti0
    public final void a(ej0 ej0Var) {
        ue4.b("Billing: Setup finished with result " + ej0Var);
        if (ej0Var.a != 0) {
            if (this.g) {
                return;
            }
            r();
            return;
        }
        this.g = false;
        this.j = 3;
        try {
            o(Collections.singletonList(k), new wi0(this, (byte) 1));
        } catch (Exception e) {
            ue4.g(e, true);
        }
        byte b = 2;
        p("inapp", new wi0(this, b));
        p("subs", new wi0(this, b));
        ArrayList arrayList = this.i;
        if (arrayList.isEmpty()) {
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            ol.d3((Runnable) arrayList.get(i));
        }
        arrayList.clear();
    }

    @Override // ti0
    public final void b() {
        ue4.b("Billing: Service disconnected");
        int i = this.g ? 15000 : 5000;
        this.g = true;
        ol.e3(new vi0(this, (byte) 1), i);
    }

    public final void c(String str, lv2 lv2Var) {
        this.a.put(str, lv2Var);
    }

    public final void d(Purchase purchase, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, Runnable runnable) {
        if ((inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiftCode) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiveaway) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentAuthCode)) {
            ue4.b("BillingController consumeGiftPurchase " + inputStorePaymentPurpose + " " + purchase.a() + " " + purchase.b());
            String b = purchase.b();
            if (b == null) {
                nf6.i("Purchase token must be set");
                return;
            }
            iv2 iv2Var = new iv2();
            iv2Var.a = b;
            this.d.a(iv2Var, new pe((Object) inputStorePaymentPurpose, (Object) purchase, (Object) runnable, (byte) 4));
        }
    }

    public final String e(long j, String str) {
        return f(str, g(str), j, false);
    }

    public final int g(String str) {
        HashMap hashMap = this.c;
        gj0.a(hashMap);
        return ((Integer) Map.-EL.getOrDefault(hashMap, str, 0)).intValue();
    }

    public final boolean j() {
        si0 si0Var = this.d;
        si0Var.getClass();
        return si0Var.o();
    }

    public final void k(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list) {
        l(activity, k5Var, inputStorePaymentPurpose, list, null, false);
    }

    public final void l(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, cj0 cj0Var, boolean z) {
        if (!j() || activity == null) {
            return;
        }
        if (((inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift)) && !z) {
            ue4.b("BillingController.launchBillingFlow, checking consumables");
            p("inapp", new rh(this, activity, k5Var, inputStorePaymentPurpose, list, cj0Var));
            return;
        }
        if (z) {
            ue4.b("BillingController.launchBillingFlow, consumables checked, launching flow...");
        }
        boolean o2 = xgc.h(k5Var.a).o();
        int i = k5Var.a;
        boolean z2 = false;
        String encodeToString = o2 ? Base64.encodeToString(String.valueOf(xgc.h(i).e()).getBytes(ml1.a), 0) : Base64.encodeToString(cn9.k(i, "account-").getBytes(ml1.a), 0);
        long nextLong = Utilities.b.nextLong();
        ue4.b("BillingUtilities.savePurpose id=" + nextLong + " paymentPurpose=" + inputStorePaymentPurpose);
        SerializedData serializedData = new SerializedData(8);
        serializedData.writeInt64(nextLong);
        String f = Utilities.f(serializedData.toByteArray());
        serializedData.cleanup();
        ue4.b("BillingUtilities.savePurpose id_hex=" + f + " paymentPurpose=" + inputStorePaymentPurpose);
        fj0 fj0Var = new fj0();
        fj0Var.b = nextLong;
        fj0Var.a = 1;
        fj0Var.c = inputStorePaymentPurpose;
        SerializedData serializedData2 = new SerializedData(fj0Var.getObjectSize());
        fj0Var.serializeToStream(serializedData2);
        String f2 = Utilities.f(serializedData2.toByteArray());
        serializedData2.cleanup();
        cj0 cj0Var2 = null;
        if (fj0Var.getObjectSize() > 28) {
            ue4.b("BillingUtilities.savePurpose: sending short version, original size is " + fj0Var.getObjectSize() + " bytes");
            fj0Var.a = 0;
            fj0Var.c = null;
        }
        SerializedData serializedData3 = new SerializedData(fj0Var.getObjectSize());
        fj0Var.serializeToStream(serializedData3);
        String f3 = Utilities.f(serializedData3.toByteArray());
        serializedData3.cleanup();
        a.b.getSharedPreferences("purchases", 0).edit().putString(f, f2).apply();
        ue4.b("BillingUtilities.savePurpose: saved {" + f2 + "} under " + f);
        StringBuilder sb = new StringBuilder("BillingUtilities.savePurpose: but sending {");
        sb.append(f3);
        sb.append("}");
        ue4.b(sb.toString());
        hd3 hd3Var = new hd3();
        hd3Var.b = (byte) 0;
        hd3Var.a = true;
        ArrayList arrayList = new ArrayList(list);
        if (cj0Var != null) {
            hd3Var = new hd3();
            hd3Var.c = (String) cj0Var.b;
            hd3Var.b = cj0Var.a;
        }
        si0 si0Var = this.d;
        boolean isEmpty = arrayList.isEmpty();
        if (isEmpty) {
            nf6.i("Details of the products must be provided.");
            return;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((bj0) obj) == null) {
                nf6.i("ProductDetailsParams cannot be null.");
                return;
            }
        }
        dj0 dj0Var = new dj0();
        if (!isEmpty && !((bj0) arrayList.get(0)).a.b.optString("packageName").isEmpty()) {
            z2 = true;
        }
        dj0Var.b = z2;
        dj0Var.a = encodeToString;
        dj0Var.c = f3;
        boolean isEmpty2 = TextUtils.isEmpty((String) hd3Var.c);
        if (hd3Var.a || !isEmpty2) {
            cj0Var2 = new cj0();
            cj0Var2.b = (String) hd3Var.c;
            cj0Var2.a = hd3Var.b;
        } else {
            nf6.i("Old SKU purchase information(token/id) or original external transaction id must be provided.");
        }
        dj0Var.d = cj0Var2;
        dj0Var.f = new ArrayList();
        dj0Var.e = oqd.p(arrayList);
        int i3 = si0Var.b(activity, dj0Var).a;
        if (i3 != 0) {
            StringBuilder sb2 = new StringBuilder("Billing: Launch Error: ");
            sb2.append(i3);
            sb2.append(", ");
            sb2.append(encodeToString);
            sb2.append(", ");
            cn9.s(f3, sb2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x017f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(ej0 ej0Var, List list, final zv6 zv6Var) {
        byte b;
        int i;
        aj0 aj0Var;
        TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose;
        k5 a;
        q28 q28Var;
        k5 k5Var;
        aj0 aj0Var2 = this;
        final ej0 ej0Var2 = ej0Var;
        ue4.b("Billing: Purchases updated: " + ej0Var2 + ", " + list);
        int i2 = ej0Var2.a;
        byte b2 = 0;
        int i3 = 1;
        if (i2 != 0) {
            if (i2 == 1) {
                TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
                TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
                tL_inputAppEvent.time = ConnectionsManager.getInstance(xgc.t0).getCurrentTime();
                tL_inputAppEvent.type = "premium.promo_screen_fail";
                tL_inputAppEvent.data = new TLRPC.TL_jsonNull();
                tL_help_saveAppLog.events.add(tL_inputAppEvent);
                ConnectionsManager.getInstance(xgc.t0).sendRequest(tL_help_saveAppLog, new ng2(b2));
            }
            Runnable runnable = aj0Var2.h;
            if (runnable != null) {
                runnable.run();
                aj0Var2.h = null;
            }
            if (zv6Var != null) {
                zv6Var.run();
                return;
            }
            return;
        }
        if (list == null || list.isEmpty()) {
            if (zv6Var != null) {
                zv6Var.run();
                return;
            }
            return;
        }
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        final AtomicInteger atomicInteger2 = new AtomicInteger(0);
        aj0Var2.e = null;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final Purchase purchase = (Purchase) it.next();
            ArrayList c = purchase.c();
            JSONObject jSONObject = purchase.c;
            if (c.contains("telegram_premium")) {
                aj0Var2.e = purchase.a();
                aj0Var2.f = purchase.b();
            }
            String b3 = purchase.b();
            Set set = aj0Var2.b;
            if (set.contains(b3)) {
                b = b2;
                i = i3;
                aj0Var = aj0Var2;
                ue4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is already requesting...");
            } else if (jSONObject.optInt("purchaseState", i3) != 4) {
                String optString = jSONObject.optString("obfuscatedAccountId");
                String optString2 = jSONObject.optString("obfuscatedProfileId");
                j5 j5Var = (optString == null && optString2 == null) ? null : new j5(optString, optString2);
                if (j5Var == null) {
                    ue4.b("Billing: Extract payload. No AccountIdentifiers");
                } else {
                    String str = j5Var.a;
                    String str2 = j5Var.b;
                    if (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) {
                        ue4.b("Billing: Extract payload. Empty AccountIdentifiers");
                    } else {
                        try {
                            inputStorePaymentPurpose = gj0.b(str2);
                        } catch (Exception e) {
                            ue4.e("Billing: Extract payload, failed to get purpose", e);
                            inputStorePaymentPurpose = null;
                        }
                        String str3 = new String(Base64.decode(str, b2), ml1.a);
                        ue4.b("Billing: Extract payload. obfuscatedAccountIdString=".concat(str3));
                        if (str3.startsWith("account-")) {
                            try {
                                a = k5.a(Integer.parseInt(str3.substring(8)));
                            } catch (Exception e2) {
                                ue4.e("Billing: Extract Payload", e2);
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
                                if (xgc.h(k5Var.a).e() == parseLong) {
                                    break;
                                } else {
                                    i4++;
                                }
                            }
                            if (k5Var == null) {
                                ue4.b("Billing: Extract payload. AccountInstance not found, accountId=" + parseLong);
                            } else {
                                a = k5Var;
                            }
                        }
                        q28Var = new q28(a, inputStorePaymentPurpose);
                        if (q28Var != null) {
                            Object obj = q28Var.a;
                            Object obj2 = q28Var.b;
                            if (obj != null && obj2 != null) {
                                if (jSONObject.optBoolean("acknowledged", true)) {
                                    aj0Var = this;
                                    ue4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased and acknowledged: consuming");
                                    atomicInteger.incrementAndGet();
                                    b = 0;
                                    aj0Var.d(purchase, (TLRPC.InputStorePaymentPurpose) obj2, new yi0(atomicInteger2, atomicInteger, zv6Var, b));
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
                                    ue4.b(sb.toString());
                                    set.add(purchase.b());
                                    final TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = new TLRPC.TL_payments_assignPlayMarketTransaction();
                                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                    tL_payments_assignPlayMarketTransaction.receipt = tL_dataJSON;
                                    tL_dataJSON.data = purchase.a;
                                    tL_payments_assignPlayMarketTransaction.purpose = (TLRPC.InputStorePaymentPurpose) obj2;
                                    final pd[] pdVarArr = new pd[1];
                                    ol.d3(new ui0(pdVarArr, (byte) 0));
                                    atomicInteger.incrementAndGet();
                                    int i6 = tL_payments_assignPlayMarketTransaction.purpose instanceof TLRPC.TL_inputStorePaymentAuthCode ? 65608 : 65600;
                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                                    RequestDelegate requestDelegate = new RequestDelegate() { // from class: xi0
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            aj0 aj0Var3 = aj0.this;
                                            pd[] pdVarArr2 = pdVarArr;
                                            Purchase purchase2 = purchase;
                                            TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction2 = tL_payments_assignPlayMarketTransaction;
                                            k5 k5Var3 = k5Var2;
                                            ej0 ej0Var3 = ej0Var2;
                                            AtomicInteger atomicInteger3 = atomicInteger2;
                                            AtomicInteger atomicInteger4 = atomicInteger;
                                            zv6 zv6Var2 = zv6Var;
                                            ol.d3(new ui0(pdVarArr2, (byte) 1));
                                            aj0Var3.b.remove(purchase2.b());
                                            if (!(tLObject instanceof TLRPC.Updates)) {
                                                StringBuilder sb2 = new StringBuilder("BillingController.onPurchasesUpdatedInternal: ");
                                                sb2.append(purchase2.a());
                                                sb2.append(" purchase is purchased and failed to assign: ");
                                                cn9.s(tL_error == null ? null : tL_error.text, sb2);
                                                Runnable runnable2 = aj0Var3.h;
                                                if (runnable2 != null) {
                                                    runnable2.run();
                                                    aj0Var3.h = null;
                                                }
                                                if (tL_error != null) {
                                                    ds7.e().m(ds7.n5, tL_payments_assignPlayMarketTransaction2, tL_error);
                                                }
                                                ol.d3(new yi0(atomicInteger3, atomicInteger4, zv6Var2, (byte) 2));
                                                return;
                                            }
                                            ue4.b("BillingController.onPurchasesUpdatedInternal: " + purchase2.a() + " purchase is purchased and now assigned");
                                            if (tL_payments_assignPlayMarketTransaction2.purpose instanceof TLRPC.TL_inputStorePaymentAuthCode) {
                                                ArrayList z0 = yg7.z0((TLRPC.Updates) tLObject, TL_update.TL_updateSentPhoneCode.class);
                                                int size = z0.size();
                                                int i7 = 0;
                                                while (i7 < size) {
                                                    Object obj3 = z0.get(i7);
                                                    i7++;
                                                    ol.d3(new zv6(k5Var3, tL_payments_assignPlayMarketTransaction2, (TL_update.TL_updateSentPhoneCode) obj3, (byte) 18));
                                                }
                                            }
                                            yg7.s1(k5Var3.a).X3((TLRPC.Updates) tLObject, false);
                                            ArrayList c2 = purchase2.c();
                                            int size2 = c2.size();
                                            int i8 = 0;
                                            while (i8 < size2) {
                                                Object obj4 = c2.get(i8);
                                                i8++;
                                                lv2 lv2Var = (lv2) aj0Var3.a.remove((String) obj4);
                                                if (lv2Var != null) {
                                                    lv2Var.accept(ej0Var3);
                                                }
                                            }
                                            aj0Var3.d(purchase2, tL_payments_assignPlayMarketTransaction2.purpose, new yi0(atomicInteger3, atomicInteger4, zv6Var2, (byte) 1));
                                            JSONObject jSONObject2 = purchase2.c;
                                            String optString3 = jSONObject2.optString("obfuscatedAccountId");
                                            String optString4 = jSONObject2.optString("obfuscatedProfileId");
                                            String str4 = ((optString3 == null && optString4 == null) ? null : new j5(optString3, optString4)).b;
                                            try {
                                                ue4.b("BillingUtilities.clearPurpose: got {" + str4 + "}");
                                                SerializedData serializedData = new SerializedData(Utilities.v(str4));
                                                fj0 a2 = fj0.a(serializedData.readInt32(true), serializedData);
                                                SerializedData serializedData2 = new SerializedData(8);
                                                serializedData2.writeInt64(a2.b);
                                                String f = Utilities.f(serializedData2.toByteArray());
                                                serializedData2.cleanup();
                                                ue4.b("BillingUtilities.clearPurpose: id_hex = ".concat(f));
                                                a.b.getSharedPreferences("purchases", 0).edit().remove(f).apply();
                                            } catch (Exception e3) {
                                                ue4.g(e3, true);
                                            }
                                        }
                                    };
                                    aj0Var = this;
                                    connectionsManager.sendRequest(tL_payments_assignPlayMarketTransaction, requestDelegate, i6);
                                    b = 0;
                                }
                                i = 1;
                            }
                        }
                        ue4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased, but failed to extract saved payload");
                        aj0Var2 = this;
                        b2 = (byte) 0;
                        i3 = 1;
                        ej0Var2 = ej0Var;
                    }
                }
                q28Var = null;
                if (q28Var != null) {
                }
                ue4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased, but failed to extract saved payload");
                aj0Var2 = this;
                b2 = (byte) 0;
                i3 = 1;
                ej0Var2 = ej0Var;
            } else {
                b = b2;
                aj0Var = aj0Var2;
                StringBuilder sb2 = new StringBuilder("BillingController.onPurchasesUpdatedInternal: ");
                sb2.append(purchase.a());
                sb2.append(" purchase is (state=");
                i = 1;
                sb2.append(jSONObject.optInt("purchaseState", 1) != 4 ? 1 : 2);
                sb2.append("), (isAcknowledged=");
                sb2.append(jSONObject.optBoolean("acknowledged", true));
                cn9.s(")", sb2);
            }
            aj0Var2 = aj0Var;
            i3 = i;
            b2 = b;
            ej0Var2 = ej0Var;
        }
        if (atomicInteger.get() != 0 || zv6Var == null) {
            return;
        }
        zv6Var.run();
    }

    public final void n(ej0 ej0Var, List list) {
        ue4.b("Billing: Query product details finished " + ej0Var + ", " + list);
        byte b = 0;
        if (ej0Var.a != 0) {
            r();
            int i = this.j - 1;
            this.j = i;
            if (i > 0) {
                ol.e3(new vi0(this, b), i == 2 ? 1000L : 10000L);
                return;
            }
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            fu8 fu8Var = (fu8) it.next();
            if (fu8Var.c.equals("telegram_premium")) {
                l = fu8Var;
            }
        }
        if (l == null) {
            r();
            return;
        }
        boolean z = n;
        int i2 = ds7.m5;
        if (z) {
            n = false;
            ds7.e().m(i2, new Object[0]);
        }
        ds7.e().m(i2, new Object[0]);
    }

    public final void o(List list, zi0 zi0Var) {
        if (!j()) {
            jnb.g("Billing: Controller should be ready for this call!");
            return;
        }
        byte b = 2;
        fw8 fw8Var = new fw8(b);
        if (list == null || list.isEmpty()) {
            nf6.i("Product list cannot be empty.");
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            t59 t59Var = (t59) it.next();
            if (!"play_pass_subs".equals(t59Var.b)) {
                hashSet.add(t59Var.b);
            }
        }
        if (hashSet.size() > 1) {
            nf6.i("All products should be of the same product type.");
            return;
        }
        oqd p = oqd.p(list);
        fw8Var.b = p;
        if (p == null) {
            nf6.i("Product list must be set to a non empty list.");
            return;
        }
        this.d.c(new u59(fw8Var), new ah0(zi0Var, b));
    }

    public final void p(String str, q39 q39Var) {
        si0 si0Var = this.d;
        si0Var.getClass();
        if (si0.f(new yfd(si0Var, q39Var, str), 30000L, new ov4((Object) si0Var, (Object) q39Var, (byte) 18), si0Var.r(), si0Var.e()) == null) {
            ej0 u = si0Var.u();
            si0Var.y(25, 9, u);
            cqd cqdVar = oqd.b;
            q39Var.a(u, wsd.e);
        }
    }

    public final void q() {
        if (j()) {
            return;
        }
        try {
            gj0.a(this.c);
            if (d21.b()) {
                return;
            }
            this.d.d(this);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
