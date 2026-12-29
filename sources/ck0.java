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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ck0 implements vj0 {
    public static final ta9 k;
    public static zy8 l;
    public static ck0 m;
    public static boolean n;
    public static NumberFormat o;
    public final uj0 d;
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
        r75 r75Var = new r75();
        r75Var.b = "subs";
        r75Var.a = "telegram_premium";
        k = r75Var.a();
    }

    public ck0(Context context) {
        uj0 logVar;
        zk zkVar = new zk(context);
        zkVar.a = new d8i((byte) 24);
        zkVar.c = this;
        if (context == null) {
            ej6.j("Please provide a valid Context.");
            throw null;
        }
        if (((ck0) zkVar.c) == null) {
            ej6.j("Please provide a valid listener for purchases updates.");
            throw null;
        }
        if (((d8i) zkVar.a) == null) {
            ej6.j("Pending purchases for one-time products must be supported.");
            throw null;
        }
        ((d8i) zkVar.a).getClass();
        ck0 ck0Var = (ck0) zkVar.c;
        d8i d8iVar = (d8i) zkVar.a;
        if (ck0Var != null) {
            ck0 ck0Var2 = (ck0) zkVar.c;
            logVar = zkVar.a() ? new log(d8iVar, context, ck0Var2, zkVar) : new uj0(d8iVar, context, ck0Var2, zkVar);
        } else {
            logVar = zkVar.a() ? new log(d8iVar, context, zkVar) : new uj0(d8iVar, context, zkVar);
        }
        this.d = logVar;
    }

    public static String f(String str, int i, long j, boolean z) {
        if (str == null || str.isEmpty()) {
            return String.valueOf(j);
        }
        if ("TON".equalsIgnoreCase(str)) {
            return "TON " + (j / 1.0E9d);
        }
        if ("XTR".equalsIgnoreCase(str)) {
            return "XTR ".concat(fj6.E(j, ','));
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

    public static ck0 h() {
        ck0 ck0Var = m;
        if (ck0Var != null) {
            return ck0Var;
        }
        ck0 ck0Var2 = new ck0(a.b);
        m = ck0Var2;
        return ck0Var2;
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
        ex7.e().m(ex7.s5, new Object[0]);
    }

    @Override // vj0
    public final void a(fk0 fk0Var) {
        ug4.b("Billing: Setup finished with result " + fk0Var);
        if (fk0Var.a != 0) {
            if (this.g) {
                return;
            }
            r();
            return;
        }
        this.g = false;
        this.j = 3;
        try {
            o(Collections.singletonList(k), new yj0(this, (byte) 1));
        } catch (Exception e) {
            ug4.g(e, true);
        }
        byte b = 2;
        p("inapp", new yj0(this, b));
        p("subs", new yj0(this, b));
        ArrayList arrayList = this.i;
        if (arrayList.isEmpty()) {
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            nm.h3((Runnable) arrayList.get(i));
        }
        arrayList.clear();
    }

    @Override // vj0
    public final void b() {
        ug4.b("Billing: Service disconnected");
        int i = this.g ? 15000 : 5000;
        this.g = true;
        nm.i3(new xj0(this, (byte) 1), i);
    }

    public final void c(String str, pv2 pv2Var) {
        this.a.put(str, pv2Var);
    }

    public final void d(Purchase purchase, dbc dbcVar, Runnable runnable) {
        if ((dbcVar instanceof fbc) || (dbcVar instanceof gbc) || (dbcVar instanceof lbc) || (dbcVar instanceof jbc) || (dbcVar instanceof hbc) || (dbcVar instanceof kbc) || (dbcVar instanceof ebc)) {
            ug4.b("BillingController consumeGiftPurchase " + dbcVar + " " + purchase.a() + " " + purchase.b());
            String b = purchase.b();
            if (b == null) {
                ej6.j("Purchase token must be set");
                return;
            }
            mv2 mv2Var = new mv2();
            mv2Var.b = b;
            this.d.a(mv2Var, new ag((Object) dbcVar, (Object) purchase, (Object) runnable, (byte) 4));
        }
    }

    public final String e(long j, String str) {
        return f(str, g(str), j, false);
    }

    public final int g(String str) {
        HashMap hashMap = this.c;
        gvg.a(hashMap);
        return ((Integer) Map.-EL.getOrDefault(hashMap, str, 0)).intValue();
    }

    public final boolean j() {
        uj0 uj0Var = this.d;
        uj0Var.getClass();
        return uj0Var.o();
    }

    public final void k(Activity activity, j5 j5Var, dbc dbcVar, List list) {
        l(activity, j5Var, dbcVar, list, null, false);
    }

    public final void l(Activity activity, j5 j5Var, dbc dbcVar, List list, nlg nlgVar, boolean z) {
        if (!j() || activity == null) {
            return;
        }
        if (((dbcVar instanceof fbc) || (dbcVar instanceof lbc) || (dbcVar instanceof jbc)) && !z) {
            ug4.b("BillingController.launchBillingFlow, checking consumables");
            p("inapp", new ui(this, activity, j5Var, dbcVar, list, nlgVar));
            return;
        }
        if (z) {
            ug4.b("BillingController.launchBillingFlow, consumables checked, launching flow...");
        }
        boolean o2 = t9f.h(j5Var.a).o();
        int i = j5Var.a;
        boolean z2 = false;
        String encodeToString = o2 ? Base64.encodeToString(String.valueOf(t9f.h(i).e()).getBytes(bm1.a), 0) : Base64.encodeToString(mob.j(i, "account-").getBytes(bm1.a), 0);
        long nextLong = Utilities.b.nextLong();
        ug4.b("BillingUtilities.savePurpose id=" + nextLong + " paymentPurpose=" + dbcVar);
        SerializedData serializedData = new SerializedData(8);
        serializedData.writeInt64(nextLong);
        String f = Utilities.f(serializedData.toByteArray());
        serializedData.cleanup();
        ug4.b("BillingUtilities.savePurpose id_hex=" + f + " paymentPurpose=" + dbcVar);
        gk0 gk0Var = new gk0();
        gk0Var.b = nextLong;
        gk0Var.a = 1;
        gk0Var.c = dbcVar;
        SerializedData serializedData2 = new SerializedData(gk0Var.getObjectSize());
        gk0Var.serializeToStream(serializedData2);
        String f2 = Utilities.f(serializedData2.toByteArray());
        serializedData2.cleanup();
        nlg nlgVar2 = null;
        if (gk0Var.getObjectSize() > 28) {
            ug4.b("BillingUtilities.savePurpose: sending short version, original size is " + gk0Var.getObjectSize() + " bytes");
            gk0Var.a = 0;
            gk0Var.c = null;
        }
        SerializedData serializedData3 = new SerializedData(gk0Var.getObjectSize());
        gk0Var.serializeToStream(serializedData3);
        String f3 = Utilities.f(serializedData3.toByteArray());
        serializedData3.cleanup();
        a.b.getSharedPreferences("purchases", 0).edit().putString(f, f2).apply();
        ug4.b("BillingUtilities.savePurpose: saved {" + f2 + "} under " + f);
        StringBuilder sb = new StringBuilder("BillingUtilities.savePurpose: but sending {");
        sb.append(f3);
        sb.append("}");
        ug4.b(sb.toString());
        ae3 ae3Var = new ae3();
        ae3Var.b = (byte) 0;
        ae3Var.a = true;
        ArrayList arrayList = new ArrayList(list);
        if (nlgVar != null) {
            ae3Var = new ae3();
            ae3Var.c = (String) nlgVar.b;
            ae3Var.b = nlgVar.a;
        }
        uj0 uj0Var = this.d;
        boolean isEmpty = arrayList.isEmpty();
        if (isEmpty) {
            ej6.j("Details of the products must be provided.");
            return;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((dk0) obj) == null) {
                ej6.j("ProductDetailsParams cannot be null.");
                return;
            }
        }
        ek0 ek0Var = new ek0();
        if (!isEmpty && !((dk0) arrayList.get(0)).a.b.optString("packageName").isEmpty()) {
            z2 = true;
        }
        ek0Var.b = z2;
        ek0Var.a = encodeToString;
        ek0Var.c = f3;
        boolean isEmpty2 = TextUtils.isEmpty((String) ae3Var.c);
        if (ae3Var.a || !isEmpty2) {
            nlgVar2 = new nlg();
            nlgVar2.b = (String) ae3Var.c;
            nlgVar2.a = ae3Var.b;
        } else {
            ej6.j("Old SKU purchase information(token/id) or original external transaction id must be provided.");
        }
        ek0Var.d = nlgVar2;
        ek0Var.f = new ArrayList();
        ek0Var.e = elg.p(arrayList);
        int i3 = uj0Var.b(activity, ek0Var).a;
        if (i3 != 0) {
            StringBuilder sb2 = new StringBuilder("Billing: Launch Error: ");
            sb2.append(i3);
            sb2.append(", ");
            sb2.append(encodeToString);
            sb2.append(", ");
            y69.r(f3, sb2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0180  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(fk0 fk0Var, List list, final qz6 qz6Var) {
        int i;
        byte b;
        ck0 ck0Var;
        dbc dbcVar;
        j5 a;
        f88 f88Var;
        j5 j5Var;
        ck0 ck0Var2 = this;
        final fk0 fk0Var2 = fk0Var;
        ug4.b("Billing: Purchases updated: " + fk0Var2 + ", " + list);
        int i2 = fk0Var2.a;
        byte b2 = 2;
        int i3 = 1;
        if (i2 != 0) {
            if (i2 == 1) {
                ayd aydVar = new ayd();
                n4c n4cVar = new n4c();
                n4cVar.time = ConnectionsManager.getInstance(t9f.w0).getCurrentTime();
                n4cVar.type = "premium.promo_screen_fail";
                n4cVar.data = new scc();
                aydVar.events.add(n4cVar);
                ConnectionsManager.getInstance(t9f.w0).sendRequest(aydVar, new bg1(b2));
            }
            Runnable runnable = ck0Var2.h;
            if (runnable != null) {
                runnable.run();
                ck0Var2.h = null;
            }
            if (qz6Var != null) {
                qz6Var.run();
                return;
            }
            return;
        }
        if (list == null || list.isEmpty()) {
            if (qz6Var != null) {
                qz6Var.run();
                return;
            }
            return;
        }
        byte b3 = 0;
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        final AtomicInteger atomicInteger2 = new AtomicInteger(0);
        ck0Var2.e = null;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final Purchase purchase = (Purchase) it.next();
            ArrayList c = purchase.c();
            JSONObject jSONObject = purchase.c;
            if (c.contains("telegram_premium")) {
                ck0Var2.e = purchase.a();
                ck0Var2.f = purchase.b();
            }
            String b4 = purchase.b();
            Set set = ck0Var2.b;
            if (set.contains(b4)) {
                i = i3;
                b = b3;
                ck0Var = ck0Var2;
                ug4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is already requesting...");
            } else if (jSONObject.optInt("purchaseState", i3) != 4) {
                String optString = jSONObject.optString("obfuscatedAccountId");
                String optString2 = jSONObject.optString("obfuscatedProfileId");
                i5 i5Var = (optString == null && optString2 == null) ? null : new i5(optString, optString2, b3);
                if (i5Var == null) {
                    ug4.b("Billing: Extract payload. No AccountIdentifiers");
                } else {
                    String str = i5Var.b;
                    String str2 = i5Var.c;
                    if (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) {
                        ug4.b("Billing: Extract payload. Empty AccountIdentifiers");
                    } else {
                        try {
                            dbcVar = gvg.b(str2);
                        } catch (Exception e) {
                            ug4.e("Billing: Extract payload, failed to get purpose", e);
                            dbcVar = null;
                        }
                        String str3 = new String(Base64.decode(str, b3), bm1.a);
                        ug4.b("Billing: Extract payload. obfuscatedAccountIdString=".concat(str3));
                        if (str3.startsWith("account-")) {
                            try {
                                a = j5.a(Integer.parseInt(str3.substring(8)));
                            } catch (Exception e2) {
                                ug4.e("Billing: Extract Payload", e2);
                            }
                        } else {
                            long parseLong = Long.parseLong(str3);
                            int i4 = 0;
                            while (true) {
                                if (i4 >= 4) {
                                    j5Var = null;
                                    break;
                                }
                                j5Var = j5.a(i4);
                                if (t9f.h(j5Var.a).e() == parseLong) {
                                    break;
                                } else {
                                    i4++;
                                }
                            }
                            if (j5Var == null) {
                                ug4.b("Billing: Extract payload. AccountInstance not found, accountId=" + parseLong);
                            } else {
                                a = j5Var;
                            }
                        }
                        f88Var = new f88(a, dbcVar);
                        if (f88Var != null) {
                            Object obj = f88Var.a;
                            Object obj2 = f88Var.b;
                            if (obj != null && obj2 != null) {
                                if (jSONObject.optBoolean("acknowledged", true)) {
                                    ck0Var = this;
                                    ug4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased and acknowledged: consuming");
                                    atomicInteger.incrementAndGet();
                                    b = 0;
                                    ck0Var.d(purchase, (dbc) obj2, new ak0(atomicInteger2, atomicInteger, qz6Var, b));
                                } else {
                                    StringBuilder sb = new StringBuilder("BillingController.onPurchasesUpdatedInternal: ");
                                    sb.append(purchase.a());
                                    sb.append(" purchase is purchased and not acknowledged: assigning (accountId=");
                                    final j5 j5Var2 = (j5) obj;
                                    int i5 = j5Var2.a;
                                    sb.append(i5);
                                    sb.append(") (purpose=");
                                    sb.append(obj2);
                                    sb.append(")");
                                    ug4.b(sb.toString());
                                    set.add(purchase.b());
                                    final m7e m7eVar = new m7e();
                                    d0c d0cVar = new d0c();
                                    m7eVar.receipt = d0cVar;
                                    d0cVar.data = purchase.a;
                                    m7eVar.purpose = (dbc) obj2;
                                    final ze[] zeVarArr = new ze[1];
                                    nm.h3(new wj0(zeVarArr, (byte) 0));
                                    atomicInteger.incrementAndGet();
                                    int i6 = m7eVar.purpose instanceof ebc ? 65608 : 65600;
                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                                    RequestDelegate requestDelegate = new RequestDelegate() { // from class: zj0
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            ck0 ck0Var3 = ck0.this;
                                            ze[] zeVarArr2 = zeVarArr;
                                            Purchase purchase2 = purchase;
                                            m7e m7eVar2 = m7eVar;
                                            j5 j5Var3 = j5Var2;
                                            fk0 fk0Var3 = fk0Var2;
                                            AtomicInteger atomicInteger3 = atomicInteger2;
                                            AtomicInteger atomicInteger4 = atomicInteger;
                                            qz6 qz6Var2 = qz6Var;
                                            nm.h3(new wj0(zeVarArr2, (byte) 1));
                                            ck0Var3.b.remove(purchase2.b());
                                            if (!(tLObject instanceof y1d)) {
                                                StringBuilder sb2 = new StringBuilder("BillingController.onPurchasesUpdatedInternal: ");
                                                sb2.append(purchase2.a());
                                                sb2.append(" purchase is purchased and failed to assign: ");
                                                y69.r(tL_error == null ? null : tL_error.text, sb2);
                                                Runnable runnable2 = ck0Var3.h;
                                                if (runnable2 != null) {
                                                    runnable2.run();
                                                    ck0Var3.h = null;
                                                }
                                                byte b5 = 2;
                                                if (tL_error != null) {
                                                    ex7.e().m(ex7.t5, m7eVar2, tL_error);
                                                }
                                                nm.h3(new ak0(atomicInteger3, atomicInteger4, qz6Var2, b5));
                                                return;
                                            }
                                            ug4.b("BillingController.onPurchasesUpdatedInternal: " + purchase2.a() + " purchase is purchased and now assigned");
                                            if (m7eVar2.purpose instanceof ebc) {
                                                ArrayList A0 = mk7.A0((y1d) tLObject, r0d.class);
                                                int size = A0.size();
                                                int i7 = 0;
                                                while (i7 < size) {
                                                    Object obj3 = A0.get(i7);
                                                    i7++;
                                                    nm.h3(new qz6((Object) j5Var3, (Object) m7eVar2, obj3, (byte) 18));
                                                }
                                            }
                                            mk7.w1(j5Var3.a).d4((y1d) tLObject, false);
                                            ArrayList c2 = purchase2.c();
                                            int size2 = c2.size();
                                            int i8 = 0;
                                            while (i8 < size2) {
                                                Object obj4 = c2.get(i8);
                                                i8++;
                                                pv2 pv2Var = (pv2) ck0Var3.a.remove((String) obj4);
                                                if (pv2Var != null) {
                                                    pv2Var.accept(fk0Var3);
                                                }
                                            }
                                            ck0Var3.d(purchase2, m7eVar2.purpose, new ak0(atomicInteger3, atomicInteger4, qz6Var2, (byte) 1));
                                            JSONObject jSONObject2 = purchase2.c;
                                            String optString3 = jSONObject2.optString("obfuscatedAccountId");
                                            String optString4 = jSONObject2.optString("obfuscatedProfileId");
                                            String str4 = ((optString3 == null && optString4 == null) ? null : new i5(optString3, optString4, (byte) 0)).c;
                                            try {
                                                ug4.b("BillingUtilities.clearPurpose: got {" + str4 + "}");
                                                SerializedData serializedData = new SerializedData(Utilities.w(str4));
                                                gk0 a2 = gk0.a(serializedData.readInt32(true), serializedData);
                                                SerializedData serializedData2 = new SerializedData(8);
                                                serializedData2.writeInt64(a2.b);
                                                String f = Utilities.f(serializedData2.toByteArray());
                                                serializedData2.cleanup();
                                                ug4.b("BillingUtilities.clearPurpose: id_hex = ".concat(f));
                                                a.b.getSharedPreferences("purchases", 0).edit().remove(f).apply();
                                            } catch (Exception e3) {
                                                ug4.g(e3, true);
                                            }
                                        }
                                    };
                                    ck0Var = this;
                                    connectionsManager.sendRequest(m7eVar, requestDelegate, i6);
                                    b = 0;
                                }
                                i = 1;
                            }
                        }
                        ug4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased, but failed to extract saved payload");
                        ck0Var2 = this;
                        b3 = (byte) 0;
                        i3 = 1;
                        fk0Var2 = fk0Var;
                    }
                }
                f88Var = null;
                if (f88Var != null) {
                }
                ug4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased, but failed to extract saved payload");
                ck0Var2 = this;
                b3 = (byte) 0;
                i3 = 1;
                fk0Var2 = fk0Var;
            } else {
                b = b3;
                ck0Var = ck0Var2;
                StringBuilder sb2 = new StringBuilder("BillingController.onPurchasesUpdatedInternal: ");
                sb2.append(purchase.a());
                sb2.append(" purchase is (state=");
                i = 1;
                sb2.append(jSONObject.optInt("purchaseState", 1) != 4 ? 1 : 2);
                sb2.append("), (isAcknowledged=");
                sb2.append(jSONObject.optBoolean("acknowledged", true));
                y69.r(")", sb2);
            }
            ck0Var2 = ck0Var;
            b3 = b;
            i3 = i;
            fk0Var2 = fk0Var;
        }
        if (atomicInteger.get() != 0 || qz6Var == null) {
            return;
        }
        qz6Var.run();
    }

    public final void n(fk0 fk0Var, List list) {
        ug4.b("Billing: Query product details finished " + fk0Var + ", " + list);
        byte b = 0;
        if (fk0Var.a != 0) {
            r();
            int i = this.j - 1;
            this.j = i;
            if (i > 0) {
                nm.i3(new xj0(this, b), i == 2 ? 1000L : 10000L);
                return;
            }
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zy8 zy8Var = (zy8) it.next();
            if (zy8Var.c.equals("telegram_premium")) {
                l = zy8Var;
            }
        }
        if (l == null) {
            r();
            return;
        }
        boolean z = n;
        int i2 = ex7.s5;
        if (z) {
            n = false;
            ex7.e().m(i2, new Object[0]);
        }
        ex7.e().m(i2, new Object[0]);
    }

    public final void o(List list, bk0 bk0Var) {
        if (!j()) {
            rfe.b("Billing: Controller should be ready for this call!");
            return;
        }
        xa8 xa8Var = new xa8((byte) 10, false);
        if (list == null || list.isEmpty()) {
            ej6.j("Product list cannot be empty.");
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ta9 ta9Var = (ta9) it.next();
            if (!"play_pass_subs".equals(ta9Var.b)) {
                hashSet.add(ta9Var.b);
            }
        }
        if (hashSet.size() > 1) {
            ej6.j("All products should be of the same product type.");
            return;
        }
        elg p = elg.p(list);
        xa8Var.b = p;
        if (p == null) {
            ej6.j("Product list must be set to a non empty list.");
            return;
        }
        this.d.c(new h39(xa8Var), new ag0(bk0Var, (byte) 4));
    }

    public final void p(String str, o89 o89Var) {
        uj0 uj0Var = this.d;
        uj0Var.getClass();
        if (uj0.f(new vag(uj0Var, o89Var, str), 30000L, new trg((Object) uj0Var, (Object) o89Var, (byte) 16), uj0Var.r(), uj0Var.e()) == null) {
            fk0 u = uj0Var.u();
            uj0Var.x(25, 9, u);
            rkg rkgVar = elg.b;
            o89Var.a(u, nng.e);
        }
    }

    public final void q() {
        if (j()) {
            return;
        }
        try {
            gvg.a(this.c);
            if (z21.b()) {
                return;
            }
            this.d.d(this);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
