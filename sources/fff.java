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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class fff implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public fff(nk0 nk0Var, ve9 ve9Var, String str) {
        this.a = (byte) 3;
        this.b = ve9Var;
        this.c = str;
        Objects.requireNonNull(nk0Var);
        this.d = nk0Var;
    }

    private final Object a() {
        rif rifVar;
        int readInt;
        String str;
        nk0 nk0Var = (nk0) this.b;
        dy2 dy2Var = (dy2) this.c;
        cy2 cy2Var = (cy2) this.d;
        if (!nk0Var.n()) {
            yk0 yk0Var = auf.h;
            nk0Var.x(2, 4, yk0Var);
            dy2Var.e(yk0Var);
            return null;
        }
        String str2 = cy2Var.b;
        try {
            grf.g("BillingClient", "Consuming purchase with token: ".concat(str2));
            synchronized (nk0Var.a) {
                rifVar = nk0Var.i;
            }
            if (rifVar == null) {
                nk0Var.g(dy2Var, str2, auf.h, q28.r1, "Service has been reset to null.", null);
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
                    grf.b(bundle, str3, str4, longValue);
                }
                Bundle Z = ((gif) rifVar).Z(packageName, str2, bundle);
                readInt = Z.getInt("RESPONSE_CODE");
                str = grf.f("BillingClient", Z);
            } else {
                String packageName2 = context.getPackageName();
                gif gifVar = (gif) rifVar;
                Parcel X = gifVar.X();
                X.writeInt(3);
                X.writeString(packageName2);
                X.writeString(str2);
                Parcel Y = gifVar.Y(X, 5);
                readInt = Y.readInt();
                Y.recycle();
                str = "";
            }
            yk0 a = auf.a(readInt, str);
            if (readInt == 0) {
                grf.g("BillingClient", "Successfully consumed purchase.");
                dy2Var.e(a);
                return null;
            }
            nk0Var.g(dy2Var, str2, a, 23, "Error consuming purchase with token. Response code: " + readInt, null);
            return null;
        } catch (DeadObjectException e) {
            nk0Var.g(dy2Var, str2, auf.h, 29, "Error consuming purchase!", e);
            return null;
        } catch (Exception e2) {
            nk0Var.g(dy2Var, str2, auf.f, 29, "Error consuming purchase!", e2);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x00ab, code lost:
    
        r0 = r1.s(auf.h, q28.r1, "Service has been reset to null.", r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object b() {
        jr jrVar;
        int i;
        rif rifVar;
        int i2;
        int i3;
        nk0 nk0Var = (nk0) this.b;
        tg0 tg0Var = (tg0) this.c;
        zk8 zk8Var = (zk8) this.d;
        Exception exc = null;
        if (!nk0Var.n()) {
            yk0 yk0Var = auf.h;
            nk0Var.x(2, 7, yk0Var);
            bpf bpfVar = npf.b;
            ((uk0) tg0Var.b).b(yk0Var, wrf.e);
            return null;
        }
        if (!nk0Var.r) {
            grf.h("BillingClient", "Querying product details is not supported.");
            yk0 yk0Var2 = auf.m;
            nk0Var.x(20, 7, yk0Var2);
            bpf bpfVar2 = npf.b;
            ((uk0) tg0Var.b).b(yk0Var2, wrf.e);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i4 = 0;
        String str = ((ah9) ((npf) zk8Var.b).get(0)).b;
        npf npfVar = (npf) zk8Var.b;
        int size = npfVar.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                jrVar = new jr(0, "", arrayList, arrayList2);
                break;
            }
            int i6 = i5 + 20;
            ArrayList arrayList3 = new ArrayList(npfVar.subList(i5, i6 > size ? size : i6));
            ArrayList<String> arrayList4 = new ArrayList<>();
            int size2 = arrayList3.size();
            for (int i7 = i4; i7 < size2; i7++) {
                arrayList4.add(((ah9) arrayList3.get(i7)).a);
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ITEM_ID_LIST", arrayList4);
            String str2 = nk0Var.c;
            bundle.putString("playBillingLibraryVersion", str2);
            try {
                synchronized (nk0Var.a) {
                    try {
                        rifVar = nk0Var.i;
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
                if (rifVar == null) {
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
                    Bundle e0 = ((gif) rifVar).e0(true != nk0Var.t ? 17 : 20, nk0Var.g.getPackageName(), str, bundle, grf.d(str2, nk0Var.d, arrayList3, new gff(), nk0Var.A.longValue()));
                    if (e0 == null) {
                        jrVar = nk0Var.s(auf.n, 44, "queryProductDetailsAsync got empty product details response.", null);
                        break;
                    }
                    if (e0.containsKey("DETAILS_LIST")) {
                        ArrayList<String> stringArrayList = e0.getStringArrayList("DETAILS_LIST");
                        if (stringArrayList == null) {
                            jrVar = nk0Var.s(auf.n, 46, "queryProductDetailsAsync got null response list", null);
                            break;
                        }
                        ArrayList arrayList5 = new ArrayList();
                        int size3 = stringArrayList.size();
                        int i8 = 0;
                        while (i8 < size3) {
                            try {
                                x49 x49Var = new x49(stringArrayList.get(i8));
                                grf.g("BillingClient", "Got product details: ".concat(x49Var.toString()));
                                arrayList5.add(x49Var);
                                i8++;
                                npfVar = npfVar;
                            } catch (JSONException e) {
                                jrVar = nk0Var.s(auf.a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e);
                            }
                        }
                        npf npfVar2 = npfVar;
                        ArrayList<String> stringArrayList2 = e0.getStringArrayList("UNFETCHED_PRODUCT_LIST");
                        try {
                            ArrayList arrayList6 = new ArrayList();
                            if (stringArrayList2 != null) {
                                int size4 = stringArrayList2.size();
                                int i9 = 0;
                                while (i9 < size4) {
                                    String str3 = stringArrayList2.get(i9);
                                    i9++;
                                    dce dceVar = new dce(str3);
                                    grf.g("BillingClient", "Got unfetchedProduct: ".concat(dceVar.toString()));
                                    arrayList6.add(dceVar);
                                }
                            } else {
                                int size5 = arrayList3.size();
                                int i10 = 0;
                                while (i10 < size5) {
                                    Object obj = arrayList3.get(i10);
                                    i10++;
                                    ah9 ah9Var = (ah9) obj;
                                    int size6 = arrayList5.size();
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 >= size6) {
                                            i2 = size5;
                                            i3 = size;
                                            arrayList6.add(new dce(new JSONObject().put("productId", ah9Var.a).put(TeXSymbolParser.TYPE_ATTR, ah9Var.b).put("statusCode", 0).toString()));
                                            break;
                                        }
                                        Object obj2 = arrayList5.get(i11);
                                        i11++;
                                        x49 x49Var2 = (x49) obj2;
                                        i2 = size5;
                                        i3 = size;
                                        if (!ah9Var.a.equals(x49Var2.c) || !ah9Var.b.equals(x49Var2.d)) {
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
                            npfVar = npfVar2;
                            size = size;
                            exc = null;
                            i4 = 0;
                        } catch (JSONException e2) {
                            jrVar = nk0Var.s(auf.a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode UnfetchedProduct. \n Exception: ", e2);
                        }
                    } else {
                        int a = grf.a("BillingClient", e0);
                        String f = grf.f("BillingClient", e0);
                        jrVar = a != 0 ? nk0Var.s(auf.a(a, f), 23, uwb.i(a, "getSkuDetails() failed for queryProductDetailsAsync. Response code: "), null) : nk0Var.s(auf.a(6, f), 45, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.", null);
                    }
                } catch (DeadObjectException e3) {
                    e = e3;
                    jrVar = nk0Var.s(auf.h, i, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                    ((uk0) tg0Var.b).b(auf.a(jrVar.b, (String) jrVar.d), (ArrayList) jrVar.c);
                    return null;
                } catch (Exception e4) {
                    e = e4;
                    jrVar = nk0Var.s(auf.f, i, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                    ((uk0) tg0Var.b).b(auf.a(jrVar.b, (String) jrVar.d), (ArrayList) jrVar.c);
                    return null;
                }
            } catch (DeadObjectException e5) {
                e = e5;
                i = 43;
            } catch (Exception e6) {
                e = e6;
            }
        }
        ((uk0) tg0Var.b).b(auf.a(jrVar.b, (String) jrVar.d), (ArrayList) jrVar.c);
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x0092, code lost:
    
        r17 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0088, code lost:
    
        r0 = r2.w(auf.h, q28.r1, "Service has been reset to null", r3);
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
        m7b w;
        ArrayList arrayList;
        rif rifVar;
        yk0 a;
        int i;
        nk0 nk0Var = (nk0) this.d;
        Exception exc2 = null;
        int i2 = 9;
        if (!nk0Var.n()) {
            yk0 yk0Var = auf.h;
            nk0Var.x(2, 9, yk0Var);
            ve9 ve9Var = (ve9) this.b;
            bpf bpfVar = npf.b;
            ve9Var.a(yk0Var, wrf.e);
            return null;
        }
        String str = (String) this.c;
        if (TextUtils.isEmpty(str)) {
            grf.h("BillingClient", "Please provide a valid product type.");
            yk0 yk0Var2 = auf.d;
            nk0Var.x(50, 9, yk0Var2);
            ve9 ve9Var2 = (ve9) this.b;
            bpf bpfVar2 = npf.b;
            ve9Var2.a(yk0Var2, wrf.e);
            return null;
        }
        grf.g("BillingClient", "Querying owned items, item type: ".concat(str));
        ArrayList arrayList2 = new ArrayList();
        boolean z = nk0Var.n;
        nk0Var.x.getClass();
        nk0Var.x.getClass();
        long longValue = nk0Var.A.longValue();
        Bundle bundle = new Bundle();
        grf.b(bundle, nk0Var.c, nk0Var.d, longValue);
        int i3 = 1;
        if (z) {
            bundle.putBoolean("enablePendingPurchases", true);
        }
        String str2 = null;
        while (true) {
            try {
                synchronized (nk0Var.a) {
                    try {
                        rifVar = nk0Var.i;
                    } catch (Throwable th) {
                        th = th;
                        exc = exc2;
                        while (true) {
                            try {
                                try {
                                    throw th;
                                } catch (DeadObjectException e) {
                                    e = e;
                                    w = nk0Var.w(auf.h, 52, "Got exception trying to get purchases try to reconnect", e);
                                    arrayList = (ArrayList) w.b;
                                    ve9 ve9Var3 = (ve9) this.b;
                                    yk0 yk0Var3 = (yk0) w.c;
                                    if (arrayList != null) {
                                    }
                                    return exc;
                                } catch (Exception e2) {
                                    e = e2;
                                    w = nk0Var.w(auf.f, 52, "Got exception trying to get purchases try to reconnect", e);
                                    arrayList = (ArrayList) w.b;
                                    ve9 ve9Var32 = (ve9) this.b;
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
                if (rifVar == null) {
                    break;
                }
                Bundle d0 = nk0Var.n ? ((gif) rifVar).d0(nk0Var.w ? 26 : nk0Var.v ? 24 : nk0Var.s ? 19 : i2, nk0Var.g.getPackageName(), str, str2, bundle) : ((gif) rifVar).c0(nk0Var.g.getPackageName(), str, str2);
                yk0 yk0Var4 = auf.f;
                if (d0 == null) {
                    grf.h("BillingClient", "getPurchase() got null owned items list");
                    i = 54;
                } else {
                    int a2 = grf.a("BillingClient", d0);
                    String f = grf.f("BillingClient", d0);
                    g1 a3 = yk0.a();
                    a3.a = a2;
                    a3.c = f;
                    a = a3.a();
                    if (a2 != 0) {
                        grf.h("BillingClient", "getPurchase() failed. Response code: " + a2);
                        i = 23;
                    } else if (d0.containsKey("INAPP_PURCHASE_ITEM_LIST") && d0.containsKey("INAPP_PURCHASE_DATA_LIST") && d0.containsKey("INAPP_DATA_SIGNATURE_LIST")) {
                        ArrayList<String> stringArrayList = d0.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                        ArrayList<String> stringArrayList2 = d0.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                        ArrayList<String> stringArrayList3 = d0.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                        if (stringArrayList == null) {
                            grf.h("BillingClient", "Bundle returned from getPurchase() contains null SKUs list.");
                            i = 56;
                        } else if (stringArrayList2 == null) {
                            grf.h("BillingClient", "Bundle returned from getPurchase() contains null purchases list.");
                            i = 57;
                        } else if (stringArrayList3 == null) {
                            grf.h("BillingClient", "Bundle returned from getPurchase() contains null signatures list.");
                            i = 58;
                        } else {
                            a = auf.g;
                            i = i3;
                        }
                    } else {
                        grf.h("BillingClient", "Bundle returned from getPurchase() doesn't contain required fields.");
                        i = 55;
                    }
                    if (a == auf.g) {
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
                        grf.g("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList4.get(i4))));
                        try {
                            Purchase purchase = new Purchase(str3, str4);
                            if (TextUtils.isEmpty(purchase.b())) {
                                grf.h("BillingClient", "BUG: empty/null token!");
                                z2 = true;
                            }
                            arrayList2.add(purchase);
                        } catch (JSONException e3) {
                            w = nk0Var.w(auf.f, 51, "Got an exception trying to decode the purchase!", e3);
                        }
                    }
                    if (z2) {
                        i2 = 9;
                        nk0Var.x(26, 9, yk0Var4);
                    } else {
                        i2 = 9;
                    }
                    str2 = d0.getString("INAPP_CONTINUATION_TOKEN");
                    grf.g("BillingClient", "Continuation token: ".concat(String.valueOf(str2)));
                    if (TextUtils.isEmpty(str2)) {
                        w = new m7b(auf.g, arrayList2, false, (byte) 21);
                        break;
                    }
                    exc2 = exc;
                    i3 = 1;
                }
                a = yk0Var4;
                if (a == auf.g) {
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
        ve9 ve9Var322 = (ve9) this.b;
        yk0 yk0Var322 = (yk0) w.c;
        if (arrayList != null) {
            ve9Var322.a(yk0Var322, arrayList);
        } else {
            bpf bpfVar3 = npf.b;
            ve9Var322.a(yk0Var322, wrf.e);
        }
        return exc;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Bundle c;
        rif rifVar;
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
                        rifVar = nk0Var.i;
                    }
                    if (rifVar == null) {
                        return grf.c(q28.r1, auf.h);
                    }
                    return ((gif) rifVar).a0(nk0Var.g.getPackageName(), str, str2);
                } catch (DeadObjectException e) {
                    yk0 yk0Var = auf.h;
                    String a = itf.a(e);
                    c = grf.c(5, yk0Var);
                    if (a != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a);
                    }
                    return c;
                } catch (Exception e2) {
                    yk0 yk0Var2 = auf.f;
                    String a2 = itf.a(e2);
                    c = grf.c(5, yk0Var2);
                    if (a2 != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                    }
                    return c;
                }
        }
    }

    public /* synthetic */ fff(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
