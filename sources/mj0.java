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
import org.telegram.tlgen.TLMethod_help_saveAppLog;
import org.telegram.tlgen.TLMethod_payments_assignPlayMarketTransaction;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class mj0 implements fj0 {
    public static final lb9 k;
    public static jz8 l;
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
        j5 j5Var = new j5();
        j5Var.b = "subs";
        j5Var.a = "telegram_premium";
        k = j5Var.a();
    }

    public mj0(Context context) {
        ej0 r1eVar;
        nk nkVar = new nk(context);
        nkVar.a = new gpe();
        nkVar.c = this;
        if (context == null) {
            vi6.i("Please provide a valid Context.");
            throw null;
        }
        if (((mj0) nkVar.c) == null) {
            vi6.i("Please provide a valid listener for purchases updates.");
            throw null;
        }
        if (((gpe) nkVar.a) == null) {
            vi6.i("Pending purchases for one-time products must be supported.");
            throw null;
        }
        ((gpe) nkVar.a).getClass();
        mj0 mj0Var = (mj0) nkVar.c;
        gpe gpeVar = (gpe) nkVar.a;
        if (mj0Var != null) {
            mj0 mj0Var2 = (mj0) nkVar.c;
            r1eVar = nkVar.a() ? new r1e(gpeVar, context, mj0Var2, nkVar) : new ej0(gpeVar, context, mj0Var2, nkVar);
        } else {
            r1eVar = nkVar.a() ? new r1e(gpeVar, context, nkVar) : new ej0(gpeVar, context, nkVar);
        }
        this.d = r1eVar;
    }

    public static String f(String str, int i, long j, boolean z) {
        if (str == null || str.isEmpty()) {
            return String.valueOf(j);
        }
        if ("TON".equalsIgnoreCase(str)) {
            return "TON " + (j / 1.0E9d);
        }
        if ("XTR".equalsIgnoreCase(str)) {
            return "XTR ".concat(wi6.E(j, ','));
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
        xw7.e().m(xw7.r5, new Object[0]);
    }

    @Override // fj0
    public final void a(pj0 pj0Var) {
        zf4.b("Billing: Setup finished with result " + pj0Var);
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
            o(Collections.singletonList(k), new ij0(this, (byte) 1));
        } catch (Exception e) {
            zf4.g(e, true);
        }
        byte b = 2;
        p("inapp", new ij0(this, b));
        p("subs", new ij0(this, b));
        ArrayList arrayList = this.i;
        if (arrayList.isEmpty()) {
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            bm.g3((Runnable) arrayList.get(i));
        }
        arrayList.clear();
    }

    @Override // fj0
    public final void b() {
        zf4.b("Billing: Service disconnected");
        int i = this.g ? 15000 : 5000;
        this.g = true;
        bm.h3(new hj0(this, (byte) 1), i);
    }

    public final void c(String str, dw2 dw2Var) {
        this.a.put(str, dw2Var);
    }

    public final void d(Purchase purchase, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, Runnable runnable) {
        if ((inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiftCode) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiveaway) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentAuthCode)) {
            zf4.b("BillingController consumeGiftPurchase " + inputStorePaymentPurpose + " " + purchase.a() + " " + purchase.b());
            String b = purchase.b();
            if (b == null) {
                vi6.i("Purchase token must be set");
                return;
            }
            aw2 aw2Var = new aw2();
            aw2Var.a = b;
            this.d.a(aw2Var, new cf((Object) inputStorePaymentPurpose, (Object) purchase, (Object) runnable, (byte) 4));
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
        ej0 ej0Var = this.d;
        ej0Var.getClass();
        return ej0Var.o();
    }

    public final void k(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list) {
        l(activity, k5Var, inputStorePaymentPurpose, list, null, false);
    }

    public final void l(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, syd sydVar, boolean z) {
        if (!j() || activity == null) {
            return;
        }
        if (((inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift)) && !z) {
            zf4.b("BillingController.launchBillingFlow, checking consumables");
            p("inapp", new ei(this, activity, k5Var, inputStorePaymentPurpose, list, sydVar));
            return;
        }
        if (z) {
            zf4.b("BillingController.launchBillingFlow, consumables checked, launching flow...");
        }
        boolean o2 = znc.h(k5Var.a).o();
        int i = k5Var.a;
        boolean z2 = false;
        String encodeToString = o2 ? Base64.encodeToString(String.valueOf(znc.h(i).e()).getBytes(ul1.a), 0) : Base64.encodeToString(nu9.k(i, "account-").getBytes(ul1.a), 0);
        long nextLong = Utilities.b.nextLong();
        zf4.b("BillingUtilities.savePurpose id=" + nextLong + " paymentPurpose=" + inputStorePaymentPurpose);
        SerializedData serializedData = new SerializedData(8);
        serializedData.writeInt64(nextLong);
        String f = Utilities.f(serializedData.toByteArray());
        serializedData.cleanup();
        zf4.b("BillingUtilities.savePurpose id_hex=" + f + " paymentPurpose=" + inputStorePaymentPurpose);
        qj0 qj0Var = new qj0();
        qj0Var.b = nextLong;
        qj0Var.a = 1;
        qj0Var.c = inputStorePaymentPurpose;
        SerializedData serializedData2 = new SerializedData(qj0Var.getObjectSize());
        qj0Var.serializeToStream(serializedData2);
        String f2 = Utilities.f(serializedData2.toByteArray());
        serializedData2.cleanup();
        syd sydVar2 = null;
        if (qj0Var.getObjectSize() > 28) {
            zf4.b("BillingUtilities.savePurpose: sending short version, original size is " + qj0Var.getObjectSize() + " bytes");
            qj0Var.a = 0;
            qj0Var.c = null;
        }
        SerializedData serializedData3 = new SerializedData(qj0Var.getObjectSize());
        qj0Var.serializeToStream(serializedData3);
        String f3 = Utilities.f(serializedData3.toByteArray());
        serializedData3.cleanup();
        a.b.getSharedPreferences("purchases", 0).edit().putString(f, f2).apply();
        zf4.b("BillingUtilities.savePurpose: saved {" + f2 + "} under " + f);
        StringBuilder sb = new StringBuilder("BillingUtilities.savePurpose: but sending {");
        sb.append(f3);
        sb.append("}");
        zf4.b(sb.toString());
        yd3 yd3Var = new yd3();
        yd3Var.b = (byte) 0;
        yd3Var.a = true;
        ArrayList arrayList = new ArrayList(list);
        if (sydVar != null) {
            yd3Var = new yd3();
            yd3Var.c = (String) sydVar.b;
            yd3Var.b = sydVar.a;
        }
        ej0 ej0Var = this.d;
        boolean isEmpty = arrayList.isEmpty();
        if (isEmpty) {
            vi6.i("Details of the products must be provided.");
            return;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((nj0) obj) == null) {
                vi6.i("ProductDetailsParams cannot be null.");
                return;
            }
        }
        oj0 oj0Var = new oj0();
        if (!isEmpty && !((nj0) arrayList.get(0)).a.b.optString("packageName").isEmpty()) {
            z2 = true;
        }
        oj0Var.b = z2;
        oj0Var.a = encodeToString;
        oj0Var.c = f3;
        boolean isEmpty2 = TextUtils.isEmpty((String) yd3Var.c);
        if (yd3Var.a || !isEmpty2) {
            sydVar2 = new syd();
            sydVar2.b = (String) yd3Var.c;
            sydVar2.a = yd3Var.b;
        } else {
            vi6.i("Old SKU purchase information(token/id) or original external transaction id must be provided.");
        }
        oj0Var.d = sydVar2;
        oj0Var.f = new ArrayList();
        oj0Var.e = jyd.p(arrayList);
        int i3 = ej0Var.b(activity, oj0Var).a;
        if (i3 != 0) {
            StringBuilder sb2 = new StringBuilder("Billing: Launch Error: ");
            sb2.append(i3);
            sb2.append(", ");
            sb2.append(encodeToString);
            sb2.append(", ");
            nu9.s(f3, sb2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x017f  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(pj0 pj0Var, List list, final lz6 lz6Var) {
        byte b;
        int i;
        mj0 mj0Var;
        byte b2;
        TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose;
        k5 a;
        a88 a88Var;
        k5 k5Var;
        mj0 mj0Var2 = this;
        final pj0 pj0Var2 = pj0Var;
        zf4.b("Billing: Purchases updated: " + pj0Var2 + ", " + list);
        int i2 = pj0Var2.a;
        ?? r10 = 0;
        boolean z = false;
        int i3 = 1;
        if (i2 != 0) {
            if (i2 == 1) {
                TLMethod_help_saveAppLog tLMethod_help_saveAppLog = new TLMethod_help_saveAppLog();
                TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
                tL_inputAppEvent.time = ConnectionsManager.getInstance(znc.t0).getCurrentTime();
                tL_inputAppEvent.type = "premium.promo_screen_fail";
                tL_inputAppEvent.data = new TLRPC.TL_jsonNull();
                tLMethod_help_saveAppLog.events.add(tL_inputAppEvent);
                ConnectionsManager.getInstance(znc.t0).sendRequest(tLMethod_help_saveAppLog, new eh2(z ? 1 : 0));
            }
            Runnable runnable = mj0Var2.h;
            if (runnable != null) {
                runnable.run();
                mj0Var2.h = null;
            }
            if (lz6Var != null) {
                lz6Var.run();
                return;
            }
            return;
        }
        if (list == null || list.isEmpty()) {
            if (lz6Var != null) {
                lz6Var.run();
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
                b = r10;
                i = i3;
                mj0Var = mj0Var2;
                zf4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is already requesting...");
            } else if (jSONObject.optInt("purchaseState", i3) != 4) {
                String optString = jSONObject.optString("obfuscatedAccountId");
                String optString2 = jSONObject.optString("obfuscatedProfileId");
                j5 j5Var = (optString == null && optString2 == null) ? null : new j5(optString, optString2, r10);
                if (j5Var == null) {
                    zf4.b("Billing: Extract payload. No AccountIdentifiers");
                } else {
                    String str = j5Var.a;
                    String str2 = j5Var.b;
                    if (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) {
                        zf4.b("Billing: Extract payload. Empty AccountIdentifiers");
                    } else {
                        try {
                            inputStorePaymentPurpose = rj0.b(str2);
                        } catch (Exception e) {
                            zf4.e("Billing: Extract payload, failed to get purpose", e);
                            inputStorePaymentPurpose = null;
                        }
                        String str3 = new String(Base64.decode(str, (int) r10), ul1.a);
                        zf4.b("Billing: Extract payload. obfuscatedAccountIdString=".concat(str3));
                        if (str3.startsWith("account-")) {
                            try {
                                a = k5.a(Integer.parseInt(str3.substring(8)));
                            } catch (Exception e2) {
                                zf4.e("Billing: Extract Payload", e2);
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
                                if (znc.h(k5Var.a).e() == parseLong) {
                                    break;
                                } else {
                                    i4++;
                                }
                            }
                            if (k5Var == null) {
                                zf4.b("Billing: Extract payload. AccountInstance not found, accountId=" + parseLong);
                            } else {
                                a = k5Var;
                            }
                        }
                        a88Var = new a88(a, inputStorePaymentPurpose);
                        if (a88Var != null) {
                            Object obj = a88Var.a;
                            Object obj2 = a88Var.b;
                            if (obj != null && obj2 != null) {
                                if (jSONObject.optBoolean("acknowledged", true)) {
                                    mj0Var = this;
                                    zf4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased and acknowledged: consuming");
                                    atomicInteger.incrementAndGet();
                                    b = 0;
                                    mj0Var.d(purchase, (TLRPC.InputStorePaymentPurpose) obj2, new kj0(atomicInteger2, atomicInteger, lz6Var, b));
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
                                    zf4.b(sb.toString());
                                    set.add(purchase.b());
                                    final TLMethod_payments_assignPlayMarketTransaction tLMethod_payments_assignPlayMarketTransaction = new TLMethod_payments_assignPlayMarketTransaction();
                                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                    tLMethod_payments_assignPlayMarketTransaction.receipt = tL_dataJSON;
                                    tL_dataJSON.data = purchase.a;
                                    tLMethod_payments_assignPlayMarketTransaction.purpose = (TLRPC.InputStorePaymentPurpose) obj2;
                                    final de[] deVarArr = new de[1];
                                    bm.g3(new gj0(deVarArr, (byte) 0));
                                    atomicInteger.incrementAndGet();
                                    int i6 = tLMethod_payments_assignPlayMarketTransaction.purpose instanceof TLRPC.TL_inputStorePaymentAuthCode ? 65608 : 65600;
                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                                    RequestDelegate requestDelegate = new RequestDelegate() { // from class: jj0
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            mj0 mj0Var3 = mj0.this;
                                            de[] deVarArr2 = deVarArr;
                                            Purchase purchase2 = purchase;
                                            TLMethod_payments_assignPlayMarketTransaction tLMethod_payments_assignPlayMarketTransaction2 = tLMethod_payments_assignPlayMarketTransaction;
                                            k5 k5Var3 = k5Var2;
                                            pj0 pj0Var3 = pj0Var2;
                                            AtomicInteger atomicInteger3 = atomicInteger2;
                                            AtomicInteger atomicInteger4 = atomicInteger;
                                            lz6 lz6Var2 = lz6Var;
                                            bm.g3(new gj0(deVarArr2, (byte) 1));
                                            mj0Var3.b.remove(purchase2.b());
                                            if (!(tLObject instanceof TLRPC.Updates)) {
                                                StringBuilder sb2 = new StringBuilder("BillingController.onPurchasesUpdatedInternal: ");
                                                sb2.append(purchase2.a());
                                                sb2.append(" purchase is purchased and failed to assign: ");
                                                nu9.s(tL_error == null ? null : tL_error.text, sb2);
                                                Runnable runnable2 = mj0Var3.h;
                                                if (runnable2 != null) {
                                                    runnable2.run();
                                                    mj0Var3.h = null;
                                                }
                                                if (tL_error != null) {
                                                    xw7.e().m(xw7.s5, tLMethod_payments_assignPlayMarketTransaction2, tL_error);
                                                }
                                                bm.g3(new kj0(atomicInteger3, atomicInteger4, lz6Var2, (byte) 2));
                                                return;
                                            }
                                            zf4.b("BillingController.onPurchasesUpdatedInternal: " + purchase2.a() + " purchase is purchased and now assigned");
                                            if (tLMethod_payments_assignPlayMarketTransaction2.purpose instanceof TLRPC.TL_inputStorePaymentAuthCode) {
                                                ArrayList z0 = pk7.z0((TLRPC.Updates) tLObject, TL_update.TL_updateSentPhoneCode.class);
                                                int size = z0.size();
                                                int i7 = 0;
                                                while (i7 < size) {
                                                    Object obj3 = z0.get(i7);
                                                    i7++;
                                                    bm.g3(new lz6((Object) k5Var3, (Object) tLMethod_payments_assignPlayMarketTransaction2, obj3, (byte) 17));
                                                }
                                            }
                                            pk7.u1(k5Var3.a).b4((TLRPC.Updates) tLObject, false);
                                            ArrayList c2 = purchase2.c();
                                            int size2 = c2.size();
                                            int i8 = 0;
                                            while (i8 < size2) {
                                                Object obj4 = c2.get(i8);
                                                i8++;
                                                dw2 dw2Var = (dw2) mj0Var3.a.remove((String) obj4);
                                                if (dw2Var != null) {
                                                    dw2Var.accept(pj0Var3);
                                                }
                                            }
                                            mj0Var3.d(purchase2, tLMethod_payments_assignPlayMarketTransaction2.purpose, new kj0(atomicInteger3, atomicInteger4, lz6Var2, (byte) 1));
                                            JSONObject jSONObject2 = purchase2.c;
                                            String optString3 = jSONObject2.optString("obfuscatedAccountId");
                                            String optString4 = jSONObject2.optString("obfuscatedProfileId");
                                            String str4 = ((optString3 == null && optString4 == null) ? null : new j5(optString3, optString4, false)).b;
                                            try {
                                                zf4.b("BillingUtilities.clearPurpose: got {" + str4 + "}");
                                                SerializedData serializedData = new SerializedData(Utilities.v(str4));
                                                qj0 a2 = qj0.a(serializedData.readInt32(true), serializedData);
                                                SerializedData serializedData2 = new SerializedData(8);
                                                serializedData2.writeInt64(a2.b);
                                                String f = Utilities.f(serializedData2.toByteArray());
                                                serializedData2.cleanup();
                                                zf4.b("BillingUtilities.clearPurpose: id_hex = ".concat(f));
                                                a.b.getSharedPreferences("purchases", 0).edit().remove(f).apply();
                                            } catch (Exception e3) {
                                                zf4.g(e3, true);
                                            }
                                        }
                                    };
                                    mj0Var = this;
                                    connectionsManager.sendRequest(tLMethod_payments_assignPlayMarketTransaction, requestDelegate, i6);
                                    b = 0;
                                }
                                i = 1;
                            }
                        }
                        zf4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased, but failed to extract saved payload");
                        mj0Var2 = this;
                        b2 = (byte) 0;
                        i3 = 1;
                        pj0Var2 = pj0Var;
                        r10 = b2;
                    }
                }
                a88Var = null;
                if (a88Var != null) {
                }
                zf4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased, but failed to extract saved payload");
                mj0Var2 = this;
                b2 = (byte) 0;
                i3 = 1;
                pj0Var2 = pj0Var;
                r10 = b2;
            } else {
                b = r10;
                mj0Var = mj0Var2;
                StringBuilder sb2 = new StringBuilder("BillingController.onPurchasesUpdatedInternal: ");
                sb2.append(purchase.a());
                sb2.append(" purchase is (state=");
                i = 1;
                sb2.append(jSONObject.optInt("purchaseState", 1) != 4 ? 1 : 2);
                sb2.append("), (isAcknowledged=");
                sb2.append(jSONObject.optBoolean("acknowledged", true));
                nu9.s(")", sb2);
            }
            mj0Var2 = mj0Var;
            i3 = i;
            b2 = b;
            pj0Var2 = pj0Var;
            r10 = b2;
        }
        if (atomicInteger.get() != 0 || lz6Var == null) {
            return;
        }
        lz6Var.run();
    }

    public final void n(pj0 pj0Var, List list) {
        zf4.b("Billing: Query product details finished " + pj0Var + ", " + list);
        byte b = 0;
        if (pj0Var.a != 0) {
            r();
            int i = this.j - 1;
            this.j = i;
            if (i > 0) {
                bm.h3(new hj0(this, b), i == 2 ? 1000L : 10000L);
                return;
            }
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jz8 jz8Var = (jz8) it.next();
            if (jz8Var.c.equals("telegram_premium")) {
                l = jz8Var;
            }
        }
        if (l == null) {
            r();
            return;
        }
        boolean z = n;
        int i2 = xw7.r5;
        if (z) {
            n = false;
            xw7.e().m(i2, new Object[0]);
        }
        xw7.e().m(i2, new Object[0]);
    }

    public final void o(List list, lj0 lj0Var) {
        if (!j()) {
            cub.b("Billing: Controller should be ready for this call!");
            return;
        }
        wh8 wh8Var = new wh8((byte) 5);
        if (list == null || list.isEmpty()) {
            vi6.i("Product list cannot be empty.");
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            lb9 lb9Var = (lb9) it.next();
            if (!"play_pass_subs".equals(lb9Var.b)) {
                hashSet.add(lb9Var.b);
            }
        }
        if (hashSet.size() > 1) {
            vi6.i("All products should be of the same product type.");
            return;
        }
        jyd p = jyd.p(list);
        wh8Var.b = p;
        if (p == null) {
            vi6.i("Product list must be set to a non empty list.");
            return;
        }
        this.d.c(new en4(wh8Var), new mh0(lj0Var, (byte) 2));
    }

    public final void p(String str, i99 i99Var) {
        ej0 ej0Var = this.d;
        ej0Var.getClass();
        if (ej0.f(new tnd(ej0Var, i99Var, str), 30000L, new dx4((Object) ej0Var, (Object) i99Var, (byte) 18), ej0Var.r(), ej0Var.e()) == null) {
            pj0 u = ej0Var.u();
            ej0Var.x(25, 9, u);
            xxd xxdVar = jyd.b;
            i99Var.a(u, t0e.e);
        }
    }

    public final void q() {
        if (j()) {
            return;
        }
        try {
            rj0.a(this.c);
            if (l21.b()) {
                return;
            }
            this.d.d(this);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
