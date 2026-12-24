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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class nxd implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public nxd(qk0 qk0Var, yf9 yf9Var, String str) {
        this.a = (byte) 3;
        this.b = yf9Var;
        this.c = str;
        Objects.requireNonNull(qk0Var);
        this.d = qk0Var;
    }

    private final Object a() {
        z0e z0eVar;
        int readInt;
        String str;
        qk0 qk0Var = (qk0) this.b;
        my2 my2Var = (my2) this.c;
        ly2 ly2Var = (ly2) this.d;
        if (!qk0Var.n()) {
            bl0 bl0Var = hce.h;
            qk0Var.x(2, 4, bl0Var);
            my2Var.d(bl0Var);
            return null;
        }
        String str2 = ly2Var.a;
        try {
            o9e.g("BillingClient", "Consuming purchase with token: ".concat(str2));
            synchronized (qk0Var.a) {
                z0eVar = qk0Var.i;
            }
            if (z0eVar == null) {
                qk0Var.g(my2Var, str2, hce.h, j38.r1, "Service has been reset to null.", null);
                return null;
            }
            boolean z = qk0Var.n;
            Context context = qk0Var.g;
            if (z) {
                String packageName = context.getPackageName();
                boolean z2 = qk0Var.n;
                String str3 = qk0Var.c;
                String str4 = qk0Var.d;
                long longValue = qk0Var.A.longValue();
                Bundle bundle = new Bundle();
                if (z2) {
                    o9e.b(bundle, str3, str4, longValue);
                }
                Bundle Z = ((o0e) z0eVar).Z(packageName, str2, bundle);
                readInt = Z.getInt("RESPONSE_CODE");
                str = o9e.f("BillingClient", Z);
            } else {
                String packageName2 = context.getPackageName();
                o0e o0eVar = (o0e) z0eVar;
                Parcel X = o0eVar.X();
                X.writeInt(3);
                X.writeString(packageName2);
                X.writeString(str2);
                Parcel Y = o0eVar.Y(X, 5);
                readInt = Y.readInt();
                Y.recycle();
                str = "";
            }
            bl0 a = hce.a(readInt, str);
            if (readInt == 0) {
                o9e.g("BillingClient", "Successfully consumed purchase.");
                my2Var.d(a);
                return null;
            }
            qk0Var.g(my2Var, str2, a, 23, "Error consuming purchase with token. Response code: " + readInt, null);
            return null;
        } catch (DeadObjectException e) {
            qk0Var.g(my2Var, str2, hce.h, 29, "Error consuming purchase!", e);
            return null;
        } catch (Exception e2) {
            qk0Var.g(my2Var, str2, hce.f, 29, "Error consuming purchase!", e2);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x00ab, code lost:
    
        r0 = r1.s(hce.h, j38.r1, "Service has been reset to null.", r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object b() {
        lr lrVar;
        int i;
        z0e z0eVar;
        int i2;
        int i3;
        qk0 qk0Var = (qk0) this.b;
        wg0 wg0Var = (wg0) this.c;
        r39 r39Var = (r39) this.d;
        Exception exc = null;
        if (!qk0Var.n()) {
            bl0 bl0Var = hce.h;
            qk0Var.x(2, 7, bl0Var);
            j7e j7eVar = v7e.b;
            ((xk0) wg0Var.b).b(bl0Var, eae.e);
            return null;
        }
        if (!qk0Var.r) {
            o9e.h("BillingClient", "Querying product details is not supported.");
            bl0 bl0Var2 = hce.m;
            qk0Var.x(20, 7, bl0Var2);
            j7e j7eVar2 = v7e.b;
            ((xk0) wg0Var.b).b(bl0Var2, eae.e);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i4 = 0;
        String str = ((fi9) ((v7e) r39Var.b).get(0)).b;
        v7e v7eVar = (v7e) r39Var.b;
        int size = v7eVar.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                lrVar = new lr(0, "", arrayList, arrayList2);
                break;
            }
            int i6 = i5 + 20;
            ArrayList arrayList3 = new ArrayList(v7eVar.subList(i5, i6 > size ? size : i6));
            ArrayList<String> arrayList4 = new ArrayList<>();
            int size2 = arrayList3.size();
            for (int i7 = i4; i7 < size2; i7++) {
                arrayList4.add(((fi9) arrayList3.get(i7)).a);
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ITEM_ID_LIST", arrayList4);
            String str2 = qk0Var.c;
            bundle.putString("playBillingLibraryVersion", str2);
            try {
                synchronized (qk0Var.a) {
                    try {
                        z0eVar = qk0Var.i;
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
                if (z0eVar == null) {
                    break;
                }
                if (qk0Var.s) {
                    qk0Var.x.getClass();
                }
                qk0Var.g.getPackageName();
                qk0Var.g.getPackageName();
                qk0Var.g.getPackageName();
                qk0Var.g.getPackageName();
                i = 43;
                try {
                    Bundle e0 = ((o0e) z0eVar).e0(true != qk0Var.t ? 17 : 20, qk0Var.g.getPackageName(), str, bundle, o9e.d(str2, qk0Var.d, arrayList3, new oxd(), qk0Var.A.longValue()));
                    if (e0 == null) {
                        lrVar = qk0Var.s(hce.n, 44, "queryProductDetailsAsync got empty product details response.", null);
                        break;
                    }
                    if (e0.containsKey("DETAILS_LIST")) {
                        ArrayList<String> stringArrayList = e0.getStringArrayList("DETAILS_LIST");
                        if (stringArrayList == null) {
                            lrVar = qk0Var.s(hce.n, 46, "queryProductDetailsAsync got null response list", null);
                            break;
                        }
                        ArrayList arrayList5 = new ArrayList();
                        int size3 = stringArrayList.size();
                        int i8 = 0;
                        while (i8 < size3) {
                            try {
                                b69 b69Var = new b69(stringArrayList.get(i8));
                                o9e.g("BillingClient", "Got product details: ".concat(b69Var.toString()));
                                arrayList5.add(b69Var);
                                i8++;
                                v7eVar = v7eVar;
                            } catch (JSONException e) {
                                lrVar = qk0Var.s(hce.a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e);
                            }
                        }
                        v7e v7eVar2 = v7eVar;
                        ArrayList<String> stringArrayList2 = e0.getStringArrayList("UNFETCHED_PRODUCT_LIST");
                        try {
                            ArrayList arrayList6 = new ArrayList();
                            if (stringArrayList2 != null) {
                                int size4 = stringArrayList2.size();
                                int i9 = 0;
                                while (i9 < size4) {
                                    String str3 = stringArrayList2.get(i9);
                                    i9++;
                                    luc lucVar = new luc(str3);
                                    o9e.g("BillingClient", "Got unfetchedProduct: ".concat(lucVar.toString()));
                                    arrayList6.add(lucVar);
                                }
                            } else {
                                int size5 = arrayList3.size();
                                int i10 = 0;
                                while (i10 < size5) {
                                    Object obj = arrayList3.get(i10);
                                    i10++;
                                    fi9 fi9Var = (fi9) obj;
                                    int size6 = arrayList5.size();
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 >= size6) {
                                            i2 = size5;
                                            i3 = size;
                                            arrayList6.add(new luc(new JSONObject().put("productId", fi9Var.a).put(TeXSymbolParser.TYPE_ATTR, fi9Var.b).put("statusCode", 0).toString()));
                                            break;
                                        }
                                        Object obj2 = arrayList5.get(i11);
                                        i11++;
                                        b69 b69Var2 = (b69) obj2;
                                        i2 = size5;
                                        i3 = size;
                                        if (!fi9Var.a.equals(b69Var2.c) || !fi9Var.b.equals(b69Var2.d)) {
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
                            v7eVar = v7eVar2;
                            size = size;
                            exc = null;
                            i4 = 0;
                        } catch (JSONException e2) {
                            lrVar = qk0Var.s(hce.a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode UnfetchedProduct. \n Exception: ", e2);
                        }
                    } else {
                        int a = o9e.a("BillingClient", e0);
                        String f = o9e.f("BillingClient", e0);
                        lrVar = a != 0 ? qk0Var.s(hce.a(a, f), 23, dg9.m(a, "getSkuDetails() failed for queryProductDetailsAsync. Response code: "), null) : qk0Var.s(hce.a(6, f), 45, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.", null);
                    }
                } catch (DeadObjectException e3) {
                    e = e3;
                    lrVar = qk0Var.s(hce.h, i, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                    ((xk0) wg0Var.b).b(hce.a(lrVar.b, (String) lrVar.d), (ArrayList) lrVar.c);
                    return null;
                } catch (Exception e4) {
                    e = e4;
                    lrVar = qk0Var.s(hce.f, i, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                    ((xk0) wg0Var.b).b(hce.a(lrVar.b, (String) lrVar.d), (ArrayList) lrVar.c);
                    return null;
                }
            } catch (DeadObjectException e5) {
                e = e5;
                i = 43;
            } catch (Exception e6) {
                e = e6;
            }
        }
        ((xk0) wg0Var.b).b(hce.a(lrVar.b, (String) lrVar.d), (ArrayList) lrVar.c);
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x0092, code lost:
    
        r17 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0088, code lost:
    
        r0 = r2.w(hce.h, j38.r1, "Service has been reset to null", r3);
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
        s8b w;
        ArrayList arrayList;
        z0e z0eVar;
        bl0 a;
        int i;
        qk0 qk0Var = (qk0) this.d;
        Exception exc2 = null;
        int i2 = 9;
        if (!qk0Var.n()) {
            bl0 bl0Var = hce.h;
            qk0Var.x(2, 9, bl0Var);
            yf9 yf9Var = (yf9) this.b;
            j7e j7eVar = v7e.b;
            yf9Var.a(bl0Var, eae.e);
            return null;
        }
        String str = (String) this.c;
        if (TextUtils.isEmpty(str)) {
            o9e.h("BillingClient", "Please provide a valid product type.");
            bl0 bl0Var2 = hce.d;
            qk0Var.x(50, 9, bl0Var2);
            yf9 yf9Var2 = (yf9) this.b;
            j7e j7eVar2 = v7e.b;
            yf9Var2.a(bl0Var2, eae.e);
            return null;
        }
        o9e.g("BillingClient", "Querying owned items, item type: ".concat(str));
        ArrayList arrayList2 = new ArrayList();
        boolean z = qk0Var.n;
        qk0Var.x.getClass();
        qk0Var.x.getClass();
        long longValue = qk0Var.A.longValue();
        Bundle bundle = new Bundle();
        o9e.b(bundle, qk0Var.c, qk0Var.d, longValue);
        int i3 = 1;
        if (z) {
            bundle.putBoolean("enablePendingPurchases", true);
        }
        String str2 = null;
        while (true) {
            try {
                synchronized (qk0Var.a) {
                    try {
                        z0eVar = qk0Var.i;
                    } catch (Throwable th) {
                        th = th;
                        exc = exc2;
                        while (true) {
                            try {
                                try {
                                    throw th;
                                } catch (DeadObjectException e) {
                                    e = e;
                                    w = qk0Var.w(hce.h, 52, "Got exception trying to get purchases try to reconnect", e);
                                    arrayList = (ArrayList) w.b;
                                    yf9 yf9Var3 = (yf9) this.b;
                                    bl0 bl0Var3 = (bl0) w.c;
                                    if (arrayList != null) {
                                    }
                                    return exc;
                                } catch (Exception e2) {
                                    e = e2;
                                    w = qk0Var.w(hce.f, 52, "Got exception trying to get purchases try to reconnect", e);
                                    arrayList = (ArrayList) w.b;
                                    yf9 yf9Var32 = (yf9) this.b;
                                    bl0 bl0Var32 = (bl0) w.c;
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
                if (z0eVar == null) {
                    break;
                }
                Bundle d0 = qk0Var.n ? ((o0e) z0eVar).d0(qk0Var.w ? 26 : qk0Var.v ? 24 : qk0Var.s ? 19 : i2, qk0Var.g.getPackageName(), str, str2, bundle) : ((o0e) z0eVar).c0(qk0Var.g.getPackageName(), str, str2);
                bl0 bl0Var4 = hce.f;
                if (d0 == null) {
                    o9e.h("BillingClient", "getPurchase() got null owned items list");
                    i = 54;
                } else {
                    int a2 = o9e.a("BillingClient", d0);
                    String f = o9e.f("BillingClient", d0);
                    g1 a3 = bl0.a();
                    a3.a = a2;
                    a3.c = f;
                    a = a3.a();
                    if (a2 != 0) {
                        o9e.h("BillingClient", "getPurchase() failed. Response code: " + a2);
                        i = 23;
                    } else if (d0.containsKey("INAPP_PURCHASE_ITEM_LIST") && d0.containsKey("INAPP_PURCHASE_DATA_LIST") && d0.containsKey("INAPP_DATA_SIGNATURE_LIST")) {
                        ArrayList<String> stringArrayList = d0.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                        ArrayList<String> stringArrayList2 = d0.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                        ArrayList<String> stringArrayList3 = d0.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                        if (stringArrayList == null) {
                            o9e.h("BillingClient", "Bundle returned from getPurchase() contains null SKUs list.");
                            i = 56;
                        } else if (stringArrayList2 == null) {
                            o9e.h("BillingClient", "Bundle returned from getPurchase() contains null purchases list.");
                            i = 57;
                        } else if (stringArrayList3 == null) {
                            o9e.h("BillingClient", "Bundle returned from getPurchase() contains null signatures list.");
                            i = 58;
                        } else {
                            a = hce.g;
                            i = i3;
                        }
                    } else {
                        o9e.h("BillingClient", "Bundle returned from getPurchase() doesn't contain required fields.");
                        i = 55;
                    }
                    if (a == hce.g) {
                        w = qk0Var.w(a, i, "Purchase bundle invalid", exc2);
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
                        o9e.g("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList4.get(i4))));
                        try {
                            Purchase purchase = new Purchase(str3, str4);
                            if (TextUtils.isEmpty(purchase.b())) {
                                o9e.h("BillingClient", "BUG: empty/null token!");
                                z2 = true;
                            }
                            arrayList2.add(purchase);
                        } catch (JSONException e3) {
                            w = qk0Var.w(hce.f, 51, "Got an exception trying to decode the purchase!", e3);
                        }
                    }
                    if (z2) {
                        i2 = 9;
                        qk0Var.x(26, 9, bl0Var4);
                    } else {
                        i2 = 9;
                    }
                    str2 = d0.getString("INAPP_CONTINUATION_TOKEN");
                    o9e.g("BillingClient", "Continuation token: ".concat(String.valueOf(str2)));
                    if (TextUtils.isEmpty(str2)) {
                        w = new s8b(hce.g, arrayList2, false, (byte) 21);
                        break;
                    }
                    exc2 = exc;
                    i3 = 1;
                }
                a = bl0Var4;
                if (a == hce.g) {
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
        yf9 yf9Var322 = (yf9) this.b;
        bl0 bl0Var322 = (bl0) w.c;
        if (arrayList != null) {
            yf9Var322.a(bl0Var322, arrayList);
        } else {
            j7e j7eVar3 = v7e.b;
            yf9Var322.a(bl0Var322, eae.e);
        }
        return exc;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Bundle c;
        z0e z0eVar;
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
                qk0 qk0Var = (qk0) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                try {
                    synchronized (qk0Var.a) {
                        z0eVar = qk0Var.i;
                    }
                    if (z0eVar == null) {
                        return o9e.c(j38.r1, hce.h);
                    }
                    return ((o0e) z0eVar).a0(qk0Var.g.getPackageName(), str, str2);
                } catch (DeadObjectException e) {
                    bl0 bl0Var = hce.h;
                    String a = pbe.a(e);
                    c = o9e.c(5, bl0Var);
                    if (a != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a);
                    }
                    return c;
                } catch (Exception e2) {
                    bl0 bl0Var2 = hce.f;
                    String a2 = pbe.a(e2);
                    c = o9e.c(5, bl0Var2);
                    if (a2 != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                    }
                    return c;
                }
        }
    }

    public /* synthetic */ nxd(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
