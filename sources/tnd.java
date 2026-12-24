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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class tnd implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public tnd(ej0 ej0Var, i99 i99Var, String str) {
        this.a = (byte) 3;
        this.b = i99Var;
        this.c = str;
        Objects.requireNonNull(ej0Var);
        this.d = ej0Var;
    }

    private final Object a() {
        jrd jrdVar;
        int readInt;
        String str;
        ej0 ej0Var = (ej0) this.b;
        bw2 bw2Var = (bw2) this.c;
        aw2 aw2Var = (aw2) this.d;
        if (!ej0Var.n()) {
            pj0 pj0Var = w2e.h;
            ej0Var.x(2, 4, pj0Var);
            bw2Var.d(pj0Var);
            return null;
        }
        String str2 = aw2Var.a;
        try {
            d0e.g("BillingClient", "Consuming purchase with token: ".concat(str2));
            synchronized (ej0Var.a) {
                jrdVar = ej0Var.i;
            }
            if (jrdVar == null) {
                ej0Var.g(bw2Var, str2, w2e.h, xw7.r1, "Service has been reset to null.", null);
                return null;
            }
            boolean z = ej0Var.n;
            Context context = ej0Var.g;
            if (z) {
                String packageName = context.getPackageName();
                boolean z2 = ej0Var.n;
                String str3 = ej0Var.c;
                String str4 = ej0Var.d;
                long longValue = ej0Var.A.longValue();
                Bundle bundle = new Bundle();
                if (z2) {
                    d0e.b(bundle, str3, str4, longValue);
                }
                Bundle Z = ((yqd) jrdVar).Z(packageName, str2, bundle);
                readInt = Z.getInt("RESPONSE_CODE");
                str = d0e.f("BillingClient", Z);
            } else {
                String packageName2 = context.getPackageName();
                yqd yqdVar = (yqd) jrdVar;
                Parcel X = yqdVar.X();
                X.writeInt(3);
                X.writeString(packageName2);
                X.writeString(str2);
                Parcel Y = yqdVar.Y(X, 5);
                readInt = Y.readInt();
                Y.recycle();
                str = "";
            }
            pj0 a = w2e.a(readInt, str);
            if (readInt == 0) {
                d0e.g("BillingClient", "Successfully consumed purchase.");
                bw2Var.d(a);
                return null;
            }
            ej0Var.g(bw2Var, str2, a, 23, "Error consuming purchase with token. Response code: " + readInt, null);
            return null;
        } catch (DeadObjectException e) {
            ej0Var.g(bw2Var, str2, w2e.h, 29, "Error consuming purchase!", e);
            return null;
        } catch (Exception e2) {
            ej0Var.g(bw2Var, str2, w2e.f, 29, "Error consuming purchase!", e2);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x00ab, code lost:
    
        r0 = r1.s(w2e.h, xw7.r1, "Service has been reset to null.", r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object b() {
        kq kqVar;
        int i;
        jrd jrdVar;
        int i2;
        int i3;
        ej0 ej0Var = (ej0) this.b;
        mh0 mh0Var = (mh0) this.c;
        en4 en4Var = (en4) this.d;
        Exception exc = null;
        if (!ej0Var.n()) {
            pj0 pj0Var = w2e.h;
            ej0Var.x(2, 7, pj0Var);
            xxd xxdVar = jyd.b;
            ((lj0) mh0Var.b).b(pj0Var, t0e.e);
            return null;
        }
        if (!ej0Var.r) {
            d0e.h("BillingClient", "Querying product details is not supported.");
            pj0 pj0Var2 = w2e.m;
            ej0Var.x(20, 7, pj0Var2);
            xxd xxdVar2 = jyd.b;
            ((lj0) mh0Var.b).b(pj0Var2, t0e.e);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i4 = 0;
        String str = ((lb9) ((jyd) en4Var.b).get(0)).b;
        jyd jydVar = (jyd) en4Var.b;
        int size = jydVar.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                kqVar = new kq(0, "", arrayList, arrayList2);
                break;
            }
            int i6 = i5 + 20;
            ArrayList arrayList3 = new ArrayList(jydVar.subList(i5, i6 > size ? size : i6));
            ArrayList<String> arrayList4 = new ArrayList<>();
            int size2 = arrayList3.size();
            for (int i7 = i4; i7 < size2; i7++) {
                arrayList4.add(((lb9) arrayList3.get(i7)).a);
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ITEM_ID_LIST", arrayList4);
            String str2 = ej0Var.c;
            bundle.putString("playBillingLibraryVersion", str2);
            try {
                synchronized (ej0Var.a) {
                    try {
                        jrdVar = ej0Var.i;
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
                if (jrdVar == null) {
                    break;
                }
                if (ej0Var.s) {
                    ej0Var.x.getClass();
                }
                ej0Var.g.getPackageName();
                ej0Var.g.getPackageName();
                ej0Var.g.getPackageName();
                ej0Var.g.getPackageName();
                i = 43;
                try {
                    Bundle e0 = ((yqd) jrdVar).e0(true != ej0Var.t ? 17 : 20, ej0Var.g.getPackageName(), str, bundle, d0e.d(str2, ej0Var.d, arrayList3, new und(), ej0Var.A.longValue()));
                    if (e0 == null) {
                        kqVar = ej0Var.s(w2e.n, 44, "queryProductDetailsAsync got empty product details response.", null);
                        break;
                    }
                    if (e0.containsKey("DETAILS_LIST")) {
                        ArrayList<String> stringArrayList = e0.getStringArrayList("DETAILS_LIST");
                        if (stringArrayList == null) {
                            kqVar = ej0Var.s(w2e.n, 46, "queryProductDetailsAsync got null response list", null);
                            break;
                        }
                        ArrayList arrayList5 = new ArrayList();
                        int size3 = stringArrayList.size();
                        int i8 = 0;
                        while (i8 < size3) {
                            try {
                                jz8 jz8Var = new jz8(stringArrayList.get(i8));
                                d0e.g("BillingClient", "Got product details: ".concat(jz8Var.toString()));
                                arrayList5.add(jz8Var);
                                i8++;
                                jydVar = jydVar;
                            } catch (JSONException e) {
                                kqVar = ej0Var.s(w2e.a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e);
                            }
                        }
                        jyd jydVar2 = jydVar;
                        ArrayList<String> stringArrayList2 = e0.getStringArrayList("UNFETCHED_PRODUCT_LIST");
                        try {
                            ArrayList arrayList6 = new ArrayList();
                            if (stringArrayList2 != null) {
                                int size4 = stringArrayList2.size();
                                int i9 = 0;
                                while (i9 < size4) {
                                    String str3 = stringArrayList2.get(i9);
                                    i9++;
                                    cmc cmcVar = new cmc(str3);
                                    d0e.g("BillingClient", "Got unfetchedProduct: ".concat(cmcVar.toString()));
                                    arrayList6.add(cmcVar);
                                }
                            } else {
                                int size5 = arrayList3.size();
                                int i10 = 0;
                                while (i10 < size5) {
                                    Object obj = arrayList3.get(i10);
                                    i10++;
                                    lb9 lb9Var = (lb9) obj;
                                    int size6 = arrayList5.size();
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 >= size6) {
                                            i2 = size5;
                                            i3 = size;
                                            arrayList6.add(new cmc(new JSONObject().put("productId", lb9Var.a).put(TeXSymbolParser.TYPE_ATTR, lb9Var.b).put("statusCode", 0).toString()));
                                            break;
                                        }
                                        Object obj2 = arrayList5.get(i11);
                                        i11++;
                                        jz8 jz8Var2 = (jz8) obj2;
                                        i2 = size5;
                                        i3 = size;
                                        if (!lb9Var.a.equals(jz8Var2.c) || !lb9Var.b.equals(jz8Var2.d)) {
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
                            jydVar = jydVar2;
                            size = size;
                            exc = null;
                            i4 = 0;
                        } catch (JSONException e2) {
                            kqVar = ej0Var.s(w2e.a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode UnfetchedProduct. \n Exception: ", e2);
                        }
                    } else {
                        int a = d0e.a("BillingClient", e0);
                        String f = d0e.f("BillingClient", e0);
                        kqVar = a != 0 ? ej0Var.s(w2e.a(a, f), 23, nu9.k(a, "getSkuDetails() failed for queryProductDetailsAsync. Response code: "), null) : ej0Var.s(w2e.a(6, f), 45, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.", null);
                    }
                } catch (DeadObjectException e3) {
                    e = e3;
                    kqVar = ej0Var.s(w2e.h, i, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                    ((lj0) mh0Var.b).b(w2e.a(kqVar.b, (String) kqVar.d), (ArrayList) kqVar.c);
                    return null;
                } catch (Exception e4) {
                    e = e4;
                    kqVar = ej0Var.s(w2e.f, i, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                    ((lj0) mh0Var.b).b(w2e.a(kqVar.b, (String) kqVar.d), (ArrayList) kqVar.c);
                    return null;
                }
            } catch (DeadObjectException e5) {
                e = e5;
                i = 43;
            } catch (Exception e6) {
                e = e6;
            }
        }
        ((lj0) mh0Var.b).b(w2e.a(kqVar.b, (String) kqVar.d), (ArrayList) kqVar.c);
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x0088, code lost:
    
        r0 = r2.w(w2e.h, xw7.r1, "Service has been reset to null", r3);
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
        zob w;
        ArrayList arrayList;
        jrd jrdVar;
        Bundle d0;
        pj0 a;
        int i;
        ej0 ej0Var = (ej0) this.d;
        Exception exc2 = null;
        int i2 = 9;
        if (!ej0Var.n()) {
            pj0 pj0Var = w2e.h;
            ej0Var.x(2, 9, pj0Var);
            i99 i99Var = (i99) this.b;
            xxd xxdVar = jyd.b;
            i99Var.a(pj0Var, t0e.e);
            return null;
        }
        String str = (String) this.c;
        if (TextUtils.isEmpty(str)) {
            d0e.h("BillingClient", "Please provide a valid product type.");
            pj0 pj0Var2 = w2e.d;
            ej0Var.x(50, 9, pj0Var2);
            i99 i99Var2 = (i99) this.b;
            xxd xxdVar2 = jyd.b;
            i99Var2.a(pj0Var2, t0e.e);
            return null;
        }
        d0e.g("BillingClient", "Querying owned items, item type: ".concat(str));
        ArrayList arrayList2 = new ArrayList();
        boolean z = ej0Var.n;
        ej0Var.x.getClass();
        ej0Var.x.getClass();
        long longValue = ej0Var.A.longValue();
        Bundle bundle = new Bundle();
        d0e.b(bundle, ej0Var.c, ej0Var.d, longValue);
        int i3 = 1;
        if (z) {
            bundle.putBoolean("enablePendingPurchases", true);
        }
        String str2 = null;
        while (true) {
            try {
                synchronized (ej0Var.a) {
                    try {
                        jrdVar = ej0Var.i;
                    } catch (Throwable th) {
                        th = th;
                        exc = exc2;
                        while (true) {
                            try {
                                try {
                                    throw th;
                                } catch (DeadObjectException e) {
                                    e = e;
                                    w = ej0Var.w(w2e.h, 52, "Got exception trying to get purchases try to reconnect", e);
                                    arrayList = (ArrayList) w.b;
                                    i99 i99Var3 = (i99) this.b;
                                    pj0 pj0Var3 = (pj0) w.c;
                                    if (arrayList != null) {
                                    }
                                    return exc;
                                } catch (Exception e2) {
                                    e = e2;
                                    w = ej0Var.w(w2e.f, 52, "Got exception trying to get purchases try to reconnect", e);
                                    arrayList = (ArrayList) w.b;
                                    i99 i99Var32 = (i99) this.b;
                                    pj0 pj0Var32 = (pj0) w.c;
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
                if (jrdVar == null) {
                    break;
                }
                if (ej0Var.n) {
                    d0 = ((yqd) jrdVar).d0(ej0Var.w ? 26 : ej0Var.v ? 24 : ej0Var.s ? 19 : i2, ej0Var.g.getPackageName(), str, str2, bundle);
                } else {
                    d0 = ((yqd) jrdVar).c0(ej0Var.g.getPackageName(), str, str2);
                }
                pj0 pj0Var4 = w2e.f;
                if (d0 == null) {
                    d0e.h("BillingClient", "getPurchase() got null owned items list");
                    i = 54;
                } else {
                    int a2 = d0e.a("BillingClient", d0);
                    String f = d0e.f("BillingClient", d0);
                    h1 a3 = pj0.a();
                    a3.a = a2;
                    a3.c = f;
                    a = a3.a();
                    if (a2 != 0) {
                        d0e.h("BillingClient", "getPurchase() failed. Response code: " + a2);
                        i = 23;
                    } else if (d0.containsKey("INAPP_PURCHASE_ITEM_LIST") && d0.containsKey("INAPP_PURCHASE_DATA_LIST") && d0.containsKey("INAPP_DATA_SIGNATURE_LIST")) {
                        ArrayList<String> stringArrayList = d0.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                        ArrayList<String> stringArrayList2 = d0.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                        ArrayList<String> stringArrayList3 = d0.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                        if (stringArrayList == null) {
                            d0e.h("BillingClient", "Bundle returned from getPurchase() contains null SKUs list.");
                            i = 56;
                        } else if (stringArrayList2 == null) {
                            d0e.h("BillingClient", "Bundle returned from getPurchase() contains null purchases list.");
                            i = 57;
                        } else if (stringArrayList3 == null) {
                            d0e.h("BillingClient", "Bundle returned from getPurchase() contains null signatures list.");
                            i = 58;
                        } else {
                            a = w2e.g;
                            i = i3;
                        }
                    } else {
                        d0e.h("BillingClient", "Bundle returned from getPurchase() doesn't contain required fields.");
                        i = 55;
                    }
                    if (a == w2e.g) {
                        w = ej0Var.w(a, i, "Purchase bundle invalid", exc2);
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
                        d0e.g("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList4.get(i4))));
                        try {
                            Purchase purchase = new Purchase(str3, str4);
                            if (TextUtils.isEmpty(purchase.b())) {
                                d0e.h("BillingClient", "BUG: empty/null token!");
                                z2 = true;
                            }
                            arrayList2.add(purchase);
                            i4++;
                            stringArrayList4 = arrayList3;
                        } catch (JSONException e3) {
                            w = ej0Var.w(w2e.f, 51, "Got an exception trying to decode the purchase!", e3);
                        }
                    }
                    if (z2) {
                        i2 = 9;
                        ej0Var.x(26, 9, pj0Var4);
                    } else {
                        i2 = 9;
                    }
                    str2 = d0.getString("INAPP_CONTINUATION_TOKEN");
                    d0e.g("BillingClient", "Continuation token: ".concat(String.valueOf(str2)));
                    if (TextUtils.isEmpty(str2)) {
                        w = new zob(w2e.g, arrayList2, (byte) 18);
                        break;
                    }
                    exc2 = exc;
                    i3 = 1;
                }
                a = pj0Var4;
                if (a == w2e.g) {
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
        i99 i99Var322 = (i99) this.b;
        pj0 pj0Var322 = (pj0) w.c;
        if (arrayList != null) {
            i99Var322.a(pj0Var322, arrayList);
        } else {
            xxd xxdVar3 = jyd.b;
            i99Var322.a(pj0Var322, t0e.e);
        }
        return exc;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Bundle c;
        jrd jrdVar;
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
                ej0 ej0Var = (ej0) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                try {
                    synchronized (ej0Var.a) {
                        jrdVar = ej0Var.i;
                    }
                    if (jrdVar == null) {
                        return d0e.c(xw7.r1, w2e.h);
                    }
                    return ((yqd) jrdVar).a0(ej0Var.g.getPackageName(), str, str2);
                } catch (DeadObjectException e) {
                    pj0 pj0Var = w2e.h;
                    String a = e2e.a(e);
                    c = d0e.c(5, pj0Var);
                    if (a != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a);
                    }
                    return c;
                } catch (Exception e2) {
                    pj0 pj0Var2 = w2e.f;
                    String a2 = e2e.a(e2);
                    c = d0e.c(5, pj0Var2);
                    if (a2 != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                    }
                    return c;
                }
        }
    }

    public /* synthetic */ tnd(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
