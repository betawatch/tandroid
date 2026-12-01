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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ni0 implements gi0 {
    public static final d59 k;
    public static pt8 l;
    public static ni0 m;
    public static boolean n;
    public static NumberFormat o;
    public final fi0 d;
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

    public ni0(Context context) {
        fi0 wsdVar;
        sj sjVar = new sj(context);
        sjVar.a = new nge();
        sjVar.c = this;
        if (context == null) {
            te6.i("Please provide a valid Context.");
            throw null;
        }
        if (((ni0) sjVar.c) == null) {
            te6.i("Please provide a valid listener for purchases updates.");
            throw null;
        }
        if (((nge) sjVar.a) == null) {
            te6.i("Pending purchases for one-time products must be supported.");
            throw null;
        }
        ((nge) sjVar.a).getClass();
        ni0 ni0Var = (ni0) sjVar.c;
        nge ngeVar = (nge) sjVar.a;
        if (ni0Var != null) {
            ni0 ni0Var2 = (ni0) sjVar.c;
            wsdVar = sjVar.a() ? new wsd(ngeVar, context, ni0Var2, sjVar) : new fi0(ngeVar, context, ni0Var2, sjVar);
        } else {
            wsdVar = sjVar.a() ? new wsd(ngeVar, context, sjVar) : new fi0(ngeVar, context, sjVar);
        }
        this.d = wsdVar;
    }

    public static String f(String str, int i, long j, boolean z) {
        if (str == null || str.isEmpty()) {
            return String.valueOf(j);
        }
        if ("TON".equalsIgnoreCase(str)) {
            return "TON " + (j / 1.0E9d);
        }
        if ("XTR".equalsIgnoreCase(str)) {
            return "XTR ".concat(ue6.E(j, ','));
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

    public static ni0 h() {
        ni0 ni0Var = m;
        if (ni0Var != null) {
            return ni0Var;
        }
        ni0 ni0Var2 = new ni0(a.b);
        m = ni0Var2;
        return ni0Var2;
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
        or7.e().m(or7.m5, new Object[0]);
    }

    @Override // gi0
    public final void a(ri0 ri0Var) {
        zd4.b("Billing: Setup finished with result " + ri0Var);
        if (ri0Var.a != 0) {
            if (this.g) {
                return;
            }
            r();
            return;
        }
        this.g = false;
        this.j = 3;
        try {
            o(Collections.singletonList(k), new ji0(this, (byte) 1));
        } catch (Exception e) {
            zd4.g(e, true);
        }
        byte b = 2;
        p("inapp", new ji0(this, b));
        p("subs", new ji0(this, b));
        ArrayList arrayList = this.i;
        if (arrayList.isEmpty()) {
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            gl.d3((Runnable) arrayList.get(i));
        }
        arrayList.clear();
    }

    @Override // gi0
    public final void b() {
        zd4.b("Billing: Service disconnected");
        int i = this.g ? 15000 : 5000;
        this.g = true;
        gl.e3(new ii0(this, (byte) 1), i);
    }

    public final void c(String str, su2 su2Var) {
        this.a.put(str, su2Var);
    }

    public final void d(Purchase purchase, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, Runnable runnable) {
        if ((inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiftCode) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiveaway) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentAuthCode)) {
            zd4.b("BillingController consumeGiftPurchase " + inputStorePaymentPurpose + " " + purchase.a() + " " + purchase.b());
            String b = purchase.b();
            if (b == null) {
                te6.i("Purchase token must be set");
                return;
            }
            pu2 pu2Var = new pu2();
            pu2Var.a = b;
            this.d.a(pu2Var, new he((Object) inputStorePaymentPurpose, (Object) purchase, (Object) runnable, (byte) 4));
        }
    }

    public final String e(long j, String str) {
        return f(str, g(str), j, false);
    }

    public final int g(String str) {
        HashMap hashMap = this.c;
        ti0.a(hashMap);
        return ((Integer) Map.-EL.getOrDefault(hashMap, str, 0)).intValue();
    }

    public final boolean j() {
        fi0 fi0Var = this.d;
        fi0Var.getClass();
        return fi0Var.o();
    }

    public final void k(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list) {
        l(activity, k5Var, inputStorePaymentPurpose, list, null, false);
    }

    public final void l(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, pi0 pi0Var, boolean z) {
        if (!j() || activity == null) {
            return;
        }
        if (((inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift)) && !z) {
            zd4.b("BillingController.launchBillingFlow, checking consumables");
            p("inapp", new jh(this, activity, k5Var, inputStorePaymentPurpose, list, pi0Var));
            return;
        }
        if (z) {
            zd4.b("BillingController.launchBillingFlow, consumables checked, launching flow...");
        }
        boolean o2 = dgc.h(k5Var.a).o();
        int i = k5Var.a;
        boolean z2 = false;
        String encodeToString = o2 ? Base64.encodeToString(String.valueOf(dgc.h(i).e()).getBytes(zk1.a), 0) : Base64.encodeToString(nm9.j(i, "account-").getBytes(zk1.a), 0);
        long nextLong = Utilities.b.nextLong();
        zd4.b("BillingUtilities.savePurpose id=" + nextLong + " paymentPurpose=" + inputStorePaymentPurpose);
        SerializedData serializedData = new SerializedData(8);
        serializedData.writeInt64(nextLong);
        String f = Utilities.f(serializedData.toByteArray());
        serializedData.cleanup();
        zd4.b("BillingUtilities.savePurpose id_hex=" + f + " paymentPurpose=" + inputStorePaymentPurpose);
        si0 si0Var = new si0();
        si0Var.b = nextLong;
        si0Var.a = 1;
        si0Var.c = inputStorePaymentPurpose;
        SerializedData serializedData2 = new SerializedData(si0Var.getObjectSize());
        si0Var.serializeToStream(serializedData2);
        String f2 = Utilities.f(serializedData2.toByteArray());
        serializedData2.cleanup();
        pi0 pi0Var2 = null;
        if (si0Var.getObjectSize() > 28) {
            zd4.b("BillingUtilities.savePurpose: sending short version, original size is " + si0Var.getObjectSize() + " bytes");
            si0Var.a = 0;
            si0Var.c = null;
        }
        SerializedData serializedData3 = new SerializedData(si0Var.getObjectSize());
        si0Var.serializeToStream(serializedData3);
        String f3 = Utilities.f(serializedData3.toByteArray());
        serializedData3.cleanup();
        a.b.getSharedPreferences("purchases", 0).edit().putString(f, f2).apply();
        zd4.b("BillingUtilities.savePurpose: saved {" + f2 + "} under " + f);
        StringBuilder sb = new StringBuilder("BillingUtilities.savePurpose: but sending {");
        sb.append(f3);
        sb.append("}");
        zd4.b(sb.toString());
        oc3 oc3Var = new oc3();
        oc3Var.b = (byte) 0;
        oc3Var.a = true;
        ArrayList arrayList = new ArrayList(list);
        if (pi0Var != null) {
            oc3Var = new oc3();
            oc3Var.c = (String) pi0Var.b;
            oc3Var.b = pi0Var.a;
        }
        fi0 fi0Var = this.d;
        boolean isEmpty = arrayList.isEmpty();
        if (isEmpty) {
            te6.i("Details of the products must be provided.");
            return;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((oi0) obj) == null) {
                te6.i("ProductDetailsParams cannot be null.");
                return;
            }
        }
        qi0 qi0Var = new qi0();
        if (!isEmpty && !((oi0) arrayList.get(0)).a.b.optString("packageName").isEmpty()) {
            z2 = true;
        }
        qi0Var.b = z2;
        qi0Var.a = encodeToString;
        qi0Var.c = f3;
        boolean isEmpty2 = TextUtils.isEmpty((String) oc3Var.c);
        if (oc3Var.a || !isEmpty2) {
            pi0Var2 = new pi0();
            pi0Var2.b = (String) oc3Var.c;
            pi0Var2.a = oc3Var.b;
        } else {
            te6.i("Old SKU purchase information(token/id) or original external transaction id must be provided.");
        }
        qi0Var.d = pi0Var2;
        qi0Var.f = new ArrayList();
        qi0Var.e = ppd.p(arrayList);
        int i3 = fi0Var.b(activity, qi0Var).a;
        if (i3 != 0) {
            StringBuilder sb2 = new StringBuilder("Billing: Launch Error: ");
            sb2.append(i3);
            sb2.append(", ");
            sb2.append(encodeToString);
            sb2.append(", ");
            nm9.r(f3, sb2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x017f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(ri0 ri0Var, List list, final gv6 gv6Var) {
        byte b;
        int i;
        ni0 ni0Var;
        TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose;
        k5 a;
        b28 b28Var;
        k5 k5Var;
        ni0 ni0Var2 = this;
        final ri0 ri0Var2 = ri0Var;
        zd4.b("Billing: Purchases updated: " + ri0Var2 + ", " + list);
        int i2 = ri0Var2.a;
        byte b2 = 0;
        int i3 = 1;
        if (i2 != 0) {
            if (i2 == 1) {
                TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
                TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
                tL_inputAppEvent.time = ConnectionsManager.getInstance(dgc.t0).getCurrentTime();
                tL_inputAppEvent.type = "premium.promo_screen_fail";
                tL_inputAppEvent.data = new TLRPC.TL_jsonNull();
                tL_help_saveAppLog.events.add(tL_inputAppEvent);
                ConnectionsManager.getInstance(dgc.t0).sendRequest(tL_help_saveAppLog, new ag2(b2));
            }
            Runnable runnable = ni0Var2.h;
            if (runnable != null) {
                runnable.run();
                ni0Var2.h = null;
            }
            if (gv6Var != null) {
                gv6Var.run();
                return;
            }
            return;
        }
        if (list == null || list.isEmpty()) {
            if (gv6Var != null) {
                gv6Var.run();
                return;
            }
            return;
        }
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        final AtomicInteger atomicInteger2 = new AtomicInteger(0);
        ni0Var2.e = null;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final Purchase purchase = (Purchase) it.next();
            ArrayList c = purchase.c();
            JSONObject jSONObject = purchase.c;
            if (c.contains("telegram_premium")) {
                ni0Var2.e = purchase.a();
                ni0Var2.f = purchase.b();
            }
            String b3 = purchase.b();
            Set set = ni0Var2.b;
            if (set.contains(b3)) {
                b = b2;
                i = i3;
                ni0Var = ni0Var2;
                zd4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is already requesting...");
            } else if (jSONObject.optInt("purchaseState", i3) != 4) {
                String optString = jSONObject.optString("obfuscatedAccountId");
                String optString2 = jSONObject.optString("obfuscatedProfileId");
                j5 j5Var = (optString == null && optString2 == null) ? null : new j5(optString, optString2);
                if (j5Var == null) {
                    zd4.b("Billing: Extract payload. No AccountIdentifiers");
                } else {
                    String str = j5Var.a;
                    String str2 = j5Var.b;
                    if (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) {
                        zd4.b("Billing: Extract payload. Empty AccountIdentifiers");
                    } else {
                        try {
                            inputStorePaymentPurpose = ti0.b(str2);
                        } catch (Exception e) {
                            zd4.e("Billing: Extract payload, failed to get purpose", e);
                            inputStorePaymentPurpose = null;
                        }
                        String str3 = new String(Base64.decode(str, b2), zk1.a);
                        zd4.b("Billing: Extract payload. obfuscatedAccountIdString=".concat(str3));
                        if (str3.startsWith("account-")) {
                            try {
                                a = k5.a(Integer.parseInt(str3.substring(8)));
                            } catch (Exception e2) {
                                zd4.e("Billing: Extract Payload", e2);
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
                                if (dgc.h(k5Var.a).e() == parseLong) {
                                    break;
                                } else {
                                    i4++;
                                }
                            }
                            if (k5Var == null) {
                                zd4.b("Billing: Extract payload. AccountInstance not found, accountId=" + parseLong);
                            } else {
                                a = k5Var;
                            }
                        }
                        b28Var = new b28(a, inputStorePaymentPurpose);
                        if (b28Var != null) {
                            Object obj = b28Var.a;
                            Object obj2 = b28Var.b;
                            if (obj != null && obj2 != null) {
                                if (jSONObject.optBoolean("acknowledged", true)) {
                                    ni0Var = this;
                                    zd4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased and acknowledged: consuming");
                                    atomicInteger.incrementAndGet();
                                    b = 0;
                                    ni0Var.d(purchase, (TLRPC.InputStorePaymentPurpose) obj2, new li0(atomicInteger2, atomicInteger, gv6Var, b));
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
                                    zd4.b(sb.toString());
                                    set.add(purchase.b());
                                    final TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = new TLRPC.TL_payments_assignPlayMarketTransaction();
                                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                    tL_payments_assignPlayMarketTransaction.receipt = tL_dataJSON;
                                    tL_dataJSON.data = purchase.a;
                                    tL_payments_assignPlayMarketTransaction.purpose = (TLRPC.InputStorePaymentPurpose) obj2;
                                    final hd[] hdVarArr = new hd[1];
                                    gl.d3(new hi0(hdVarArr, (byte) 0));
                                    atomicInteger.incrementAndGet();
                                    int i6 = tL_payments_assignPlayMarketTransaction.purpose instanceof TLRPC.TL_inputStorePaymentAuthCode ? 65608 : 65600;
                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                                    RequestDelegate requestDelegate = new RequestDelegate() { // from class: ki0
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            ni0 ni0Var3 = ni0.this;
                                            hd[] hdVarArr2 = hdVarArr;
                                            Purchase purchase2 = purchase;
                                            TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction2 = tL_payments_assignPlayMarketTransaction;
                                            k5 k5Var3 = k5Var2;
                                            ri0 ri0Var3 = ri0Var2;
                                            AtomicInteger atomicInteger3 = atomicInteger2;
                                            AtomicInteger atomicInteger4 = atomicInteger;
                                            gv6 gv6Var2 = gv6Var;
                                            gl.d3(new hi0(hdVarArr2, (byte) 1));
                                            ni0Var3.b.remove(purchase2.b());
                                            if (!(tLObject instanceof TLRPC.Updates)) {
                                                StringBuilder sb2 = new StringBuilder("BillingController.onPurchasesUpdatedInternal: ");
                                                sb2.append(purchase2.a());
                                                sb2.append(" purchase is purchased and failed to assign: ");
                                                nm9.r(tL_error == null ? null : tL_error.text, sb2);
                                                Runnable runnable2 = ni0Var3.h;
                                                if (runnable2 != null) {
                                                    runnable2.run();
                                                    ni0Var3.h = null;
                                                }
                                                if (tL_error != null) {
                                                    or7.e().m(or7.n5, tL_payments_assignPlayMarketTransaction2, tL_error);
                                                }
                                                gl.d3(new li0(atomicInteger3, atomicInteger4, gv6Var2, (byte) 2));
                                                return;
                                            }
                                            zd4.b("BillingController.onPurchasesUpdatedInternal: " + purchase2.a() + " purchase is purchased and now assigned");
                                            if (tL_payments_assignPlayMarketTransaction2.purpose instanceof TLRPC.TL_inputStorePaymentAuthCode) {
                                                ArrayList z0 = fg7.z0((TLRPC.Updates) tLObject, TL_update.TL_updateSentPhoneCode.class);
                                                int size = z0.size();
                                                int i7 = 0;
                                                while (i7 < size) {
                                                    Object obj3 = z0.get(i7);
                                                    i7++;
                                                    gl.d3(new gv6(k5Var3, tL_payments_assignPlayMarketTransaction2, (TL_update.TL_updateSentPhoneCode) obj3, (byte) 18));
                                                }
                                            }
                                            fg7.s1(k5Var3.a).Y3((TLRPC.Updates) tLObject, false);
                                            ArrayList c2 = purchase2.c();
                                            int size2 = c2.size();
                                            int i8 = 0;
                                            while (i8 < size2) {
                                                Object obj4 = c2.get(i8);
                                                i8++;
                                                su2 su2Var = (su2) ni0Var3.a.remove((String) obj4);
                                                if (su2Var != null) {
                                                    su2Var.accept(ri0Var3);
                                                }
                                            }
                                            ni0Var3.d(purchase2, tL_payments_assignPlayMarketTransaction2.purpose, new li0(atomicInteger3, atomicInteger4, gv6Var2, (byte) 1));
                                            JSONObject jSONObject2 = purchase2.c;
                                            String optString3 = jSONObject2.optString("obfuscatedAccountId");
                                            String optString4 = jSONObject2.optString("obfuscatedProfileId");
                                            String str4 = ((optString3 == null && optString4 == null) ? null : new j5(optString3, optString4)).b;
                                            try {
                                                zd4.b("BillingUtilities.clearPurpose: got {" + str4 + "}");
                                                SerializedData serializedData = new SerializedData(Utilities.v(str4));
                                                si0 a2 = si0.a(serializedData.readInt32(true), serializedData);
                                                SerializedData serializedData2 = new SerializedData(8);
                                                serializedData2.writeInt64(a2.b);
                                                String f = Utilities.f(serializedData2.toByteArray());
                                                serializedData2.cleanup();
                                                zd4.b("BillingUtilities.clearPurpose: id_hex = ".concat(f));
                                                a.b.getSharedPreferences("purchases", 0).edit().remove(f).apply();
                                            } catch (Exception e3) {
                                                zd4.g(e3, true);
                                            }
                                        }
                                    };
                                    ni0Var = this;
                                    connectionsManager.sendRequest(tL_payments_assignPlayMarketTransaction, requestDelegate, i6);
                                    b = 0;
                                }
                                i = 1;
                            }
                        }
                        zd4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased, but failed to extract saved payload");
                        ni0Var2 = this;
                        b2 = (byte) 0;
                        i3 = 1;
                        ri0Var2 = ri0Var;
                    }
                }
                b28Var = null;
                if (b28Var != null) {
                }
                zd4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased, but failed to extract saved payload");
                ni0Var2 = this;
                b2 = (byte) 0;
                i3 = 1;
                ri0Var2 = ri0Var;
            } else {
                b = b2;
                ni0Var = ni0Var2;
                StringBuilder sb2 = new StringBuilder("BillingController.onPurchasesUpdatedInternal: ");
                sb2.append(purchase.a());
                sb2.append(" purchase is (state=");
                i = 1;
                sb2.append(jSONObject.optInt("purchaseState", 1) != 4 ? 1 : 2);
                sb2.append("), (isAcknowledged=");
                sb2.append(jSONObject.optBoolean("acknowledged", true));
                nm9.r(")", sb2);
            }
            ni0Var2 = ni0Var;
            i3 = i;
            b2 = b;
            ri0Var2 = ri0Var;
        }
        if (atomicInteger.get() != 0 || gv6Var == null) {
            return;
        }
        gv6Var.run();
    }

    public final void n(ri0 ri0Var, List list) {
        zd4.b("Billing: Query product details finished " + ri0Var + ", " + list);
        byte b = 0;
        if (ri0Var.a != 0) {
            r();
            int i = this.j - 1;
            this.j = i;
            if (i > 0) {
                gl.e3(new ii0(this, b), i == 2 ? 1000L : 10000L);
                return;
            }
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            pt8 pt8Var = (pt8) it.next();
            if (pt8Var.c.equals("telegram_premium")) {
                l = pt8Var;
            }
        }
        if (l == null) {
            r();
            return;
        }
        boolean z = n;
        int i2 = or7.m5;
        if (z) {
            n = false;
            or7.e().m(i2, new Object[0]);
        }
        or7.e().m(i2, new Object[0]);
    }

    public final void o(List list, mi0 mi0Var) {
        if (!j()) {
            rmb.g("Billing: Controller should be ready for this call!");
            return;
        }
        eo3 eo3Var = new eo3((byte) 29, false);
        if (list == null || list.isEmpty()) {
            te6.i("Product list cannot be empty.");
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            d59 d59Var = (d59) it.next();
            if (!"play_pass_subs".equals(d59Var.b)) {
                hashSet.add(d59Var.b);
            }
        }
        if (hashSet.size() > 1) {
            te6.i("All products should be of the same product type.");
            return;
        }
        ppd p = ppd.p(list);
        eo3Var.b = p;
        if (p == null) {
            te6.i("Product list must be set to a non empty list.");
            return;
        }
        this.d.c(new ru8(eo3Var), new ng0(mi0Var, (byte) 2));
    }

    public final void p(String str, a39 a39Var) {
        fi0 fi0Var = this.d;
        fi0Var.getClass();
        if (fi0.f(new afd(fi0Var, a39Var, str), 30000L, new vu4((Object) fi0Var, (Object) a39Var, (byte) 18), fi0Var.r(), fi0Var.e()) == null) {
            ri0 u = fi0Var.u();
            fi0Var.y(25, 9, u);
            dpd dpdVar = ppd.b;
            a39Var.a(u, xrd.e);
        }
    }

    public final void q() {
        if (j()) {
            return;
        }
        try {
            ti0.a(this.c);
            if (r11.b()) {
                return;
            }
            this.d.d(this);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
