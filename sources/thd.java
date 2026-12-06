// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Parcel;
import android.text.TextUtils;
import com.android.billingclient.api.Purchase;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class thd implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public thd(yi0 yi0Var, j59 j59Var, String str) {
        this.a = (byte) 3;
        this.b = j59Var;
        this.c = str;
        Objects.requireNonNull(yi0Var);
        this.d = yi0Var;
    }

    private final Object a() {
        jld jldVar;
        int readInt;
        String str;
        yi0 yi0Var = (yi0) this.b;
        nv2 nv2Var = (nv2) this.c;
        mv2 mv2Var = (mv2) this.d;
        if (!yi0Var.n()) {
            kj0 kj0Var = uwd.h;
            yi0Var.y(2, 4, kj0Var);
            nv2Var.e(kj0Var);
            return null;
        }
        String str2 = mv2Var.a;
        try {
            bud.g("BillingClient", "Consuming purchase with token: ".concat(str2));
            synchronized (yi0Var.a) {
                jldVar = yi0Var.i;
            }
            if (jldVar == null) {
                yi0Var.g(nv2Var, str2, uwd.h, yt7.r1, "Service has been reset to null.", null);
                return null;
            }
            boolean z = yi0Var.n;
            Context context = yi0Var.g;
            if (z) {
                String packageName = context.getPackageName();
                boolean z2 = yi0Var.n;
                String str3 = yi0Var.c;
                String str4 = yi0Var.d;
                long longValue = yi0Var.A.longValue();
                Bundle bundle = new Bundle();
                if (z2) {
                    bud.b(bundle, str3, str4, longValue);
                }
                Bundle Z = ((ykd) jldVar).Z(packageName, str2, bundle);
                readInt = Z.getInt("RESPONSE_CODE");
                str = bud.f("BillingClient", Z);
            } else {
                String packageName2 = context.getPackageName();
                ykd ykdVar = (ykd) jldVar;
                Parcel X = ykdVar.X();
                X.writeInt(3);
                X.writeString(packageName2);
                X.writeString(str2);
                Parcel Y = ykdVar.Y(X, 5);
                readInt = Y.readInt();
                Y.recycle();
                str = "";
            }
            kj0 a = uwd.a(readInt, str);
            if (readInt == 0) {
                bud.g("BillingClient", "Successfully consumed purchase.");
                nv2Var.e(a);
                return null;
            }
            yi0Var.g(nv2Var, str2, a, 23, "Error consuming purchase with token. Response code: " + readInt, null);
            return null;
        } catch (DeadObjectException e) {
            yi0Var.g(nv2Var, str2, uwd.h, 29, "Error consuming purchase!", e);
            return null;
        } catch (Exception e2) {
            yi0Var.g(nv2Var, str2, uwd.f, 29, "Error consuming purchase!", e2);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x00ab, code lost:
    
        r0 = r1.s(uwd.h, yt7.r1, "Service has been reset to null.", r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object b() {
        cq cqVar;
        int i;
        jld jldVar;
        int i2;
        int i3;
        yi0 yi0Var = (yi0) this.b;
        wh0 wh0Var = (wh0) this.c;
        xu4 xu4Var = (xu4) this.d;
        Exception exc = null;
        if (!yi0Var.n()) {
            kj0 kj0Var = uwd.h;
            yi0Var.y(2, 7, kj0Var);
            xrd xrdVar = jsd.b;
            ((fj0) wh0Var.b).g(kj0Var, rud.e);
            return null;
        }
        if (!yi0Var.r) {
            bud.h("BillingClient", "Querying product details is not supported.");
            kj0 kj0Var2 = uwd.m;
            yi0Var.y(20, 7, kj0Var2);
            xrd xrdVar2 = jsd.b;
            ((fj0) wh0Var.b).g(kj0Var2, rud.e);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i4 = 0;
        String str = ((m79) ((jsd) xu4Var.b).get(0)).b;
        jsd jsdVar = (jsd) xu4Var.b;
        int size = jsdVar.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                cqVar = new cq(0, "", arrayList, arrayList2);
                break;
            }
            int i6 = i5 + 20;
            ArrayList arrayList3 = new ArrayList(jsdVar.subList(i5, i6 > size ? size : i6));
            ArrayList<String> arrayList4 = new ArrayList<>();
            int size2 = arrayList3.size();
            for (int i7 = i4; i7 < size2; i7++) {
                arrayList4.add(((m79) arrayList3.get(i7)).a);
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ITEM_ID_LIST", arrayList4);
            String str2 = yi0Var.c;
            bundle.putString("playBillingLibraryVersion", str2);
            try {
                synchronized (yi0Var.a) {
                    try {
                        jldVar = yi0Var.i;
                    } finally {
                        th = th;
                        i = 43;
                        while (true) {
                            try {
                            } catch (Throwable th) {
                                th = th;
                            }
                        }
                    }
                }
                if (jldVar == null) {
                    break;
                }
                if (yi0Var.s) {
                    yi0Var.x.getClass();
                }
                yi0Var.g.getPackageName();
                yi0Var.g.getPackageName();
                yi0Var.g.getPackageName();
                yi0Var.g.getPackageName();
                i = 43;
                try {
                    Bundle e0 = ((ykd) jldVar).e0(true != yi0Var.t ? 17 : 20, yi0Var.g.getPackageName(), str, bundle, bud.d(str2, yi0Var.d, arrayList3, new uhd(), yi0Var.A.longValue()));
                    if (e0 == null) {
                        cqVar = yi0Var.s(uwd.n, 44, "queryProductDetailsAsync got empty product details response.", null);
                        break;
                    }
                    if (e0.containsKey("DETAILS_LIST")) {
                        ArrayList<String> stringArrayList = e0.getStringArrayList("DETAILS_LIST");
                        if (stringArrayList == null) {
                            cqVar = yi0Var.s(uwd.n, 46, "queryProductDetailsAsync got null response list", null);
                            break;
                        }
                        ArrayList arrayList5 = new ArrayList();
                        int size3 = stringArrayList.size();
                        int i8 = 0;
                        while (i8 < size3) {
                            try {
                                sv8 sv8Var = new sv8(stringArrayList.get(i8));
                                bud.g("BillingClient", "Got product details: ".concat(sv8Var.toString()));
                                arrayList5.add(sv8Var);
                                i8++;
                                jsdVar = jsdVar;
                            } catch (JSONException e) {
                                cqVar = yi0Var.s(uwd.a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e);
                            }
                        }
                        jsd jsdVar2 = jsdVar;
                        ArrayList<String> stringArrayList2 = e0.getStringArrayList("UNFETCHED_PRODUCT_LIST");
                        try {
                            ArrayList arrayList6 = new ArrayList();
                            if (stringArrayList2 != null) {
                                int size4 = stringArrayList2.size();
                                int i9 = 0;
                                while (i9 < size4) {
                                    String str3 = stringArrayList2.get(i9);
                                    i9++;
                                    ahc ahcVar = new ahc(str3);
                                    bud.g("BillingClient", "Got unfetchedProduct: ".concat(ahcVar.toString()));
                                    arrayList6.add(ahcVar);
                                }
                            } else {
                                int size5 = arrayList3.size();
                                int i10 = 0;
                                while (i10 < size5) {
                                    Object obj = arrayList3.get(i10);
                                    i10++;
                                    m79 m79Var = (m79) obj;
                                    int size6 = arrayList5.size();
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 >= size6) {
                                            i2 = size5;
                                            i3 = size;
                                            arrayList6.add(new ahc(new JSONObject().put("productId", m79Var.a).put(TeXSymbolParser.TYPE_ATTR, m79Var.b).put("statusCode", 0).toString()));
                                            break;
                                        }
                                        Object obj2 = arrayList5.get(i11);
                                        i11++;
                                        sv8 sv8Var2 = (sv8) obj2;
                                        i2 = size5;
                                        i3 = size;
                                        if (!m79Var.a.equals(sv8Var2.c) || !m79Var.b.equals(sv8Var2.d)) {
                                            size5 = i2;
                                            size = i3;
                                        }
                                    }
                                    size5 = i2;
                                    size = i3;
                                }
                            }
                            arrayList.addAll(arrayList5);
                            arrayList2.addAll(arrayList6);
                            i5 = i6;
                            jsdVar = jsdVar2;
                            size = size;
                            exc = null;
                            i4 = 0;
                        } catch (JSONException e2) {
                            cqVar = yi0Var.s(uwd.a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode UnfetchedProduct. \n Exception: ", e2);
                        }
                    } else {
                        int a = bud.a("BillingClient", e0);
                        String f = bud.f("BillingClient", e0);
                        cqVar = a != 0 ? yi0Var.s(uwd.a(a, f), 23, to9.k(a, "getSkuDetails() failed for queryProductDetailsAsync. Response code: "), null) : yi0Var.s(uwd.a(6, f), 45, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.", null);
                    }
                } catch (DeadObjectException e3) {
                    e = e3;
                    cqVar = yi0Var.s(uwd.h, i, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                    ((fj0) wh0Var.b).g(uwd.a(cqVar.b, (String) cqVar.d), (ArrayList) cqVar.c);
                    return null;
                } catch (Exception e4) {
                    e = e4;
                    cqVar = yi0Var.s(uwd.f, i, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                    ((fj0) wh0Var.b).g(uwd.a(cqVar.b, (String) cqVar.d), (ArrayList) cqVar.c);
                    return null;
                }
            } catch (DeadObjectException e5) {
                e = e5;
                i = 43;
            } catch (Exception e6) {
                e = e6;
            }
        }
        ((fj0) wh0Var.b).g(uwd.a(cqVar.b, (String) cqVar.d), (ArrayList) cqVar.c);
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x0088, code lost:
    
        r0 = r2.x(uwd.h, yt7.r1, "Service has been reset to null", r3);
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0168 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object c() {
        Exception exc;
        bec x;
        ArrayList arrayList;
        jld jldVar;
        Bundle d0;
        kj0 a;
        int i;
        yi0 yi0Var = (yi0) this.d;
        Exception exc2 = null;
        int i2 = 9;
        if (!yi0Var.n()) {
            kj0 kj0Var = uwd.h;
            yi0Var.y(2, 9, kj0Var);
            j59 j59Var = (j59) this.b;
            xrd xrdVar = jsd.b;
            j59Var.a(kj0Var, rud.e);
            return null;
        }
        String str = (String) this.c;
        if (TextUtils.isEmpty(str)) {
            bud.h("BillingClient", "Please provide a valid product type.");
            kj0 kj0Var2 = uwd.d;
            yi0Var.y(50, 9, kj0Var2);
            j59 j59Var2 = (j59) this.b;
            xrd xrdVar2 = jsd.b;
            j59Var2.a(kj0Var2, rud.e);
            return null;
        }
        bud.g("BillingClient", "Querying owned items, item type: ".concat(str));
        ArrayList arrayList2 = new ArrayList();
        boolean z = yi0Var.n;
        yi0Var.x.getClass();
        yi0Var.x.getClass();
        long longValue = yi0Var.A.longValue();
        Bundle bundle = new Bundle();
        bud.b(bundle, yi0Var.c, yi0Var.d, longValue);
        int i3 = 1;
        if (z) {
            bundle.putBoolean("enablePendingPurchases", true);
        }
        String str2 = null;
        while (true) {
            try {
                synchronized (yi0Var.a) {
                    try {
                        jldVar = yi0Var.i;
                    } catch (Throwable th) {
                        th = th;
                        exc = exc2;
                        while (true) {
                            try {
                                try {
                                    throw th;
                                } catch (DeadObjectException e) {
                                    e = e;
                                    x = yi0Var.x(uwd.h, 52, "Got exception trying to get purchases try to reconnect", e);
                                    arrayList = (ArrayList) x.b;
                                    j59 j59Var3 = (j59) this.b;
                                    kj0 kj0Var3 = (kj0) x.c;
                                    if (arrayList != null) {
                                    }
                                    return exc;
                                } catch (Exception e2) {
                                    e = e2;
                                    x = yi0Var.x(uwd.f, 52, "Got exception trying to get purchases try to reconnect", e);
                                    arrayList = (ArrayList) x.b;
                                    j59 j59Var32 = (j59) this.b;
                                    kj0 kj0Var32 = (kj0) x.c;
                                    if (arrayList != null) {
                                    }
                                    return exc;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                    }
                }
                if (jldVar == null) {
                    break;
                }
                if (yi0Var.n) {
                    d0 = ((ykd) jldVar).d0(yi0Var.w ? 26 : yi0Var.v ? 24 : yi0Var.s ? 19 : i2, yi0Var.g.getPackageName(), str, str2, bundle);
                } else {
                    d0 = ((ykd) jldVar).c0(yi0Var.g.getPackageName(), str, str2);
                }
                kj0 kj0Var4 = uwd.f;
                if (d0 == null) {
                    bud.h("BillingClient", "getPurchase() got null owned items list");
                    i = 54;
                } else {
                    int a2 = bud.a("BillingClient", d0);
                    String f = bud.f("BillingClient", d0);
                    h1 a3 = kj0.a();
                    a3.a = a2;
                    a3.c = f;
                    a = a3.a();
                    if (a2 != 0) {
                        bud.h("BillingClient", "getPurchase() failed. Response code: " + a2);
                        i = 23;
                    } else if (d0.containsKey("INAPP_PURCHASE_ITEM_LIST") && d0.containsKey("INAPP_PURCHASE_DATA_LIST") && d0.containsKey("INAPP_DATA_SIGNATURE_LIST")) {
                        ArrayList<String> stringArrayList = d0.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                        ArrayList<String> stringArrayList2 = d0.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                        ArrayList<String> stringArrayList3 = d0.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                        if (stringArrayList == null) {
                            bud.h("BillingClient", "Bundle returned from getPurchase() contains null SKUs list.");
                            i = 56;
                        } else if (stringArrayList2 == null) {
                            bud.h("BillingClient", "Bundle returned from getPurchase() contains null purchases list.");
                            i = 57;
                        } else if (stringArrayList3 == null) {
                            bud.h("BillingClient", "Bundle returned from getPurchase() contains null signatures list.");
                            i = 58;
                        } else {
                            a = uwd.g;
                            i = i3;
                        }
                    } else {
                        bud.h("BillingClient", "Bundle returned from getPurchase() doesn't contain required fields.");
                        i = 55;
                    }
                    if (a == uwd.g) {
                        x = yi0Var.x(a, i, "Purchase bundle invalid", exc2);
                        break;
                    }
                    ArrayList<String> stringArrayList4 = d0.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                    ArrayList<String> stringArrayList5 = d0.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                    ArrayList<String> stringArrayList6 = d0.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                    int i4 = 0;
                    exc = exc2;
                    boolean z2 = false;
                    while (i4 < stringArrayList5.size()) {
                        String str3 = stringArrayList5.get(i4);
                        String str4 = stringArrayList6.get(i4);
                        ArrayList<String> arrayList3 = stringArrayList4;
                        bud.g("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList4.get(i4))));
                        try {
                            Purchase purchase = new Purchase(str3, str4);
                            if (TextUtils.isEmpty(purchase.b())) {
                                bud.h("BillingClient", "BUG: empty/null token!");
                                z2 = true;
                            }
                            arrayList2.add(purchase);
                            i4++;
                            stringArrayList4 = arrayList3;
                        } catch (JSONException e3) {
                            x = yi0Var.x(uwd.f, 51, "Got an exception trying to decode the purchase!", e3);
                        }
                    }
                    if (z2) {
                        i2 = 9;
                        yi0Var.y(26, 9, kj0Var4);
                    } else {
                        i2 = 9;
                    }
                    str2 = d0.getString("INAPP_CONTINUATION_TOKEN");
                    bud.g("BillingClient", "Continuation token: ".concat(String.valueOf(str2)));
                    if (TextUtils.isEmpty(str2)) {
                        x = new bec(uwd.g, arrayList2, (byte) 16);
                        break;
                    }
                    exc2 = exc;
                    i3 = 1;
                }
                a = kj0Var4;
                if (a == uwd.g) {
                }
            } catch (DeadObjectException e4) {
                e = e4;
                exc = exc2;
            } catch (Exception e5) {
                e = e5;
                exc = exc2;
            }
        }
        exc = exc2;
        arrayList = (ArrayList) x.b;
        j59 j59Var322 = (j59) this.b;
        kj0 kj0Var322 = (kj0) x.c;
        if (arrayList != null) {
            j59Var322.a(kj0Var322, arrayList);
        } else {
            xrd xrdVar3 = jsd.b;
            j59Var322.a(kj0Var322, rud.e);
        }
        return exc;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Bundle c;
        jld jldVar;
        switch (this.a) {
            case 0:
                return Boolean.valueOf(((SharedPreferences) this.b).getBoolean((String) this.c, ((Boolean) this.d).booleanValue()));
            case 1:
                return a();
            case 2:
                return b();
            case 3:
                return c();
            case 4:
                return Integer.valueOf(((SharedPreferences) this.b).getInt((String) this.c, ((Integer) this.d).intValue()));
            case 5:
                return Long.valueOf(((SharedPreferences) this.b).getLong((String) this.c, ((Long) this.d).longValue()));
            case 6:
                return ((SharedPreferences) this.b).getString((String) this.c, (String) this.d);
            default:
                yi0 yi0Var = (yi0) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                try {
                    synchronized (yi0Var.a) {
                        jldVar = yi0Var.i;
                    }
                    if (jldVar == null) {
                        return bud.c(uwd.h, yt7.r1);
                    }
                    return ((ykd) jldVar).a0(yi0Var.g.getPackageName(), str, str2);
                } catch (DeadObjectException e) {
                    kj0 kj0Var = uwd.h;
                    String a = cwd.a(e);
                    c = bud.c(kj0Var, 5);
                    if (a != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a);
                    }
                    return c;
                } catch (Exception e2) {
                    kj0 kj0Var2 = uwd.f;
                    String a2 = cwd.a(e2);
                    c = bud.c(kj0Var2, 5);
                    if (a2 != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                    }
                    return c;
                }
        }
    }

    public /* synthetic */ thd(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
