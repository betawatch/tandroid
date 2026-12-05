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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class bj0 implements ui0 {
    public static final d79 k;
    public static nv8 l;
    public static bj0 m;
    public static boolean n;
    public static NumberFormat o;
    public final ti0 d;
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

    public bj0(Context context) {
        ti0 kvdVar;
        bk bkVar = new bk(context);
        bkVar.a = new aje();
        bkVar.c = this;
        if (context == null) {
            zf6.i("Please provide a valid Context.");
            throw null;
        }
        if (((bj0) bkVar.c) == null) {
            zf6.i("Please provide a valid listener for purchases updates.");
            throw null;
        }
        if (((aje) bkVar.a) == null) {
            zf6.i("Pending purchases for one-time products must be supported.");
            throw null;
        }
        ((aje) bkVar.a).getClass();
        bj0 bj0Var = (bj0) bkVar.c;
        aje ajeVar = (aje) bkVar.a;
        if (bj0Var != null) {
            bj0 bj0Var2 = (bj0) bkVar.c;
            kvdVar = bkVar.a() ? new kvd(ajeVar, context, bj0Var2, bkVar) : new ti0(ajeVar, context, bj0Var2, bkVar);
        } else {
            kvdVar = bkVar.a() ? new kvd(ajeVar, context, bkVar) : new ti0(ajeVar, context, bkVar);
        }
        this.d = kvdVar;
    }

    public static String f(String str, int i, long j, boolean z) {
        if (str == null || str.isEmpty()) {
            return String.valueOf(j);
        }
        if ("TON".equalsIgnoreCase(str)) {
            return "TON " + (j / 1.0E9d);
        }
        if ("XTR".equalsIgnoreCase(str)) {
            return "XTR ".concat(ag6.E(j, ','));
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

    public static bj0 h() {
        bj0 bj0Var = m;
        if (bj0Var != null) {
            return bj0Var;
        }
        bj0 bj0Var2 = new bj0(a.b);
        m = bj0Var2;
        return bj0Var2;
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
        rt7.e().m(rt7.o5, new Object[0]);
    }

    @Override // ui0
    public final void a(fj0 fj0Var) {
        ef4.b("Billing: Setup finished with result " + fj0Var);
        if (fj0Var.a != 0) {
            if (this.g) {
                return;
            }
            r();
            return;
        }
        this.g = false;
        this.j = 3;
        try {
            o(Collections.singletonList(k), new xi0(this, (byte) 1));
        } catch (Exception e) {
            ef4.g(e, true);
        }
        byte b = 2;
        p("inapp", new xi0(this, b));
        p("subs", new xi0(this, b));
        ArrayList arrayList = this.i;
        if (arrayList.isEmpty()) {
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            pl.e3((Runnable) arrayList.get(i));
        }
        arrayList.clear();
    }

    @Override // ui0
    public final void b() {
        ef4.b("Billing: Service disconnected");
        int i = this.g ? 15000 : 5000;
        this.g = true;
        pl.f3(new wi0(this, (byte) 1), i);
    }

    public final void c(String str, lv2 lv2Var) {
        this.a.put(str, lv2Var);
    }

    public final void d(Purchase purchase, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, Runnable runnable) {
        if ((inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiftCode) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiveaway) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentAuthCode)) {
            ef4.b("BillingController consumeGiftPurchase " + inputStorePaymentPurpose + " " + purchase.a() + " " + purchase.b());
            String b = purchase.b();
            if (b == null) {
                zf6.i("Purchase token must be set");
                return;
            }
            iv2 iv2Var = new iv2();
            iv2Var.a = b;
            this.d.a(iv2Var, new qe((Object) inputStorePaymentPurpose, (Object) purchase, (Object) runnable, (byte) 4));
        }
    }

    public final String e(long j, String str) {
        return f(str, g(str), j, false);
    }

    public final int g(String str) {
        HashMap hashMap = this.c;
        hj0.a(hashMap);
        return ((Integer) Map.-EL.getOrDefault(hashMap, str, 0)).intValue();
    }

    public final boolean j() {
        ti0 ti0Var = this.d;
        ti0Var.getClass();
        return ti0Var.o();
    }

    public final void k(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list) {
        l(activity, k5Var, inputStorePaymentPurpose, list, null, false);
    }

    public final void l(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, dj0 dj0Var, boolean z) {
        if (!j() || activity == null) {
            return;
        }
        if (((inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift)) && !z) {
            ef4.b("BillingController.launchBillingFlow, checking consumables");
            p("inapp", new sh(this, activity, k5Var, inputStorePaymentPurpose, list, dj0Var));
            return;
        }
        if (z) {
            ef4.b("BillingController.launchBillingFlow, consumables checked, launching flow...");
        }
        boolean o2 = nic.h(k5Var.a).o();
        int i = k5Var.a;
        boolean z2 = false;
        String encodeToString = o2 ? Base64.encodeToString(String.valueOf(nic.h(i).e()).getBytes(ml1.a), 0) : Base64.encodeToString(io9.j(i, "account-").getBytes(ml1.a), 0);
        long nextLong = Utilities.b.nextLong();
        ef4.b("BillingUtilities.savePurpose id=" + nextLong + " paymentPurpose=" + inputStorePaymentPurpose);
        SerializedData serializedData = new SerializedData(8);
        serializedData.writeInt64(nextLong);
        String f = Utilities.f(serializedData.toByteArray());
        serializedData.cleanup();
        ef4.b("BillingUtilities.savePurpose id_hex=" + f + " paymentPurpose=" + inputStorePaymentPurpose);
        gj0 gj0Var = new gj0();
        gj0Var.b = nextLong;
        gj0Var.a = 1;
        gj0Var.c = inputStorePaymentPurpose;
        SerializedData serializedData2 = new SerializedData(gj0Var.getObjectSize());
        gj0Var.serializeToStream(serializedData2);
        String f2 = Utilities.f(serializedData2.toByteArray());
        serializedData2.cleanup();
        dj0 dj0Var2 = null;
        if (gj0Var.getObjectSize() > 28) {
            ef4.b("BillingUtilities.savePurpose: sending short version, original size is " + gj0Var.getObjectSize() + " bytes");
            gj0Var.a = 0;
            gj0Var.c = null;
        }
        SerializedData serializedData3 = new SerializedData(gj0Var.getObjectSize());
        gj0Var.serializeToStream(serializedData3);
        String f3 = Utilities.f(serializedData3.toByteArray());
        serializedData3.cleanup();
        a.b.getSharedPreferences("purchases", 0).edit().putString(f, f2).apply();
        ef4.b("BillingUtilities.savePurpose: saved {" + f2 + "} under " + f);
        StringBuilder sb = new StringBuilder("BillingUtilities.savePurpose: but sending {");
        sb.append(f3);
        sb.append("}");
        ef4.b(sb.toString());
        hd3 hd3Var = new hd3();
        hd3Var.b = (byte) 0;
        hd3Var.a = true;
        ArrayList arrayList = new ArrayList(list);
        if (dj0Var != null) {
            hd3Var = new hd3();
            hd3Var.c = (String) dj0Var.b;
            hd3Var.b = dj0Var.a;
        }
        ti0 ti0Var = this.d;
        boolean isEmpty = arrayList.isEmpty();
        if (isEmpty) {
            zf6.i("Details of the products must be provided.");
            return;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((cj0) obj) == null) {
                zf6.i("ProductDetailsParams cannot be null.");
                return;
            }
        }
        ej0 ej0Var = new ej0();
        if (!isEmpty && !((cj0) arrayList.get(0)).a.b.optString("packageName").isEmpty()) {
            z2 = true;
        }
        ej0Var.b = z2;
        ej0Var.a = encodeToString;
        ej0Var.c = f3;
        boolean isEmpty2 = TextUtils.isEmpty((String) hd3Var.c);
        if (hd3Var.a || !isEmpty2) {
            dj0Var2 = new dj0();
            dj0Var2.b = (String) hd3Var.c;
            dj0Var2.a = hd3Var.b;
        } else {
            zf6.i("Old SKU purchase information(token/id) or original external transaction id must be provided.");
        }
        ej0Var.d = dj0Var2;
        ej0Var.f = new ArrayList();
        ej0Var.e = esd.p(arrayList);
        int i3 = ti0Var.b(activity, ej0Var).a;
        if (i3 != 0) {
            StringBuilder sb2 = new StringBuilder("Billing: Launch Error: ");
            sb2.append(i3);
            sb2.append(", ");
            sb2.append(encodeToString);
            sb2.append(", ");
            io9.r(f3, sb2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x017f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(fj0 fj0Var, List list, final lw6 lw6Var) {
        byte b;
        int i;
        bj0 bj0Var;
        TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose;
        k5 a;
        z38 z38Var;
        k5 k5Var;
        bj0 bj0Var2 = this;
        final fj0 fj0Var2 = fj0Var;
        ef4.b("Billing: Purchases updated: " + fj0Var2 + ", " + list);
        int i2 = fj0Var2.a;
        byte b2 = 0;
        int i3 = 1;
        if (i2 != 0) {
            if (i2 == 1) {
                TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
                TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
                tL_inputAppEvent.time = ConnectionsManager.getInstance(nic.t0).getCurrentTime();
                tL_inputAppEvent.type = "premium.promo_screen_fail";
                tL_inputAppEvent.data = new TLRPC.TL_jsonNull();
                tL_help_saveAppLog.events.add(tL_inputAppEvent);
                ConnectionsManager.getInstance(nic.t0).sendRequest(tL_help_saveAppLog, new ng2(b2));
            }
            Runnable runnable = bj0Var2.h;
            if (runnable != null) {
                runnable.run();
                bj0Var2.h = null;
            }
            if (lw6Var != null) {
                lw6Var.run();
                return;
            }
            return;
        }
        if (list == null || list.isEmpty()) {
            if (lw6Var != null) {
                lw6Var.run();
                return;
            }
            return;
        }
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        final AtomicInteger atomicInteger2 = new AtomicInteger(0);
        bj0Var2.e = null;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final Purchase purchase = (Purchase) it.next();
            ArrayList c = purchase.c();
            JSONObject jSONObject = purchase.c;
            if (c.contains("telegram_premium")) {
                bj0Var2.e = purchase.a();
                bj0Var2.f = purchase.b();
            }
            String b3 = purchase.b();
            Set set = bj0Var2.b;
            if (set.contains(b3)) {
                b = b2;
                i = i3;
                bj0Var = bj0Var2;
                ef4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is already requesting...");
            } else if (jSONObject.optInt("purchaseState", i3) != 4) {
                String optString = jSONObject.optString("obfuscatedAccountId");
                String optString2 = jSONObject.optString("obfuscatedProfileId");
                j5 j5Var = (optString == null && optString2 == null) ? null : new j5(optString, optString2);
                if (j5Var == null) {
                    ef4.b("Billing: Extract payload. No AccountIdentifiers");
                } else {
                    String str = j5Var.a;
                    String str2 = j5Var.b;
                    if (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) {
                        ef4.b("Billing: Extract payload. Empty AccountIdentifiers");
                    } else {
                        try {
                            inputStorePaymentPurpose = hj0.b(str2);
                        } catch (Exception e) {
                            ef4.e("Billing: Extract payload, failed to get purpose", e);
                            inputStorePaymentPurpose = null;
                        }
                        String str3 = new String(Base64.decode(str, b2), ml1.a);
                        ef4.b("Billing: Extract payload. obfuscatedAccountIdString=".concat(str3));
                        if (str3.startsWith("account-")) {
                            try {
                                a = k5.a(Integer.parseInt(str3.substring(8)));
                            } catch (Exception e2) {
                                ef4.e("Billing: Extract Payload", e2);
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
                                if (nic.h(k5Var.a).e() == parseLong) {
                                    break;
                                } else {
                                    i4++;
                                }
                            }
                            if (k5Var == null) {
                                ef4.b("Billing: Extract payload. AccountInstance not found, accountId=" + parseLong);
                            } else {
                                a = k5Var;
                            }
                        }
                        z38Var = new z38(a, inputStorePaymentPurpose);
                        if (z38Var != null) {
                            Object obj = z38Var.a;
                            Object obj2 = z38Var.b;
                            if (obj != null && obj2 != null) {
                                if (jSONObject.optBoolean("acknowledged", true)) {
                                    bj0Var = this;
                                    ef4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased and acknowledged: consuming");
                                    atomicInteger.incrementAndGet();
                                    b = 0;
                                    bj0Var.d(purchase, (TLRPC.InputStorePaymentPurpose) obj2, new zi0(atomicInteger2, atomicInteger, lw6Var, b));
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
                                    ef4.b(sb.toString());
                                    set.add(purchase.b());
                                    final TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = new TLRPC.TL_payments_assignPlayMarketTransaction();
                                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                    tL_payments_assignPlayMarketTransaction.receipt = tL_dataJSON;
                                    tL_dataJSON.data = purchase.a;
                                    tL_payments_assignPlayMarketTransaction.purpose = (TLRPC.InputStorePaymentPurpose) obj2;
                                    final qd[] qdVarArr = new qd[1];
                                    pl.e3(new vi0(qdVarArr, (byte) 0));
                                    atomicInteger.incrementAndGet();
                                    int i6 = tL_payments_assignPlayMarketTransaction.purpose instanceof TLRPC.TL_inputStorePaymentAuthCode ? 65608 : 65600;
                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                                    RequestDelegate requestDelegate = new RequestDelegate() { // from class: yi0
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            bj0 bj0Var3 = bj0.this;
                                            qd[] qdVarArr2 = qdVarArr;
                                            Purchase purchase2 = purchase;
                                            TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction2 = tL_payments_assignPlayMarketTransaction;
                                            k5 k5Var3 = k5Var2;
                                            fj0 fj0Var3 = fj0Var2;
                                            AtomicInteger atomicInteger3 = atomicInteger2;
                                            AtomicInteger atomicInteger4 = atomicInteger;
                                            lw6 lw6Var2 = lw6Var;
                                            pl.e3(new vi0(qdVarArr2, (byte) 1));
                                            bj0Var3.b.remove(purchase2.b());
                                            if (!(tLObject instanceof TLRPC.Updates)) {
                                                StringBuilder sb2 = new StringBuilder("BillingController.onPurchasesUpdatedInternal: ");
                                                sb2.append(purchase2.a());
                                                sb2.append(" purchase is purchased and failed to assign: ");
                                                io9.r(tL_error == null ? null : tL_error.text, sb2);
                                                Runnable runnable2 = bj0Var3.h;
                                                if (runnable2 != null) {
                                                    runnable2.run();
                                                    bj0Var3.h = null;
                                                }
                                                if (tL_error != null) {
                                                    rt7.e().m(rt7.p5, tL_payments_assignPlayMarketTransaction2, tL_error);
                                                }
                                                pl.e3(new zi0(atomicInteger3, atomicInteger4, lw6Var2, (byte) 2));
                                                return;
                                            }
                                            ef4.b("BillingController.onPurchasesUpdatedInternal: " + purchase2.a() + " purchase is purchased and now assigned");
                                            if (tL_payments_assignPlayMarketTransaction2.purpose instanceof TLRPC.TL_inputStorePaymentAuthCode) {
                                                ArrayList z0 = kh7.z0((TLRPC.Updates) tLObject, TL_update.TL_updateSentPhoneCode.class);
                                                int size = z0.size();
                                                int i7 = 0;
                                                while (i7 < size) {
                                                    Object obj3 = z0.get(i7);
                                                    i7++;
                                                    pl.e3(new lw6((Object) k5Var3, (Object) tL_payments_assignPlayMarketTransaction2, obj3, (byte) 18));
                                                }
                                            }
                                            kh7.s1(k5Var3.a).Z3((TLRPC.Updates) tLObject, false);
                                            ArrayList c2 = purchase2.c();
                                            int size2 = c2.size();
                                            int i8 = 0;
                                            while (i8 < size2) {
                                                Object obj4 = c2.get(i8);
                                                i8++;
                                                lv2 lv2Var = (lv2) bj0Var3.a.remove((String) obj4);
                                                if (lv2Var != null) {
                                                    lv2Var.accept(fj0Var3);
                                                }
                                            }
                                            bj0Var3.d(purchase2, tL_payments_assignPlayMarketTransaction2.purpose, new zi0(atomicInteger3, atomicInteger4, lw6Var2, (byte) 1));
                                            JSONObject jSONObject2 = purchase2.c;
                                            String optString3 = jSONObject2.optString("obfuscatedAccountId");
                                            String optString4 = jSONObject2.optString("obfuscatedProfileId");
                                            String str4 = ((optString3 == null && optString4 == null) ? null : new j5(optString3, optString4)).b;
                                            try {
                                                ef4.b("BillingUtilities.clearPurpose: got {" + str4 + "}");
                                                SerializedData serializedData = new SerializedData(Utilities.v(str4));
                                                gj0 a2 = gj0.a(serializedData.readInt32(true), serializedData);
                                                SerializedData serializedData2 = new SerializedData(8);
                                                serializedData2.writeInt64(a2.b);
                                                String f = Utilities.f(serializedData2.toByteArray());
                                                serializedData2.cleanup();
                                                ef4.b("BillingUtilities.clearPurpose: id_hex = ".concat(f));
                                                a.b.getSharedPreferences("purchases", 0).edit().remove(f).apply();
                                            } catch (Exception e3) {
                                                ef4.g(e3, true);
                                            }
                                        }
                                    };
                                    bj0Var = this;
                                    connectionsManager.sendRequest(tL_payments_assignPlayMarketTransaction, requestDelegate, i6);
                                    b = 0;
                                }
                                i = 1;
                            }
                        }
                        ef4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased, but failed to extract saved payload");
                        bj0Var2 = this;
                        b2 = (byte) 0;
                        i3 = 1;
                        fj0Var2 = fj0Var;
                    }
                }
                z38Var = null;
                if (z38Var != null) {
                }
                ef4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased, but failed to extract saved payload");
                bj0Var2 = this;
                b2 = (byte) 0;
                i3 = 1;
                fj0Var2 = fj0Var;
            } else {
                b = b2;
                bj0Var = bj0Var2;
                StringBuilder sb2 = new StringBuilder("BillingController.onPurchasesUpdatedInternal: ");
                sb2.append(purchase.a());
                sb2.append(" purchase is (state=");
                i = 1;
                sb2.append(jSONObject.optInt("purchaseState", 1) != 4 ? 1 : 2);
                sb2.append("), (isAcknowledged=");
                sb2.append(jSONObject.optBoolean("acknowledged", true));
                io9.r(")", sb2);
            }
            bj0Var2 = bj0Var;
            i3 = i;
            b2 = b;
            fj0Var2 = fj0Var;
        }
        if (atomicInteger.get() != 0 || lw6Var == null) {
            return;
        }
        lw6Var.run();
    }

    public final void n(fj0 fj0Var, List list) {
        ef4.b("Billing: Query product details finished " + fj0Var + ", " + list);
        byte b = 0;
        if (fj0Var.a != 0) {
            r();
            int i = this.j - 1;
            this.j = i;
            if (i > 0) {
                pl.f3(new wi0(this, b), i == 2 ? 1000L : 10000L);
                return;
            }
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            nv8 nv8Var = (nv8) it.next();
            if (nv8Var.c.equals("telegram_premium")) {
                l = nv8Var;
            }
        }
        if (l == null) {
            r();
            return;
        }
        boolean z = n;
        int i2 = rt7.o5;
        if (z) {
            n = false;
            rt7.e().m(i2, new Object[0]);
        }
        rt7.e().m(i2, new Object[0]);
    }

    public final void o(List list, aj0 aj0Var) {
        if (!j()) {
            xob.c("Billing: Controller should be ready for this call!");
            return;
        }
        e59 e59Var = new e59((byte) 1, false);
        if (list == null || list.isEmpty()) {
            zf6.i("Product list cannot be empty.");
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            d79 d79Var = (d79) it.next();
            if (!"play_pass_subs".equals(d79Var.b)) {
                hashSet.add(d79Var.b);
            }
        }
        if (hashSet.size() > 1) {
            zf6.i("All products should be of the same product type.");
            return;
        }
        esd p = esd.p(list);
        e59Var.b = p;
        if (p == null) {
            zf6.i("Product list must be set to a non empty list.");
            return;
        }
        this.d.c(new ct8(e59Var), new bh0(aj0Var, (byte) 2));
    }

    public final void p(String str, a59 a59Var) {
        ti0 ti0Var = this.d;
        ti0Var.getClass();
        if (ti0.f(new nhd(ti0Var, a59Var, str), 30000L, new yv4((Object) ti0Var, (Object) a59Var, (byte) 18), ti0Var.r(), ti0Var.e()) == null) {
            fj0 u = ti0Var.u();
            ti0Var.y(25, 9, u);
            srd srdVar = esd.b;
            a59Var.a(u, mud.e);
        }
    }

    public final void q() {
        if (j()) {
            return;
        }
        try {
            hj0.a(this.c);
            if (e21.b()) {
                return;
            }
            this.d.d(this);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
