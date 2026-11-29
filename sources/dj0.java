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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class dj0 implements wi0 {
    public static final a39 k;
    public static kr8 l;
    public static dj0 m;
    public static boolean n;
    public static NumberFormat o;
    public final vi0 d;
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

    public dj0(Context context) {
        vi0 lqdVar;
        tk tkVar = new tk(context);
        tkVar.a = new dee();
        tkVar.c = this;
        if (context == null) {
            no5.i("Please provide a valid Context.");
            throw null;
        }
        if (((dj0) tkVar.c) == null) {
            no5.i("Please provide a valid listener for purchases updates.");
            throw null;
        }
        if (((dee) tkVar.a) == null) {
            no5.i("Pending purchases for one-time products must be supported.");
            throw null;
        }
        ((dee) tkVar.a).getClass();
        dj0 dj0Var = (dj0) tkVar.c;
        dee deeVar = (dee) tkVar.a;
        if (dj0Var != null) {
            dj0 dj0Var2 = (dj0) tkVar.c;
            lqdVar = tkVar.a() ? new lqd(deeVar, context, dj0Var2, tkVar) : new vi0(deeVar, context, dj0Var2, tkVar);
        } else {
            lqdVar = tkVar.a() ? new lqd(deeVar, context, tkVar) : new vi0(deeVar, context, tkVar);
        }
        this.d = lqdVar;
    }

    public static String f(String str, int i, long j, boolean z) {
        if (str == null || str.isEmpty()) {
            return String.valueOf(j);
        }
        if ("TON".equalsIgnoreCase(str)) {
            return "TON " + (j / 1.0E9d);
        }
        if ("XTR".equalsIgnoreCase(str)) {
            return "XTR ".concat(nd6.E(j, ','));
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

    public static dj0 h() {
        dj0 dj0Var = m;
        if (dj0Var != null) {
            return dj0Var;
        }
        dj0 dj0Var2 = new dj0(a.b);
        m = dj0Var2;
        return dj0Var2;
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
        op7.e().m(op7.m5, new Object[0]);
    }

    @Override // wi0
    public final void a(gj0 gj0Var) {
        fd4.b("Billing: Setup finished with result " + gj0Var);
        if (gj0Var.a != 0) {
            if (this.g) {
                return;
            }
            r();
            return;
        }
        this.g = false;
        this.j = 3;
        try {
            o(Collections.singletonList(k), new zi0(this, (byte) 1));
        } catch (Exception e) {
            fd4.g(e, true);
        }
        byte b = 2;
        p("inapp", new zi0(this, b));
        p("subs", new zi0(this, b));
        ArrayList arrayList = this.i;
        if (arrayList.isEmpty()) {
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            hm.c3((Runnable) arrayList.get(i));
        }
        arrayList.clear();
    }

    @Override // wi0
    public final void b() {
        fd4.b("Billing: Service disconnected");
        int i = this.g ? 15000 : 5000;
        this.g = true;
        hm.d3(new yi0(this, (byte) 1), i);
    }

    public final void c(String str, uu2 uu2Var) {
        this.a.put(str, uu2Var);
    }

    public final void d(Purchase purchase, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, Runnable runnable) {
        if ((inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiftCode) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiveaway) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentAuthCode)) {
            fd4.b("BillingController consumeGiftPurchase " + inputStorePaymentPurpose + " " + purchase.a() + " " + purchase.b());
            String b = purchase.b();
            if (b == null) {
                no5.i("Purchase token must be set");
                return;
            }
            ru2 ru2Var = new ru2();
            ru2Var.a = b;
            this.d.a(ru2Var, new jf((Object) inputStorePaymentPurpose, (Object) purchase, (Object) runnable, (byte) 4));
        }
    }

    public final String e(long j, String str) {
        return f(str, g(str), j, false);
    }

    public final int g(String str) {
        HashMap hashMap = this.c;
        ij0.a(hashMap);
        return ((Integer) Map.-EL.getOrDefault(hashMap, str, 0)).intValue();
    }

    public final boolean j() {
        vi0 vi0Var = this.d;
        vi0Var.getClass();
        return vi0Var.o();
    }

    public final void k(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list) {
        l(activity, k5Var, inputStorePaymentPurpose, list, null, false);
    }

    public final void l(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, nnd nndVar, boolean z) {
        if (!j() || activity == null) {
            return;
        }
        if (((inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift)) && !z) {
            fd4.b("BillingController.launchBillingFlow, checking consumables");
            p("inapp", new ki(this, activity, k5Var, inputStorePaymentPurpose, list, nndVar));
            return;
        }
        if (z) {
            fd4.b("BillingController.launchBillingFlow, consumables checked, launching flow...");
        }
        boolean o2 = aec.h(k5Var.a).o();
        int i = k5Var.a;
        boolean z2 = false;
        String encodeToString = o2 ? Base64.encodeToString(String.valueOf(aec.h(i).e()).getBytes(ll1.a), 0) : Base64.encodeToString(mk9.k(i, "account-").getBytes(ll1.a), 0);
        long nextLong = Utilities.b.nextLong();
        fd4.b("BillingUtilities.savePurpose id=" + nextLong + " paymentPurpose=" + inputStorePaymentPurpose);
        SerializedData serializedData = new SerializedData(8);
        serializedData.writeInt64(nextLong);
        String f = Utilities.f(serializedData.toByteArray());
        serializedData.cleanup();
        fd4.b("BillingUtilities.savePurpose id_hex=" + f + " paymentPurpose=" + inputStorePaymentPurpose);
        hj0 hj0Var = new hj0();
        hj0Var.b = nextLong;
        hj0Var.a = 1;
        hj0Var.c = inputStorePaymentPurpose;
        SerializedData serializedData2 = new SerializedData(hj0Var.getObjectSize());
        hj0Var.serializeToStream(serializedData2);
        String f2 = Utilities.f(serializedData2.toByteArray());
        serializedData2.cleanup();
        nnd nndVar2 = null;
        if (hj0Var.getObjectSize() > 28) {
            fd4.b("BillingUtilities.savePurpose: sending short version, original size is " + hj0Var.getObjectSize() + " bytes");
            hj0Var.a = 0;
            hj0Var.c = null;
        }
        SerializedData serializedData3 = new SerializedData(hj0Var.getObjectSize());
        hj0Var.serializeToStream(serializedData3);
        String f3 = Utilities.f(serializedData3.toByteArray());
        serializedData3.cleanup();
        a.b.getSharedPreferences("purchases", 0).edit().putString(f, f2).apply();
        fd4.b("BillingUtilities.savePurpose: saved {" + f2 + "} under " + f);
        StringBuilder sb = new StringBuilder("BillingUtilities.savePurpose: but sending {");
        sb.append(f3);
        sb.append("}");
        fd4.b(sb.toString());
        qc3 qc3Var = new qc3();
        qc3Var.b = (byte) 0;
        qc3Var.a = true;
        ArrayList arrayList = new ArrayList(list);
        if (nndVar != null) {
            qc3Var = new qc3();
            qc3Var.c = (String) nndVar.b;
            qc3Var.b = nndVar.a;
        }
        vi0 vi0Var = this.d;
        boolean isEmpty = arrayList.isEmpty();
        if (isEmpty) {
            no5.i("Details of the products must be provided.");
            return;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((ej0) obj) == null) {
                no5.i("ProductDetailsParams cannot be null.");
                return;
            }
        }
        fj0 fj0Var = new fj0();
        if (!isEmpty && !((ej0) arrayList.get(0)).a.b.optString("packageName").isEmpty()) {
            z2 = true;
        }
        fj0Var.b = z2;
        fj0Var.a = encodeToString;
        fj0Var.c = f3;
        boolean isEmpty2 = TextUtils.isEmpty((String) qc3Var.c);
        if (qc3Var.a || !isEmpty2) {
            nndVar2 = new nnd();
            nndVar2.b = (String) qc3Var.c;
            nndVar2.a = qc3Var.b;
        } else {
            no5.i("Old SKU purchase information(token/id) or original external transaction id must be provided.");
        }
        fj0Var.d = nndVar2;
        fj0Var.f = new ArrayList();
        fj0Var.e = end.p(arrayList);
        int i3 = vi0Var.b(activity, fj0Var).a;
        if (i3 != 0) {
            StringBuilder sb2 = new StringBuilder("Billing: Launch Error: ");
            sb2.append(i3);
            sb2.append(", ");
            sb2.append(encodeToString);
            sb2.append(", ");
            mk9.s(f3, sb2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x017f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(gj0 gj0Var, List list, final bu6 bu6Var) {
        byte b;
        int i;
        dj0 dj0Var;
        TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose;
        k5 a;
        b08 b08Var;
        k5 k5Var;
        dj0 dj0Var2 = this;
        final gj0 gj0Var2 = gj0Var;
        fd4.b("Billing: Purchases updated: " + gj0Var2 + ", " + list);
        int i2 = gj0Var2.a;
        byte b2 = 0;
        int i3 = 1;
        if (i2 != 0) {
            if (i2 == 1) {
                TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
                TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
                tL_inputAppEvent.time = ConnectionsManager.getInstance(aec.t0).getCurrentTime();
                tL_inputAppEvent.type = "premium.promo_screen_fail";
                tL_inputAppEvent.data = new TLRPC.TL_jsonNull();
                tL_help_saveAppLog.events.add(tL_inputAppEvent);
                ConnectionsManager.getInstance(aec.t0).sendRequest(tL_help_saveAppLog, new dg2(b2));
            }
            Runnable runnable = dj0Var2.h;
            if (runnable != null) {
                runnable.run();
                dj0Var2.h = null;
            }
            if (bu6Var != null) {
                bu6Var.run();
                return;
            }
            return;
        }
        if (list == null || list.isEmpty()) {
            if (bu6Var != null) {
                bu6Var.run();
                return;
            }
            return;
        }
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        final AtomicInteger atomicInteger2 = new AtomicInteger(0);
        dj0Var2.e = null;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final Purchase purchase = (Purchase) it.next();
            ArrayList c = purchase.c();
            JSONObject jSONObject = purchase.c;
            if (c.contains("telegram_premium")) {
                dj0Var2.e = purchase.a();
                dj0Var2.f = purchase.b();
            }
            String b3 = purchase.b();
            Set set = dj0Var2.b;
            if (set.contains(b3)) {
                b = b2;
                i = i3;
                dj0Var = dj0Var2;
                fd4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is already requesting...");
            } else if (jSONObject.optInt("purchaseState", i3) != 4) {
                String optString = jSONObject.optString("obfuscatedAccountId");
                String optString2 = jSONObject.optString("obfuscatedProfileId");
                j5 j5Var = (optString == null && optString2 == null) ? null : new j5(optString, optString2);
                if (j5Var == null) {
                    fd4.b("Billing: Extract payload. No AccountIdentifiers");
                } else {
                    String str = j5Var.a;
                    String str2 = j5Var.b;
                    if (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) {
                        fd4.b("Billing: Extract payload. Empty AccountIdentifiers");
                    } else {
                        try {
                            inputStorePaymentPurpose = ij0.b(str2);
                        } catch (Exception e) {
                            fd4.e("Billing: Extract payload, failed to get purpose", e);
                            inputStorePaymentPurpose = null;
                        }
                        String str3 = new String(Base64.decode(str, b2), ll1.a);
                        fd4.b("Billing: Extract payload. obfuscatedAccountIdString=".concat(str3));
                        if (str3.startsWith("account-")) {
                            try {
                                a = k5.a(Integer.parseInt(str3.substring(8)));
                            } catch (Exception e2) {
                                fd4.e("Billing: Extract Payload", e2);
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
                                if (aec.h(k5Var.a).e() == parseLong) {
                                    break;
                                } else {
                                    i4++;
                                }
                            }
                            if (k5Var == null) {
                                fd4.b("Billing: Extract payload. AccountInstance not found, accountId=" + parseLong);
                            } else {
                                a = k5Var;
                            }
                        }
                        b08Var = new b08(a, inputStorePaymentPurpose);
                        if (b08Var != null) {
                            Object obj = b08Var.a;
                            Object obj2 = b08Var.b;
                            if (obj != null && obj2 != null) {
                                if (jSONObject.optBoolean("acknowledged", true)) {
                                    dj0Var = this;
                                    fd4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased and acknowledged: consuming");
                                    atomicInteger.incrementAndGet();
                                    b = 0;
                                    dj0Var.d(purchase, (TLRPC.InputStorePaymentPurpose) obj2, new bj0(atomicInteger2, atomicInteger, bu6Var, b));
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
                                    fd4.b(sb.toString());
                                    set.add(purchase.b());
                                    final TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = new TLRPC.TL_payments_assignPlayMarketTransaction();
                                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                    tL_payments_assignPlayMarketTransaction.receipt = tL_dataJSON;
                                    tL_dataJSON.data = purchase.a;
                                    tL_payments_assignPlayMarketTransaction.purpose = (TLRPC.InputStorePaymentPurpose) obj2;
                                    final ie[] ieVarArr = new ie[1];
                                    hm.c3(new xi0(ieVarArr, (byte) 0));
                                    atomicInteger.incrementAndGet();
                                    int i6 = tL_payments_assignPlayMarketTransaction.purpose instanceof TLRPC.TL_inputStorePaymentAuthCode ? 65608 : 65600;
                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                                    RequestDelegate requestDelegate = new RequestDelegate() { // from class: aj0
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            dj0 dj0Var3 = dj0.this;
                                            ie[] ieVarArr2 = ieVarArr;
                                            Purchase purchase2 = purchase;
                                            TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction2 = tL_payments_assignPlayMarketTransaction;
                                            k5 k5Var3 = k5Var2;
                                            gj0 gj0Var3 = gj0Var2;
                                            AtomicInteger atomicInteger3 = atomicInteger2;
                                            AtomicInteger atomicInteger4 = atomicInteger;
                                            bu6 bu6Var2 = bu6Var;
                                            hm.c3(new xi0(ieVarArr2, (byte) 1));
                                            dj0Var3.b.remove(purchase2.b());
                                            if (!(tLObject instanceof TLRPC.Updates)) {
                                                StringBuilder sb2 = new StringBuilder("BillingController.onPurchasesUpdatedInternal: ");
                                                sb2.append(purchase2.a());
                                                sb2.append(" purchase is purchased and failed to assign: ");
                                                mk9.s(tL_error == null ? null : tL_error.text, sb2);
                                                Runnable runnable2 = dj0Var3.h;
                                                if (runnable2 != null) {
                                                    runnable2.run();
                                                    dj0Var3.h = null;
                                                }
                                                if (tL_error != null) {
                                                    op7.e().m(op7.n5, tL_payments_assignPlayMarketTransaction2, tL_error);
                                                }
                                                hm.c3(new bj0(atomicInteger3, atomicInteger4, bu6Var2, (byte) 2));
                                                return;
                                            }
                                            fd4.b("BillingController.onPurchasesUpdatedInternal: " + purchase2.a() + " purchase is purchased and now assigned");
                                            if (tL_payments_assignPlayMarketTransaction2.purpose instanceof TLRPC.TL_inputStorePaymentAuthCode) {
                                                ArrayList z0 = ye7.z0((TLRPC.Updates) tLObject, TL_update.TL_updateSentPhoneCode.class);
                                                int size = z0.size();
                                                int i7 = 0;
                                                while (i7 < size) {
                                                    Object obj3 = z0.get(i7);
                                                    i7++;
                                                    hm.c3(new bu6((Object) k5Var3, (Object) tL_payments_assignPlayMarketTransaction2, obj3, (byte) 18));
                                                }
                                            }
                                            ye7.t1(k5Var3.a).Z3((TLRPC.Updates) tLObject, false);
                                            ArrayList c2 = purchase2.c();
                                            int size2 = c2.size();
                                            int i8 = 0;
                                            while (i8 < size2) {
                                                Object obj4 = c2.get(i8);
                                                i8++;
                                                uu2 uu2Var = (uu2) dj0Var3.a.remove((String) obj4);
                                                if (uu2Var != null) {
                                                    uu2Var.accept(gj0Var3);
                                                }
                                            }
                                            dj0Var3.d(purchase2, tL_payments_assignPlayMarketTransaction2.purpose, new bj0(atomicInteger3, atomicInteger4, bu6Var2, (byte) 1));
                                            JSONObject jSONObject2 = purchase2.c;
                                            String optString3 = jSONObject2.optString("obfuscatedAccountId");
                                            String optString4 = jSONObject2.optString("obfuscatedProfileId");
                                            String str4 = ((optString3 == null && optString4 == null) ? null : new j5(optString3, optString4)).b;
                                            try {
                                                fd4.b("BillingUtilities.clearPurpose: got {" + str4 + "}");
                                                SerializedData serializedData = new SerializedData(Utilities.v(str4));
                                                hj0 a2 = hj0.a(serializedData.readInt32(true), serializedData);
                                                SerializedData serializedData2 = new SerializedData(8);
                                                serializedData2.writeInt64(a2.b);
                                                String f = Utilities.f(serializedData2.toByteArray());
                                                serializedData2.cleanup();
                                                fd4.b("BillingUtilities.clearPurpose: id_hex = ".concat(f));
                                                a.b.getSharedPreferences("purchases", 0).edit().remove(f).apply();
                                            } catch (Exception e3) {
                                                fd4.g(e3, true);
                                            }
                                        }
                                    };
                                    dj0Var = this;
                                    connectionsManager.sendRequest(tL_payments_assignPlayMarketTransaction, requestDelegate, i6);
                                    b = 0;
                                }
                                i = 1;
                            }
                        }
                        fd4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased, but failed to extract saved payload");
                        dj0Var2 = this;
                        b2 = (byte) 0;
                        i3 = 1;
                        gj0Var2 = gj0Var;
                    }
                }
                b08Var = null;
                if (b08Var != null) {
                }
                fd4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased, but failed to extract saved payload");
                dj0Var2 = this;
                b2 = (byte) 0;
                i3 = 1;
                gj0Var2 = gj0Var;
            } else {
                b = b2;
                dj0Var = dj0Var2;
                StringBuilder sb2 = new StringBuilder("BillingController.onPurchasesUpdatedInternal: ");
                sb2.append(purchase.a());
                sb2.append(" purchase is (state=");
                i = 1;
                sb2.append(jSONObject.optInt("purchaseState", 1) != 4 ? 1 : 2);
                sb2.append("), (isAcknowledged=");
                sb2.append(jSONObject.optBoolean("acknowledged", true));
                mk9.s(")", sb2);
            }
            dj0Var2 = dj0Var;
            i3 = i;
            b2 = b;
            gj0Var2 = gj0Var;
        }
        if (atomicInteger.get() != 0 || bu6Var == null) {
            return;
        }
        bu6Var.run();
    }

    public final void n(gj0 gj0Var, List list) {
        fd4.b("Billing: Query product details finished " + gj0Var + ", " + list);
        byte b = 0;
        if (gj0Var.a != 0) {
            r();
            int i = this.j - 1;
            this.j = i;
            if (i > 0) {
                hm.d3(new yi0(this, b), i == 2 ? 1000L : 10000L);
                return;
            }
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            kr8 kr8Var = (kr8) it.next();
            if (kr8Var.c.equals("telegram_premium")) {
                l = kr8Var;
            }
        }
        if (l == null) {
            r();
            return;
        }
        boolean z = n;
        int i2 = op7.m5;
        if (z) {
            n = false;
            op7.e().m(i2, new Object[0]);
        }
        op7.e().m(i2, new Object[0]);
    }

    public final void o(List list, cj0 cj0Var) {
        if (!j()) {
            okb.g("Billing: Controller should be ready for this call!");
            return;
        }
        a54 a54Var = new a54((byte) 28, false);
        if (list == null || list.isEmpty()) {
            no5.i("Product list cannot be empty.");
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a39 a39Var = (a39) it.next();
            if (!"play_pass_subs".equals(a39Var.b)) {
                hashSet.add(a39Var.b);
            }
        }
        if (hashSet.size() > 1) {
            no5.i("All products should be of the same product type.");
            return;
        }
        end p = end.p(list);
        a54Var.b = p;
        if (p == null) {
            no5.i("Product list must be set to a non empty list.");
            return;
        }
        this.d.c(new e29(a54Var), new zg0(cj0Var, (byte) 3));
    }

    public final void p(String str, v09 v09Var) {
        vi0 vi0Var = this.d;
        vi0Var.getClass();
        if (vi0.f(new qcd(vi0Var, v09Var, str), 30000L, new zt4((Object) vi0Var, (Object) v09Var, (byte) 18), vi0Var.r(), vi0Var.e()) == null) {
            gj0 u = vi0Var.u();
            vi0Var.x(25, 9, u);
            smd smdVar = end.b;
            v09Var.a(u, npd.e);
        }
    }

    public final void q() {
        if (j()) {
            return;
        }
        try {
            ij0.a(this.c);
            if (f21.b()) {
                return;
            }
            this.d.d(this);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
