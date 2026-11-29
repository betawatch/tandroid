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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class qcd implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public qcd(vi0 vi0Var, v09 v09Var, String str) {
        this.a = (byte) 3;
        this.b = v09Var;
        this.c = str;
        Objects.requireNonNull(vi0Var);
        this.d = vi0Var;
    }

    private final Object a() {
        ggd ggdVar;
        int readInt;
        String str;
        vi0 vi0Var = (vi0) this.b;
        su2 su2Var = (su2) this.c;
        ru2 ru2Var = (ru2) this.d;
        if (!vi0Var.n()) {
            gj0 gj0Var = qrd.h;
            vi0Var.x(2, 4, gj0Var);
            su2Var.d(gj0Var);
            return null;
        }
        String str2 = ru2Var.a;
        try {
            xod.g("BillingClient", "Consuming purchase with token: ".concat(str2));
            synchronized (vi0Var.a) {
                ggdVar = vi0Var.i;
            }
            if (ggdVar == null) {
                vi0Var.g(su2Var, str2, qrd.h, op7.r1, "Service has been reset to null.", null);
                return null;
            }
            boolean z = vi0Var.n;
            Context context = vi0Var.g;
            if (z) {
                String packageName = context.getPackageName();
                boolean z2 = vi0Var.n;
                String str3 = vi0Var.c;
                String str4 = vi0Var.d;
                long longValue = vi0Var.A.longValue();
                Bundle bundle = new Bundle();
                if (z2) {
                    xod.b(bundle, str3, str4, longValue);
                }
                Bundle Z = ((vfd) ggdVar).Z(packageName, str2, bundle);
                readInt = Z.getInt("RESPONSE_CODE");
                str = xod.f("BillingClient", Z);
            } else {
                String packageName2 = context.getPackageName();
                vfd vfdVar = (vfd) ggdVar;
                Parcel X = vfdVar.X();
                X.writeInt(3);
                X.writeString(packageName2);
                X.writeString(str2);
                Parcel Y = vfdVar.Y(X, 5);
                readInt = Y.readInt();
                Y.recycle();
                str = "";
            }
            gj0 a = qrd.a(readInt, str);
            if (readInt == 0) {
                xod.g("BillingClient", "Successfully consumed purchase.");
                su2Var.d(a);
                return null;
            }
            vi0Var.g(su2Var, str2, a, 23, "Error consuming purchase with token. Response code: " + readInt, null);
            return null;
        } catch (DeadObjectException e) {
            vi0Var.g(su2Var, str2, qrd.h, 29, "Error consuming purchase!", e);
            return null;
        } catch (Exception e2) {
            vi0Var.g(su2Var, str2, qrd.f, 29, "Error consuming purchase!", e2);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x00ab, code lost:
    
        r0 = r1.s(qrd.h, op7.r1, "Service has been reset to null.", r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object b() {
        kq kqVar;
        int i;
        ggd ggdVar;
        int i2;
        int i3;
        vi0 vi0Var = (vi0) this.b;
        zg0 zg0Var = (zg0) this.c;
        e29 e29Var = (e29) this.d;
        Exception exc = null;
        if (!vi0Var.n()) {
            gj0 gj0Var = qrd.h;
            vi0Var.x(2, 7, gj0Var);
            smd smdVar = end.b;
            ((cj0) zg0Var.b).b(gj0Var, npd.e);
            return null;
        }
        if (!vi0Var.r) {
            xod.h("BillingClient", "Querying product details is not supported.");
            gj0 gj0Var2 = qrd.m;
            vi0Var.x(20, 7, gj0Var2);
            smd smdVar2 = end.b;
            ((cj0) zg0Var.b).b(gj0Var2, npd.e);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i4 = 0;
        String str = ((a39) ((end) e29Var.b).get(0)).b;
        end endVar = (end) e29Var.b;
        int size = endVar.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                kqVar = new kq(0, "", arrayList, arrayList2);
                break;
            }
            int i6 = i5 + 20;
            ArrayList arrayList3 = new ArrayList(endVar.subList(i5, i6 > size ? size : i6));
            ArrayList<String> arrayList4 = new ArrayList<>();
            int size2 = arrayList3.size();
            for (int i7 = i4; i7 < size2; i7++) {
                arrayList4.add(((a39) arrayList3.get(i7)).a);
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ITEM_ID_LIST", arrayList4);
            String str2 = vi0Var.c;
            bundle.putString("playBillingLibraryVersion", str2);
            try {
                synchronized (vi0Var.a) {
                    try {
                        ggdVar = vi0Var.i;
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
                if (ggdVar == null) {
                    break;
                }
                if (vi0Var.s) {
                    vi0Var.x.getClass();
                }
                vi0Var.g.getPackageName();
                vi0Var.g.getPackageName();
                vi0Var.g.getPackageName();
                vi0Var.g.getPackageName();
                i = 43;
                try {
                    Bundle e0 = ((vfd) ggdVar).e0(true != vi0Var.t ? 17 : 20, vi0Var.g.getPackageName(), str, bundle, xod.d(str2, vi0Var.d, arrayList3, new rcd(), vi0Var.A.longValue()));
                    if (e0 == null) {
                        kqVar = vi0Var.s(qrd.n, 44, "queryProductDetailsAsync got empty product details response.", null);
                        break;
                    }
                    if (e0.containsKey("DETAILS_LIST")) {
                        ArrayList<String> stringArrayList = e0.getStringArrayList("DETAILS_LIST");
                        if (stringArrayList == null) {
                            kqVar = vi0Var.s(qrd.n, 46, "queryProductDetailsAsync got null response list", null);
                            break;
                        }
                        ArrayList arrayList5 = new ArrayList();
                        int size3 = stringArrayList.size();
                        int i8 = 0;
                        while (i8 < size3) {
                            try {
                                kr8 kr8Var = new kr8(stringArrayList.get(i8));
                                xod.g("BillingClient", "Got product details: ".concat(kr8Var.toString()));
                                arrayList5.add(kr8Var);
                                i8++;
                                endVar = endVar;
                            } catch (JSONException e) {
                                kqVar = vi0Var.s(qrd.a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e);
                            }
                        }
                        end endVar2 = endVar;
                        ArrayList<String> stringArrayList2 = e0.getStringArrayList("UNFETCHED_PRODUCT_LIST");
                        try {
                            ArrayList arrayList6 = new ArrayList();
                            if (stringArrayList2 != null) {
                                int size4 = stringArrayList2.size();
                                int i9 = 0;
                                while (i9 < size4) {
                                    String str3 = stringArrayList2.get(i9);
                                    i9++;
                                    gcc gccVar = new gcc(str3);
                                    xod.g("BillingClient", "Got unfetchedProduct: ".concat(gccVar.toString()));
                                    arrayList6.add(gccVar);
                                }
                            } else {
                                int size5 = arrayList3.size();
                                int i10 = 0;
                                while (i10 < size5) {
                                    Object obj = arrayList3.get(i10);
                                    i10++;
                                    a39 a39Var = (a39) obj;
                                    int size6 = arrayList5.size();
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 >= size6) {
                                            i2 = size5;
                                            i3 = size;
                                            arrayList6.add(new gcc(new JSONObject().put("productId", a39Var.a).put(TeXSymbolParser.TYPE_ATTR, a39Var.b).put("statusCode", 0).toString()));
                                            break;
                                        }
                                        Object obj2 = arrayList5.get(i11);
                                        i11++;
                                        kr8 kr8Var2 = (kr8) obj2;
                                        i2 = size5;
                                        i3 = size;
                                        if (!a39Var.a.equals(kr8Var2.c) || !a39Var.b.equals(kr8Var2.d)) {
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
                            endVar = endVar2;
                            size = size;
                            exc = null;
                            i4 = 0;
                        } catch (JSONException e2) {
                            kqVar = vi0Var.s(qrd.a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode UnfetchedProduct. \n Exception: ", e2);
                        }
                    } else {
                        int a = xod.a("BillingClient", e0);
                        String f = xod.f("BillingClient", e0);
                        kqVar = a != 0 ? vi0Var.s(qrd.a(a, f), 23, mk9.k(a, "getSkuDetails() failed for queryProductDetailsAsync. Response code: "), null) : vi0Var.s(qrd.a(6, f), 45, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.", null);
                    }
                } catch (DeadObjectException e3) {
                    e = e3;
                    kqVar = vi0Var.s(qrd.h, i, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                    ((cj0) zg0Var.b).b(qrd.a(kqVar.b, (String) kqVar.d), (ArrayList) kqVar.c);
                    return null;
                } catch (Exception e4) {
                    e = e4;
                    kqVar = vi0Var.s(qrd.f, i, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                    ((cj0) zg0Var.b).b(qrd.a(kqVar.b, (String) kqVar.d), (ArrayList) kqVar.c);
                    return null;
                }
            } catch (DeadObjectException e5) {
                e = e5;
                i = 43;
            } catch (Exception e6) {
                e = e6;
            }
        }
        ((cj0) zg0Var.b).b(qrd.a(kqVar.b, (String) kqVar.d), (ArrayList) kqVar.c);
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x0088, code lost:
    
        r0 = r2.w(qrd.h, op7.r1, "Service has been reset to null", r3);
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
        nmb w;
        ArrayList arrayList;
        ggd ggdVar;
        Bundle d0;
        gj0 a;
        int i;
        vi0 vi0Var = (vi0) this.d;
        Exception exc2 = null;
        int i2 = 9;
        if (!vi0Var.n()) {
            gj0 gj0Var = qrd.h;
            vi0Var.x(2, 9, gj0Var);
            v09 v09Var = (v09) this.b;
            smd smdVar = end.b;
            v09Var.a(gj0Var, npd.e);
            return null;
        }
        String str = (String) this.c;
        if (TextUtils.isEmpty(str)) {
            xod.h("BillingClient", "Please provide a valid product type.");
            gj0 gj0Var2 = qrd.d;
            vi0Var.x(50, 9, gj0Var2);
            v09 v09Var2 = (v09) this.b;
            smd smdVar2 = end.b;
            v09Var2.a(gj0Var2, npd.e);
            return null;
        }
        xod.g("BillingClient", "Querying owned items, item type: ".concat(str));
        ArrayList arrayList2 = new ArrayList();
        boolean z = vi0Var.n;
        vi0Var.x.getClass();
        vi0Var.x.getClass();
        long longValue = vi0Var.A.longValue();
        Bundle bundle = new Bundle();
        xod.b(bundle, vi0Var.c, vi0Var.d, longValue);
        int i3 = 1;
        if (z) {
            bundle.putBoolean("enablePendingPurchases", true);
        }
        String str2 = null;
        while (true) {
            try {
                synchronized (vi0Var.a) {
                    try {
                        ggdVar = vi0Var.i;
                    } catch (Throwable th) {
                        th = th;
                        exc = exc2;
                        while (true) {
                            try {
                                try {
                                    throw th;
                                } catch (DeadObjectException e) {
                                    e = e;
                                    w = vi0Var.w(qrd.h, 52, "Got exception trying to get purchases try to reconnect", e);
                                    arrayList = (ArrayList) w.b;
                                    v09 v09Var3 = (v09) this.b;
                                    gj0 gj0Var3 = (gj0) w.c;
                                    if (arrayList != null) {
                                    }
                                    return exc;
                                } catch (Exception e2) {
                                    e = e2;
                                    w = vi0Var.w(qrd.f, 52, "Got exception trying to get purchases try to reconnect", e);
                                    arrayList = (ArrayList) w.b;
                                    v09 v09Var32 = (v09) this.b;
                                    gj0 gj0Var32 = (gj0) w.c;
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
                if (ggdVar == null) {
                    break;
                }
                if (vi0Var.n) {
                    d0 = ((vfd) ggdVar).d0(vi0Var.w ? 26 : vi0Var.v ? 24 : vi0Var.s ? 19 : i2, vi0Var.g.getPackageName(), str, str2, bundle);
                } else {
                    d0 = ((vfd) ggdVar).c0(vi0Var.g.getPackageName(), str, str2);
                }
                gj0 gj0Var4 = qrd.f;
                if (d0 == null) {
                    xod.h("BillingClient", "getPurchase() got null owned items list");
                    i = 54;
                } else {
                    int a2 = xod.a("BillingClient", d0);
                    String f = xod.f("BillingClient", d0);
                    h1 a3 = gj0.a();
                    a3.a = a2;
                    a3.c = f;
                    a = a3.a();
                    if (a2 != 0) {
                        xod.h("BillingClient", "getPurchase() failed. Response code: " + a2);
                        i = 23;
                    } else if (d0.containsKey("INAPP_PURCHASE_ITEM_LIST") && d0.containsKey("INAPP_PURCHASE_DATA_LIST") && d0.containsKey("INAPP_DATA_SIGNATURE_LIST")) {
                        ArrayList<String> stringArrayList = d0.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                        ArrayList<String> stringArrayList2 = d0.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                        ArrayList<String> stringArrayList3 = d0.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                        if (stringArrayList == null) {
                            xod.h("BillingClient", "Bundle returned from getPurchase() contains null SKUs list.");
                            i = 56;
                        } else if (stringArrayList2 == null) {
                            xod.h("BillingClient", "Bundle returned from getPurchase() contains null purchases list.");
                            i = 57;
                        } else if (stringArrayList3 == null) {
                            xod.h("BillingClient", "Bundle returned from getPurchase() contains null signatures list.");
                            i = 58;
                        } else {
                            a = qrd.g;
                            i = i3;
                        }
                    } else {
                        xod.h("BillingClient", "Bundle returned from getPurchase() doesn't contain required fields.");
                        i = 55;
                    }
                    if (a == qrd.g) {
                        w = vi0Var.w(a, i, "Purchase bundle invalid", exc2);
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
                        xod.g("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList4.get(i4))));
                        try {
                            Purchase purchase = new Purchase(str3, str4);
                            if (TextUtils.isEmpty(purchase.b())) {
                                xod.h("BillingClient", "BUG: empty/null token!");
                                z2 = true;
                            }
                            arrayList2.add(purchase);
                            i4++;
                            stringArrayList4 = arrayList3;
                        } catch (JSONException e3) {
                            w = vi0Var.w(qrd.f, 51, "Got an exception trying to decode the purchase!", e3);
                        }
                    }
                    if (z2) {
                        i2 = 9;
                        vi0Var.x(26, 9, gj0Var4);
                    } else {
                        i2 = 9;
                    }
                    str2 = d0.getString("INAPP_CONTINUATION_TOKEN");
                    xod.g("BillingClient", "Continuation token: ".concat(String.valueOf(str2)));
                    if (TextUtils.isEmpty(str2)) {
                        w = new nmb(qrd.g, arrayList2, (byte) 16);
                        break;
                    }
                    exc2 = exc;
                    i3 = 1;
                }
                a = gj0Var4;
                if (a == qrd.g) {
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
        arrayList = (ArrayList) w.b;
        v09 v09Var322 = (v09) this.b;
        gj0 gj0Var322 = (gj0) w.c;
        if (arrayList != null) {
            v09Var322.a(gj0Var322, arrayList);
        } else {
            smd smdVar3 = end.b;
            v09Var322.a(gj0Var322, npd.e);
        }
        return exc;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Bundle c;
        ggd ggdVar;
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
                vi0 vi0Var = (vi0) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                try {
                    synchronized (vi0Var.a) {
                        ggdVar = vi0Var.i;
                    }
                    if (ggdVar == null) {
                        return xod.c(op7.r1, qrd.h);
                    }
                    return ((vfd) ggdVar).a0(vi0Var.g.getPackageName(), str, str2);
                } catch (DeadObjectException e) {
                    gj0 gj0Var = qrd.h;
                    String a = yqd.a(e);
                    c = xod.c(5, gj0Var);
                    if (a != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a);
                    }
                    return c;
                } catch (Exception e2) {
                    gj0 gj0Var2 = qrd.f;
                    String a2 = yqd.a(e2);
                    c = xod.c(5, gj0Var2);
                    if (a2 != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                    }
                    return c;
                }
        }
    }

    public /* synthetic */ qcd(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
