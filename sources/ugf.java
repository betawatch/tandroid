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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ugf implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public ugf(nk0 nk0Var, vf9 vf9Var, String str) {
        this.a = (byte) 3;
        this.b = vf9Var;
        this.c = str;
        Objects.requireNonNull(nk0Var);
        this.d = nk0Var;
    }

    private final Object a() {
        gkf gkfVar;
        int readInt;
        String str;
        nk0 nk0Var = (nk0) this.b;
        ey2 ey2Var = (ey2) this.c;
        dy2 dy2Var = (dy2) this.d;
        if (!nk0Var.n()) {
            yk0 yk0Var = pvf.h;
            nk0Var.x(2, 4, yk0Var);
            ey2Var.e(yk0Var);
            return null;
        }
        String str2 = dy2Var.b;
        try {
            vsf.g("BillingClient", "Consuming purchase with token: ".concat(str2));
            synchronized (nk0Var.a) {
                gkfVar = nk0Var.i;
            }
            if (gkfVar == null) {
                nk0Var.g(ey2Var, str2, pvf.h, e38.r1, "Service has been reset to null.", null);
                return null;
            }
            boolean z = nk0Var.n;
            Context context = nk0Var.g;
            if (z) {
                String packageName = context.getPackageName();
                boolean z2 = nk0Var.n;
                String str3 = nk0Var.c;
                String str4 = nk0Var.d;
                long longValue = nk0Var.A.longValue();
                Bundle bundle = new Bundle();
                if (z2) {
                    vsf.b(bundle, str3, str4, longValue);
                }
                Bundle Z = ((vjf) gkfVar).Z(packageName, str2, bundle);
                readInt = Z.getInt("RESPONSE_CODE");
                str = vsf.f("BillingClient", Z);
            } else {
                String packageName2 = context.getPackageName();
                vjf vjfVar = (vjf) gkfVar;
                Parcel X = vjfVar.X();
                X.writeInt(3);
                X.writeString(packageName2);
                X.writeString(str2);
                Parcel Y = vjfVar.Y(X, 5);
                readInt = Y.readInt();
                Y.recycle();
                str = "";
            }
            yk0 a = pvf.a(readInt, str);
            if (readInt == 0) {
                vsf.g("BillingClient", "Successfully consumed purchase.");
                ey2Var.e(a);
                return null;
            }
            nk0Var.g(ey2Var, str2, a, 23, "Error consuming purchase with token. Response code: " + readInt, null);
            return null;
        } catch (DeadObjectException e) {
            nk0Var.g(ey2Var, str2, pvf.h, 29, "Error consuming purchase!", e);
            return null;
        } catch (Exception e2) {
            nk0Var.g(ey2Var, str2, pvf.f, 29, "Error consuming purchase!", e2);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x00ab, code lost:
    
        r0 = r1.s(pvf.h, e38.r1, "Service has been reset to null.", r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object b() {
        jr jrVar;
        int i;
        gkf gkfVar;
        int i2;
        int i3;
        nk0 nk0Var = (nk0) this.b;
        tg0 tg0Var = (tg0) this.c;
        zl8 zl8Var = (zl8) this.d;
        Exception exc = null;
        if (!nk0Var.n()) {
            yk0 yk0Var = pvf.h;
            nk0Var.x(2, 7, yk0Var);
            qqf qqfVar = crf.b;
            ((uk0) tg0Var.b).b(yk0Var, ltf.e);
            return null;
        }
        if (!nk0Var.r) {
            vsf.h("BillingClient", "Querying product details is not supported.");
            yk0 yk0Var2 = pvf.m;
            nk0Var.x(20, 7, yk0Var2);
            qqf qqfVar2 = crf.b;
            ((uk0) tg0Var.b).b(yk0Var2, ltf.e);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i4 = 0;
        String str = ((zh9) ((crf) zl8Var.b).get(0)).b;
        crf crfVar = (crf) zl8Var.b;
        int size = crfVar.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                jrVar = new jr(0, "", arrayList, arrayList2);
                break;
            }
            int i6 = i5 + 20;
            ArrayList arrayList3 = new ArrayList(crfVar.subList(i5, i6 > size ? size : i6));
            ArrayList<String> arrayList4 = new ArrayList<>();
            int size2 = arrayList3.size();
            for (int i7 = i4; i7 < size2; i7++) {
                arrayList4.add(((zh9) arrayList3.get(i7)).a);
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ITEM_ID_LIST", arrayList4);
            String str2 = nk0Var.c;
            bundle.putString("playBillingLibraryVersion", str2);
            try {
                synchronized (nk0Var.a) {
                    try {
                        gkfVar = nk0Var.i;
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
                if (gkfVar == null) {
                    break;
                }
                if (nk0Var.s) {
                    nk0Var.x.getClass();
                }
                nk0Var.g.getPackageName();
                nk0Var.g.getPackageName();
                nk0Var.g.getPackageName();
                nk0Var.g.getPackageName();
                i = 43;
                try {
                    Bundle e0 = ((vjf) gkfVar).e0(true != nk0Var.t ? 17 : 20, nk0Var.g.getPackageName(), str, bundle, vsf.d(str2, nk0Var.d, arrayList3, new vgf(), nk0Var.A.longValue()));
                    if (e0 == null) {
                        jrVar = nk0Var.s(pvf.n, 44, "queryProductDetailsAsync got empty product details response.", null);
                        break;
                    }
                    if (e0.containsKey("DETAILS_LIST")) {
                        ArrayList<String> stringArrayList = e0.getStringArrayList("DETAILS_LIST");
                        if (stringArrayList == null) {
                            jrVar = nk0Var.s(pvf.n, 46, "queryProductDetailsAsync got null response list", null);
                            break;
                        }
                        ArrayList arrayList5 = new ArrayList();
                        int size3 = stringArrayList.size();
                        int i8 = 0;
                        while (i8 < size3) {
                            try {
                                w59 w59Var = new w59(stringArrayList.get(i8));
                                vsf.g("BillingClient", "Got product details: ".concat(w59Var.toString()));
                                arrayList5.add(w59Var);
                                i8++;
                                crfVar = crfVar;
                            } catch (JSONException e) {
                                jrVar = nk0Var.s(pvf.a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e);
                            }
                        }
                        crf crfVar2 = crfVar;
                        ArrayList<String> stringArrayList2 = e0.getStringArrayList("UNFETCHED_PRODUCT_LIST");
                        try {
                            ArrayList arrayList6 = new ArrayList();
                            if (stringArrayList2 != null) {
                                int size4 = stringArrayList2.size();
                                int i9 = 0;
                                while (i9 < size4) {
                                    String str3 = stringArrayList2.get(i9);
                                    i9++;
                                    pde pdeVar = new pde(str3);
                                    vsf.g("BillingClient", "Got unfetchedProduct: ".concat(pdeVar.toString()));
                                    arrayList6.add(pdeVar);
                                }
                            } else {
                                int size5 = arrayList3.size();
                                int i10 = 0;
                                while (i10 < size5) {
                                    Object obj = arrayList3.get(i10);
                                    i10++;
                                    zh9 zh9Var = (zh9) obj;
                                    int size6 = arrayList5.size();
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 >= size6) {
                                            i2 = size5;
                                            i3 = size;
                                            arrayList6.add(new pde(new JSONObject().put("productId", zh9Var.a).put(TeXSymbolParser.TYPE_ATTR, zh9Var.b).put("statusCode", 0).toString()));
                                            break;
                                        }
                                        Object obj2 = arrayList5.get(i11);
                                        i11++;
                                        w59 w59Var2 = (w59) obj2;
                                        i2 = size5;
                                        i3 = size;
                                        if (!zh9Var.a.equals(w59Var2.c) || !zh9Var.b.equals(w59Var2.d)) {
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
                            crfVar = crfVar2;
                            size = size;
                            exc = null;
                            i4 = 0;
                        } catch (JSONException e2) {
                            jrVar = nk0Var.s(pvf.a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode UnfetchedProduct. \n Exception: ", e2);
                        }
                    } else {
                        int a = vsf.a("BillingClient", e0);
                        String f = vsf.f("BillingClient", e0);
                        jrVar = a != 0 ? nk0Var.s(pvf.a(a, f), 23, ayb.i(a, "getSkuDetails() failed for queryProductDetailsAsync. Response code: "), null) : nk0Var.s(pvf.a(6, f), 45, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.", null);
                    }
                } catch (DeadObjectException e3) {
                    e = e3;
                    jrVar = nk0Var.s(pvf.h, i, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                    ((uk0) tg0Var.b).b(pvf.a(jrVar.b, (String) jrVar.d), (ArrayList) jrVar.c);
                    return null;
                } catch (Exception e4) {
                    e = e4;
                    jrVar = nk0Var.s(pvf.f, i, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                    ((uk0) tg0Var.b).b(pvf.a(jrVar.b, (String) jrVar.d), (ArrayList) jrVar.c);
                    return null;
                }
            } catch (DeadObjectException e5) {
                e = e5;
                i = 43;
            } catch (Exception e6) {
                e = e6;
            }
        }
        ((uk0) tg0Var.b).b(pvf.a(jrVar.b, (String) jrVar.d), (ArrayList) jrVar.c);
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x0092, code lost:
    
        r17 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0088, code lost:
    
        r0 = r2.w(pvf.h, e38.r1, "Service has been reset to null", r3);
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0168 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object c() {
        Exception exc;
        l8b w;
        ArrayList arrayList;
        gkf gkfVar;
        yk0 a;
        int i;
        nk0 nk0Var = (nk0) this.d;
        Exception exc2 = null;
        int i2 = 9;
        if (!nk0Var.n()) {
            yk0 yk0Var = pvf.h;
            nk0Var.x(2, 9, yk0Var);
            vf9 vf9Var = (vf9) this.b;
            qqf qqfVar = crf.b;
            vf9Var.a(yk0Var, ltf.e);
            return null;
        }
        String str = (String) this.c;
        if (TextUtils.isEmpty(str)) {
            vsf.h("BillingClient", "Please provide a valid product type.");
            yk0 yk0Var2 = pvf.d;
            nk0Var.x(50, 9, yk0Var2);
            vf9 vf9Var2 = (vf9) this.b;
            qqf qqfVar2 = crf.b;
            vf9Var2.a(yk0Var2, ltf.e);
            return null;
        }
        vsf.g("BillingClient", "Querying owned items, item type: ".concat(str));
        ArrayList arrayList2 = new ArrayList();
        boolean z = nk0Var.n;
        nk0Var.x.getClass();
        nk0Var.x.getClass();
        long longValue = nk0Var.A.longValue();
        Bundle bundle = new Bundle();
        vsf.b(bundle, nk0Var.c, nk0Var.d, longValue);
        int i3 = 1;
        if (z) {
            bundle.putBoolean("enablePendingPurchases", true);
        }
        String str2 = null;
        while (true) {
            try {
                synchronized (nk0Var.a) {
                    try {
                        gkfVar = nk0Var.i;
                    } catch (Throwable th) {
                        th = th;
                        exc = exc2;
                        while (true) {
                            try {
                                try {
                                    throw th;
                                } catch (DeadObjectException e) {
                                    e = e;
                                    w = nk0Var.w(pvf.h, 52, "Got exception trying to get purchases try to reconnect", e);
                                    arrayList = (ArrayList) w.b;
                                    vf9 vf9Var3 = (vf9) this.b;
                                    yk0 yk0Var3 = (yk0) w.c;
                                    if (arrayList != null) {
                                    }
                                    return exc;
                                } catch (Exception e2) {
                                    e = e2;
                                    w = nk0Var.w(pvf.f, 52, "Got exception trying to get purchases try to reconnect", e);
                                    arrayList = (ArrayList) w.b;
                                    vf9 vf9Var32 = (vf9) this.b;
                                    yk0 yk0Var32 = (yk0) w.c;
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
                if (gkfVar == null) {
                    break;
                }
                Bundle d0 = nk0Var.n ? ((vjf) gkfVar).d0(nk0Var.w ? 26 : nk0Var.v ? 24 : nk0Var.s ? 19 : i2, nk0Var.g.getPackageName(), str, str2, bundle) : ((vjf) gkfVar).c0(nk0Var.g.getPackageName(), str, str2);
                yk0 yk0Var4 = pvf.f;
                if (d0 == null) {
                    vsf.h("BillingClient", "getPurchase() got null owned items list");
                    i = 54;
                } else {
                    int a2 = vsf.a("BillingClient", d0);
                    String f = vsf.f("BillingClient", d0);
                    g1 a3 = yk0.a();
                    a3.a = a2;
                    a3.c = f;
                    a = a3.a();
                    if (a2 != 0) {
                        vsf.h("BillingClient", "getPurchase() failed. Response code: " + a2);
                        i = 23;
                    } else if (d0.containsKey("INAPP_PURCHASE_ITEM_LIST") && d0.containsKey("INAPP_PURCHASE_DATA_LIST") && d0.containsKey("INAPP_DATA_SIGNATURE_LIST")) {
                        ArrayList<String> stringArrayList = d0.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                        ArrayList<String> stringArrayList2 = d0.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                        ArrayList<String> stringArrayList3 = d0.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                        if (stringArrayList == null) {
                            vsf.h("BillingClient", "Bundle returned from getPurchase() contains null SKUs list.");
                            i = 56;
                        } else if (stringArrayList2 == null) {
                            vsf.h("BillingClient", "Bundle returned from getPurchase() contains null purchases list.");
                            i = 57;
                        } else if (stringArrayList3 == null) {
                            vsf.h("BillingClient", "Bundle returned from getPurchase() contains null signatures list.");
                            i = 58;
                        } else {
                            a = pvf.g;
                            i = i3;
                        }
                    } else {
                        vsf.h("BillingClient", "Bundle returned from getPurchase() doesn't contain required fields.");
                        i = 55;
                    }
                    if (a == pvf.g) {
                        w = nk0Var.w(a, i, "Purchase bundle invalid", exc2);
                        break;
                    }
                    ArrayList<String> stringArrayList4 = d0.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                    ArrayList<String> stringArrayList5 = d0.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                    ArrayList<String> stringArrayList6 = d0.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                    exc = exc2;
                    boolean z2 = false;
                    for (int i4 = 0; i4 < stringArrayList5.size(); i4++) {
                        String str3 = stringArrayList5.get(i4);
                        String str4 = stringArrayList6.get(i4);
                        vsf.g("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList4.get(i4))));
                        try {
                            Purchase purchase = new Purchase(str3, str4);
                            if (TextUtils.isEmpty(purchase.b())) {
                                vsf.h("BillingClient", "BUG: empty/null token!");
                                z2 = true;
                            }
                            arrayList2.add(purchase);
                        } catch (JSONException e3) {
                            w = nk0Var.w(pvf.f, 51, "Got an exception trying to decode the purchase!", e3);
                        }
                    }
                    if (z2) {
                        i2 = 9;
                        nk0Var.x(26, 9, yk0Var4);
                    } else {
                        i2 = 9;
                    }
                    str2 = d0.getString("INAPP_CONTINUATION_TOKEN");
                    vsf.g("BillingClient", "Continuation token: ".concat(String.valueOf(str2)));
                    if (TextUtils.isEmpty(str2)) {
                        w = new l8b(pvf.g, arrayList2, false, (byte) 21);
                        break;
                    }
                    exc2 = exc;
                    i3 = 1;
                }
                a = yk0Var4;
                if (a == pvf.g) {
                }
            } catch (DeadObjectException e4) {
                e = e4;
                exc = exc2;
            } catch (Exception e5) {
                e = e5;
                exc = exc2;
            }
        }
        arrayList = (ArrayList) w.b;
        vf9 vf9Var322 = (vf9) this.b;
        yk0 yk0Var322 = (yk0) w.c;
        if (arrayList != null) {
            vf9Var322.a(yk0Var322, arrayList);
        } else {
            qqf qqfVar3 = crf.b;
            vf9Var322.a(yk0Var322, ltf.e);
        }
        return exc;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Bundle c;
        gkf gkfVar;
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
                nk0 nk0Var = (nk0) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                try {
                    synchronized (nk0Var.a) {
                        gkfVar = nk0Var.i;
                    }
                    if (gkfVar == null) {
                        return vsf.c(e38.r1, pvf.h);
                    }
                    return ((vjf) gkfVar).a0(nk0Var.g.getPackageName(), str, str2);
                } catch (DeadObjectException e) {
                    yk0 yk0Var = pvf.h;
                    String a = xuf.a(e);
                    c = vsf.c(5, yk0Var);
                    if (a != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a);
                    }
                    return c;
                } catch (Exception e2) {
                    yk0 yk0Var2 = pvf.f;
                    String a2 = xuf.a(e2);
                    c = vsf.c(5, yk0Var2);
                    if (a2 != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                    }
                    return c;
                }
        }
    }

    public /* synthetic */ ugf(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
