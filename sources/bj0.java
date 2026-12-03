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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class bj0 implements ui0 {
    public static final u59 k;
    public static gu8 l;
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
        ti0 utdVar;
        bk bkVar = new bk(context);
        bkVar.a = new khe();
        bkVar.c = this;
        if (context == null) {
            pf6.i("Please provide a valid Context.");
            throw null;
        }
        if (((bj0) bkVar.c) == null) {
            pf6.i("Please provide a valid listener for purchases updates.");
            throw null;
        }
        if (((khe) bkVar.a) == null) {
            pf6.i("Pending purchases for one-time products must be supported.");
            throw null;
        }
        ((khe) bkVar.a).getClass();
        bj0 bj0Var = (bj0) bkVar.c;
        khe kheVar = (khe) bkVar.a;
        if (bj0Var != null) {
            bj0 bj0Var2 = (bj0) bkVar.c;
            utdVar = bkVar.a() ? new utd(kheVar, context, bj0Var2, bkVar) : new ti0(kheVar, context, bj0Var2, bkVar);
        } else {
            utdVar = bkVar.a() ? new utd(kheVar, context, bkVar) : new ti0(kheVar, context, bkVar);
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
            return "XTR ".concat(qf6.E(j, ','));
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
        es7.e().m(es7.m5, new Object[0]);
    }

    @Override // ui0
    public final void a(fj0 fj0Var) {
        ve4.b("Billing: Setup finished with result " + fj0Var);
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
            ve4.g(e, true);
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
        ve4.b("Billing: Service disconnected");
        int i = this.g ? 15000 : 5000;
        this.g = true;
        pl.f3(new wi0(this, (byte) 1), i);
    }

    public final void c(String str, mv2 mv2Var) {
        this.a.put(str, mv2Var);
    }

    public final void d(Purchase purchase, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, Runnable runnable) {
        if ((inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiftCode) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiveaway) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentAuthCode)) {
            ve4.b("BillingController consumeGiftPurchase " + inputStorePaymentPurpose + " " + purchase.a() + " " + purchase.b());
            String b = purchase.b();
            if (b == null) {
                pf6.i("Purchase token must be set");
                return;
            }
            jv2 jv2Var = new jv2();
            jv2Var.a = b;
            this.d.a(jv2Var, new qe((Object) inputStorePaymentPurpose, (Object) purchase, (Object) runnable, (byte) 4));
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
            ve4.b("BillingController.launchBillingFlow, checking consumables");
            p("inapp", new sh(this, activity, k5Var, inputStorePaymentPurpose, list, dj0Var));
            return;
        }
        if (z) {
            ve4.b("BillingController.launchBillingFlow, consumables checked, launching flow...");
        }
        boolean o2 = ygc.h(k5Var.a).o();
        int i = k5Var.a;
        boolean z2 = false;
        String encodeToString = o2 ? Base64.encodeToString(String.valueOf(ygc.h(i).e()).getBytes(nl1.a), 0) : Base64.encodeToString(ep9.j(i, "account-").getBytes(nl1.a), 0);
        long nextLong = Utilities.b.nextLong();
        ve4.b("BillingUtilities.savePurpose id=" + nextLong + " paymentPurpose=" + inputStorePaymentPurpose);
        SerializedData serializedData = new SerializedData(8);
        serializedData.writeInt64(nextLong);
        String f = Utilities.f(serializedData.toByteArray());
        serializedData.cleanup();
        ve4.b("BillingUtilities.savePurpose id_hex=" + f + " paymentPurpose=" + inputStorePaymentPurpose);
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
            ve4.b("BillingUtilities.savePurpose: sending short version, original size is " + gj0Var.getObjectSize() + " bytes");
            gj0Var.a = 0;
            gj0Var.c = null;
        }
        SerializedData serializedData3 = new SerializedData(gj0Var.getObjectSize());
        gj0Var.serializeToStream(serializedData3);
        String f3 = Utilities.f(serializedData3.toByteArray());
        serializedData3.cleanup();
        a.b.getSharedPreferences("purchases", 0).edit().putString(f, f2).apply();
        ve4.b("BillingUtilities.savePurpose: saved {" + f2 + "} under " + f);
        StringBuilder sb = new StringBuilder("BillingUtilities.savePurpose: but sending {");
        sb.append(f3);
        sb.append("}");
        ve4.b(sb.toString());
        id3 id3Var = new id3();
        id3Var.b = (byte) 0;
        id3Var.a = true;
        ArrayList arrayList = new ArrayList(list);
        if (dj0Var != null) {
            id3Var = new id3();
            id3Var.c = (String) dj0Var.b;
            id3Var.b = dj0Var.a;
        }
        ti0 ti0Var = this.d;
        boolean isEmpty = arrayList.isEmpty();
        if (isEmpty) {
            pf6.i("Details of the products must be provided.");
            return;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((cj0) obj) == null) {
                pf6.i("ProductDetailsParams cannot be null.");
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
        boolean isEmpty2 = TextUtils.isEmpty((String) id3Var.c);
        if (id3Var.a || !isEmpty2) {
            dj0Var2 = new dj0();
            dj0Var2.b = (String) id3Var.c;
            dj0Var2.a = id3Var.b;
        } else {
            pf6.i("Old SKU purchase information(token/id) or original external transaction id must be provided.");
        }
        ej0Var.d = dj0Var2;
        ej0Var.f = new ArrayList();
        ej0Var.e = oqd.p(arrayList);
        int i3 = ti0Var.b(activity, ej0Var).a;
        if (i3 != 0) {
            StringBuilder sb2 = new StringBuilder("Billing: Launch Error: ");
            sb2.append(i3);
            sb2.append(", ");
            sb2.append(encodeToString);
            sb2.append(", ");
            ep9.r(f3, sb2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x017f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(fj0 fj0Var, List list, final bw6 bw6Var) {
        byte b;
        int i;
        bj0 bj0Var;
        TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose;
        k5 a;
        r28 r28Var;
        k5 k5Var;
        bj0 bj0Var2 = this;
        final fj0 fj0Var2 = fj0Var;
        ve4.b("Billing: Purchases updated: " + fj0Var2 + ", " + list);
        int i2 = fj0Var2.a;
        byte b2 = 0;
        int i3 = 1;
        if (i2 != 0) {
            if (i2 == 1) {
                TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
                TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
                tL_inputAppEvent.time = ConnectionsManager.getInstance(ygc.t0).getCurrentTime();
                tL_inputAppEvent.type = "premium.promo_screen_fail";
                tL_inputAppEvent.data = new TLRPC.TL_jsonNull();
                tL_help_saveAppLog.events.add(tL_inputAppEvent);
                ConnectionsManager.getInstance(ygc.t0).sendRequest(tL_help_saveAppLog, new og2(b2));
            }
            Runnable runnable = bj0Var2.h;
            if (runnable != null) {
                runnable.run();
                bj0Var2.h = null;
            }
            if (bw6Var != null) {
                bw6Var.run();
                return;
            }
            return;
        }
        if (list == null || list.isEmpty()) {
            if (bw6Var != null) {
                bw6Var.run();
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
                ve4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is already requesting...");
            } else if (jSONObject.optInt("purchaseState", i3) != 4) {
                String optString = jSONObject.optString("obfuscatedAccountId");
                String optString2 = jSONObject.optString("obfuscatedProfileId");
                j5 j5Var = (optString == null && optString2 == null) ? null : new j5(optString, optString2);
                if (j5Var == null) {
                    ve4.b("Billing: Extract payload. No AccountIdentifiers");
                } else {
                    String str = j5Var.a;
                    String str2 = j5Var.b;
                    if (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) {
                        ve4.b("Billing: Extract payload. Empty AccountIdentifiers");
                    } else {
                        try {
                            inputStorePaymentPurpose = hj0.b(str2);
                        } catch (Exception e) {
                            ve4.e("Billing: Extract payload, failed to get purpose", e);
                            inputStorePaymentPurpose = null;
                        }
                        String str3 = new String(Base64.decode(str, b2), nl1.a);
                        ve4.b("Billing: Extract payload. obfuscatedAccountIdString=".concat(str3));
                        if (str3.startsWith("account-")) {
                            try {
                                a = k5.a(Integer.parseInt(str3.substring(8)));
                            } catch (Exception e2) {
                                ve4.e("Billing: Extract Payload", e2);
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
                                if (ygc.h(k5Var.a).e() == parseLong) {
                                    break;
                                } else {
                                    i4++;
                                }
                            }
                            if (k5Var == null) {
                                ve4.b("Billing: Extract payload. AccountInstance not found, accountId=" + parseLong);
                            } else {
                                a = k5Var;
                            }
                        }
                        r28Var = new r28(a, inputStorePaymentPurpose);
                        if (r28Var != null) {
                            Object obj = r28Var.a;
                            Object obj2 = r28Var.b;
                            if (obj != null && obj2 != null) {
                                if (jSONObject.optBoolean("acknowledged", true)) {
                                    bj0Var = this;
                                    ve4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased and acknowledged: consuming");
                                    atomicInteger.incrementAndGet();
                                    b = 0;
                                    bj0Var.d(purchase, (TLRPC.InputStorePaymentPurpose) obj2, new zi0(atomicInteger2, atomicInteger, bw6Var, b));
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
                                    ve4.b(sb.toString());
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
                                            bw6 bw6Var2 = bw6Var;
                                            pl.e3(new vi0(qdVarArr2, (byte) 1));
                                            bj0Var3.b.remove(purchase2.b());
                                            if (!(tLObject instanceof TLRPC.Updates)) {
                                                StringBuilder sb2 = new StringBuilder("BillingController.onPurchasesUpdatedInternal: ");
                                                sb2.append(purchase2.a());
                                                sb2.append(" purchase is purchased and failed to assign: ");
                                                ep9.r(tL_error == null ? null : tL_error.text, sb2);
                                                Runnable runnable2 = bj0Var3.h;
                                                if (runnable2 != null) {
                                                    runnable2.run();
                                                    bj0Var3.h = null;
                                                }
                                                if (tL_error != null) {
                                                    es7.e().m(es7.n5, tL_payments_assignPlayMarketTransaction2, tL_error);
                                                }
                                                pl.e3(new zi0(atomicInteger3, atomicInteger4, bw6Var2, (byte) 2));
                                                return;
                                            }
                                            ve4.b("BillingController.onPurchasesUpdatedInternal: " + purchase2.a() + " purchase is purchased and now assigned");
                                            if (tL_payments_assignPlayMarketTransaction2.purpose instanceof TLRPC.TL_inputStorePaymentAuthCode) {
                                                ArrayList z0 = ah7.z0((TLRPC.Updates) tLObject, TL_update.TL_updateSentPhoneCode.class);
                                                int size = z0.size();
                                                int i7 = 0;
                                                while (i7 < size) {
                                                    Object obj3 = z0.get(i7);
                                                    i7++;
                                                    pl.e3(new bw6(k5Var3, tL_payments_assignPlayMarketTransaction2, (TL_update.TL_updateSentPhoneCode) obj3, (byte) 18));
                                                }
                                            }
                                            ah7.s1(k5Var3.a).Z3((TLRPC.Updates) tLObject, false);
                                            ArrayList c2 = purchase2.c();
                                            int size2 = c2.size();
                                            int i8 = 0;
                                            while (i8 < size2) {
                                                Object obj4 = c2.get(i8);
                                                i8++;
                                                mv2 mv2Var = (mv2) bj0Var3.a.remove((String) obj4);
                                                if (mv2Var != null) {
                                                    mv2Var.accept(fj0Var3);
                                                }
                                            }
                                            bj0Var3.d(purchase2, tL_payments_assignPlayMarketTransaction2.purpose, new zi0(atomicInteger3, atomicInteger4, bw6Var2, (byte) 1));
                                            JSONObject jSONObject2 = purchase2.c;
                                            String optString3 = jSONObject2.optString("obfuscatedAccountId");
                                            String optString4 = jSONObject2.optString("obfuscatedProfileId");
                                            String str4 = ((optString3 == null && optString4 == null) ? null : new j5(optString3, optString4)).b;
                                            try {
                                                ve4.b("BillingUtilities.clearPurpose: got {" + str4 + "}");
                                                SerializedData serializedData = new SerializedData(Utilities.v(str4));
                                                gj0 a2 = gj0.a(serializedData.readInt32(true), serializedData);
                                                SerializedData serializedData2 = new SerializedData(8);
                                                serializedData2.writeInt64(a2.b);
                                                String f = Utilities.f(serializedData2.toByteArray());
                                                serializedData2.cleanup();
                                                ve4.b("BillingUtilities.clearPurpose: id_hex = ".concat(f));
                                                a.b.getSharedPreferences("purchases", 0).edit().remove(f).apply();
                                            } catch (Exception e3) {
                                                ve4.g(e3, true);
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
                        ve4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased, but failed to extract saved payload");
                        bj0Var2 = this;
                        b2 = (byte) 0;
                        i3 = 1;
                        fj0Var2 = fj0Var;
                    }
                }
                r28Var = null;
                if (r28Var != null) {
                }
                ve4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased, but failed to extract saved payload");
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
                ep9.r(")", sb2);
            }
            bj0Var2 = bj0Var;
            i3 = i;
            b2 = b;
            fj0Var2 = fj0Var;
        }
        if (atomicInteger.get() != 0 || bw6Var == null) {
            return;
        }
        bw6Var.run();
    }

    public final void n(fj0 fj0Var, List list) {
        ve4.b("Billing: Query product details finished " + fj0Var + ", " + list);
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
            gu8 gu8Var = (gu8) it.next();
            if (gu8Var.c.equals("telegram_premium")) {
                l = gu8Var;
            }
        }
        if (l == null) {
            r();
            return;
        }
        boolean z = n;
        int i2 = es7.m5;
        if (z) {
            n = false;
            es7.e().m(i2, new Object[0]);
        }
        es7.e().m(i2, new Object[0]);
    }

    public final void o(List list, aj0 aj0Var) {
        if (!j()) {
            knb.g("Billing: Controller should be ready for this call!");
            return;
        }
        byte b = 2;
        gw8 gw8Var = new gw8(b);
        if (list == null || list.isEmpty()) {
            pf6.i("Product list cannot be empty.");
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            u59 u59Var = (u59) it.next();
            if (!"play_pass_subs".equals(u59Var.b)) {
                hashSet.add(u59Var.b);
            }
        }
        if (hashSet.size() > 1) {
            pf6.i("All products should be of the same product type.");
            return;
        }
        oqd p = oqd.p(list);
        gw8Var.b = p;
        if (p == null) {
            pf6.i("Product list must be set to a non empty list.");
            return;
        }
        this.d.c(new v59(gw8Var), new bh0(aj0Var, b));
    }

    public final void p(String str, r39 r39Var) {
        ti0 ti0Var = this.d;
        ti0Var.getClass();
        if (ti0.f(new yfd(ti0Var, r39Var, str), 30000L, new qv4((Object) ti0Var, (Object) r39Var, (byte) 18), ti0Var.r(), ti0Var.e()) == null) {
            fj0 u = ti0Var.u();
            ti0Var.y(25, 9, u);
            cqd cqdVar = oqd.b;
            r39Var.a(u, wsd.e);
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
            ve4.g(e, true);
        }
    }
}
