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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class lig implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public lig(oj0 oj0Var, f39 f39Var, String str) {
        this.a = (byte) 3;
        this.b = f39Var;
        this.c = str;
        Objects.requireNonNull(oj0Var);
        this.d = oj0Var;
    }

    private final Object a() {
        wlg wlgVar;
        int readInt;
        String str;
        oj0 oj0Var = (oj0) this.b;
        yt2 yt2Var = (yt2) this.c;
        xt2 xt2Var = (xt2) this.d;
        if (!oj0Var.n()) {
            zj0 zj0Var = exg.h;
            oj0Var.x(2, 4, zj0Var);
            yt2Var.b(zj0Var);
            return null;
        }
        String str2 = xt2Var.b;
        try {
            mug.g("BillingClient", "Consuming purchase with token: ".concat(str2));
            synchronized (oj0Var.a) {
                wlgVar = oj0Var.i;
            }
            if (wlgVar == null) {
                oj0Var.g(yt2Var, str2, exg.h, ws7.r1, "Service has been reset to null.", null);
                return null;
            }
            boolean z = oj0Var.n;
            Context context = oj0Var.g;
            if (z) {
                String packageName = context.getPackageName();
                boolean z2 = oj0Var.n;
                String str3 = oj0Var.c;
                String str4 = oj0Var.d;
                long longValue = oj0Var.A.longValue();
                Bundle bundle = new Bundle();
                if (z2) {
                    mug.b(bundle, str3, str4, longValue);
                }
                Bundle Z = ((llg) wlgVar).Z(packageName, str2, bundle);
                readInt = Z.getInt("RESPONSE_CODE");
                str = mug.f("BillingClient", Z);
            } else {
                String packageName2 = context.getPackageName();
                llg llgVar = (llg) wlgVar;
                Parcel X = llgVar.X();
                X.writeInt(3);
                X.writeString(packageName2);
                X.writeString(str2);
                Parcel Y = llgVar.Y(X, 5);
                readInt = Y.readInt();
                Y.recycle();
                str = "";
            }
            zj0 a = exg.a(readInt, str);
            if (readInt == 0) {
                mug.g("BillingClient", "Successfully consumed purchase.");
                yt2Var.b(a);
                return null;
            }
            oj0Var.g(yt2Var, str2, a, 23, "Error consuming purchase with token. Response code: " + readInt, null);
            return null;
        } catch (DeadObjectException e) {
            oj0Var.g(yt2Var, str2, exg.h, 29, "Error consuming purchase!", e);
            return null;
        } catch (Exception e2) {
            oj0Var.g(yt2Var, str2, exg.f, 29, "Error consuming purchase!", e2);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x00ab, code lost:
    
        r0 = r1.s(exg.h, ws7.r1, "Service has been reset to null.", r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object b() {
        yq yqVar;
        int i;
        wlg wlgVar;
        int i2;
        int i3;
        oj0 oj0Var = (oj0) this.b;
        uf0 uf0Var = (uf0) this.c;
        m59 m59Var = (m59) this.d;
        Exception exc = null;
        if (!oj0Var.n()) {
            zj0 zj0Var = exg.h;
            oj0Var.x(2, 7, zj0Var);
            hsg hsgVar = tsg.b;
            ((vj0) uf0Var.b).d(zj0Var, cvg.e);
            return null;
        }
        if (!oj0Var.r) {
            mug.h("BillingClient", "Querying product details is not supported.");
            zj0 zj0Var2 = exg.m;
            oj0Var.x(20, 7, zj0Var2);
            hsg hsgVar2 = tsg.b;
            ((vj0) uf0Var.b).d(zj0Var2, cvg.e);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i4 = 0;
        String str = ((l59) ((tsg) m59Var.b).get(0)).b;
        tsg tsgVar = (tsg) m59Var.b;
        int size = tsgVar.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                yqVar = new yq(0, "", arrayList, arrayList2);
                break;
            }
            int i6 = i5 + 20;
            ArrayList arrayList3 = new ArrayList(tsgVar.subList(i5, i6 > size ? size : i6));
            ArrayList<String> arrayList4 = new ArrayList<>();
            int size2 = arrayList3.size();
            for (int i7 = i4; i7 < size2; i7++) {
                arrayList4.add(((l59) arrayList3.get(i7)).a);
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ITEM_ID_LIST", arrayList4);
            String str2 = oj0Var.c;
            bundle.putString("playBillingLibraryVersion", str2);
            try {
                synchronized (oj0Var.a) {
                    try {
                        wlgVar = oj0Var.i;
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
                if (wlgVar == null) {
                    break;
                }
                if (oj0Var.s) {
                    oj0Var.x.getClass();
                }
                oj0Var.g.getPackageName();
                oj0Var.g.getPackageName();
                oj0Var.g.getPackageName();
                oj0Var.g.getPackageName();
                i = 43;
                try {
                    Bundle e0 = ((llg) wlgVar).e0(true != oj0Var.t ? 17 : 20, oj0Var.g.getPackageName(), str, bundle, mug.d(str2, oj0Var.d, arrayList3, new mqf(), oj0Var.A.longValue()));
                    if (e0 == null) {
                        yqVar = oj0Var.s(exg.n, 44, "queryProductDetailsAsync got empty product details response.", null);
                        break;
                    }
                    if (e0.containsKey("DETAILS_LIST")) {
                        ArrayList<String> stringArrayList = e0.getStringArrayList("DETAILS_LIST");
                        if (stringArrayList == null) {
                            yqVar = oj0Var.s(exg.n, 46, "queryProductDetailsAsync got null response list", null);
                            break;
                        }
                        ArrayList arrayList5 = new ArrayList();
                        int size3 = stringArrayList.size();
                        int i8 = 0;
                        while (i8 < size3) {
                            try {
                                zt8 zt8Var = new zt8(stringArrayList.get(i8));
                                mug.g("BillingClient", "Got product details: ".concat(zt8Var.toString()));
                                arrayList5.add(zt8Var);
                                i8++;
                                tsgVar = tsgVar;
                            } catch (JSONException e) {
                                yqVar = oj0Var.s(exg.a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e);
                            }
                        }
                        tsg tsgVar2 = tsgVar;
                        ArrayList<String> stringArrayList2 = e0.getStringArrayList("UNFETCHED_PRODUCT_LIST");
                        try {
                            ArrayList arrayList6 = new ArrayList();
                            if (stringArrayList2 != null) {
                                int size4 = stringArrayList2.size();
                                int i9 = 0;
                                while (i9 < size4) {
                                    String str3 = stringArrayList2.get(i9);
                                    i9++;
                                    dgf dgfVar = new dgf(str3);
                                    mug.g("BillingClient", "Got unfetchedProduct: ".concat(dgfVar.toString()));
                                    arrayList6.add(dgfVar);
                                }
                            } else {
                                int size5 = arrayList3.size();
                                int i10 = 0;
                                while (i10 < size5) {
                                    Object obj = arrayList3.get(i10);
                                    i10++;
                                    l59 l59Var = (l59) obj;
                                    int size6 = arrayList5.size();
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 >= size6) {
                                            i2 = size5;
                                            i3 = size;
                                            arrayList6.add(new dgf(new JSONObject().put("productId", l59Var.a).put(TeXSymbolParser.TYPE_ATTR, l59Var.b).put("statusCode", 0).toString()));
                                            break;
                                        }
                                        Object obj2 = arrayList5.get(i11);
                                        i11++;
                                        zt8 zt8Var2 = (zt8) obj2;
                                        i2 = size5;
                                        i3 = size;
                                        if (!l59Var.a.equals(zt8Var2.c) || !l59Var.b.equals(zt8Var2.d)) {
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
                            tsgVar = tsgVar2;
                            size = size;
                            exc = null;
                            i4 = 0;
                        } catch (JSONException e2) {
                            yqVar = oj0Var.s(exg.a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode UnfetchedProduct. \n Exception: ", e2);
                        }
                    } else {
                        int a = mug.a("BillingClient", e0);
                        String f = mug.f("BillingClient", e0);
                        yqVar = a != 0 ? oj0Var.s(exg.a(a, f), 23, loa.k(a, "getSkuDetails() failed for queryProductDetailsAsync. Response code: "), null) : oj0Var.s(exg.a(6, f), 45, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.", null);
                    }
                } catch (DeadObjectException e3) {
                    e = e3;
                    yqVar = oj0Var.s(exg.h, i, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                    ((vj0) uf0Var.b).d(exg.a(yqVar.b, (String) yqVar.d), (ArrayList) yqVar.c);
                    return null;
                } catch (Exception e4) {
                    e = e4;
                    yqVar = oj0Var.s(exg.f, i, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                    ((vj0) uf0Var.b).d(exg.a(yqVar.b, (String) yqVar.d), (ArrayList) yqVar.c);
                    return null;
                }
            } catch (DeadObjectException e5) {
                e = e5;
                i = 43;
            } catch (Exception e6) {
                e = e6;
            }
        }
        ((vj0) uf0Var.b).d(exg.a(yqVar.b, (String) yqVar.d), (ArrayList) yqVar.c);
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x0088, code lost:
    
        r0 = r2.w(exg.h, ws7.r1, "Service has been reset to null", r3);
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0168 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object c() {
        Exception exc;
        rpg w;
        ArrayList arrayList;
        wlg wlgVar;
        Bundle d0;
        zj0 a;
        int i;
        oj0 oj0Var = (oj0) this.d;
        Exception exc2 = null;
        int i2 = 9;
        if (!oj0Var.n()) {
            zj0 zj0Var = exg.h;
            oj0Var.x(2, 9, zj0Var);
            f39 f39Var = (f39) this.b;
            hsg hsgVar = tsg.b;
            f39Var.a(zj0Var, cvg.e);
            return null;
        }
        String str = (String) this.c;
        if (TextUtils.isEmpty(str)) {
            mug.h("BillingClient", "Please provide a valid product type.");
            zj0 zj0Var2 = exg.d;
            oj0Var.x(50, 9, zj0Var2);
            f39 f39Var2 = (f39) this.b;
            hsg hsgVar2 = tsg.b;
            f39Var2.a(zj0Var2, cvg.e);
            return null;
        }
        mug.g("BillingClient", "Querying owned items, item type: ".concat(str));
        ArrayList arrayList2 = new ArrayList();
        boolean z = oj0Var.n;
        oj0Var.x.getClass();
        oj0Var.x.getClass();
        long longValue = oj0Var.A.longValue();
        Bundle bundle = new Bundle();
        mug.b(bundle, oj0Var.c, oj0Var.d, longValue);
        int i3 = 1;
        if (z) {
            bundle.putBoolean("enablePendingPurchases", true);
        }
        String str2 = null;
        while (true) {
            try {
                synchronized (oj0Var.a) {
                    try {
                        wlgVar = oj0Var.i;
                    } catch (Throwable th) {
                        th = th;
                        exc = exc2;
                        while (true) {
                            try {
                                try {
                                    throw th;
                                } catch (DeadObjectException e) {
                                    e = e;
                                    w = oj0Var.w(exg.h, 52, "Got exception trying to get purchases try to reconnect", e);
                                    arrayList = (ArrayList) w.b;
                                    f39 f39Var3 = (f39) this.b;
                                    zj0 zj0Var3 = (zj0) w.c;
                                    if (arrayList != null) {
                                    }
                                    return exc;
                                } catch (Exception e2) {
                                    e = e2;
                                    w = oj0Var.w(exg.f, 52, "Got exception trying to get purchases try to reconnect", e);
                                    arrayList = (ArrayList) w.b;
                                    f39 f39Var32 = (f39) this.b;
                                    zj0 zj0Var32 = (zj0) w.c;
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
                if (wlgVar == null) {
                    break;
                }
                if (oj0Var.n) {
                    d0 = ((llg) wlgVar).d0(oj0Var.w ? 26 : oj0Var.v ? 24 : oj0Var.s ? 19 : i2, oj0Var.g.getPackageName(), str, str2, bundle);
                } else {
                    d0 = ((llg) wlgVar).c0(oj0Var.g.getPackageName(), str, str2);
                }
                zj0 zj0Var4 = exg.f;
                if (d0 == null) {
                    mug.h("BillingClient", "getPurchase() got null owned items list");
                    i = 54;
                } else {
                    int a2 = mug.a("BillingClient", d0);
                    String f = mug.f("BillingClient", d0);
                    g1 a3 = zj0.a();
                    a3.a = a2;
                    a3.c = f;
                    a = a3.a();
                    if (a2 != 0) {
                        mug.h("BillingClient", "getPurchase() failed. Response code: " + a2);
                        i = 23;
                    } else if (d0.containsKey("INAPP_PURCHASE_ITEM_LIST") && d0.containsKey("INAPP_PURCHASE_DATA_LIST") && d0.containsKey("INAPP_DATA_SIGNATURE_LIST")) {
                        ArrayList<String> stringArrayList = d0.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                        ArrayList<String> stringArrayList2 = d0.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                        ArrayList<String> stringArrayList3 = d0.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                        if (stringArrayList == null) {
                            mug.h("BillingClient", "Bundle returned from getPurchase() contains null SKUs list.");
                            i = 56;
                        } else if (stringArrayList2 == null) {
                            mug.h("BillingClient", "Bundle returned from getPurchase() contains null purchases list.");
                            i = 57;
                        } else if (stringArrayList3 == null) {
                            mug.h("BillingClient", "Bundle returned from getPurchase() contains null signatures list.");
                            i = 58;
                        } else {
                            a = exg.g;
                            i = i3;
                        }
                    } else {
                        mug.h("BillingClient", "Bundle returned from getPurchase() doesn't contain required fields.");
                        i = 55;
                    }
                    if (a == exg.g) {
                        w = oj0Var.w(a, i, "Purchase bundle invalid", exc2);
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
                        mug.g("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList4.get(i4))));
                        try {
                            Purchase purchase = new Purchase(str3, str4);
                            if (TextUtils.isEmpty(purchase.b())) {
                                mug.h("BillingClient", "BUG: empty/null token!");
                                z2 = true;
                            }
                            arrayList2.add(purchase);
                            i4++;
                            stringArrayList4 = arrayList3;
                        } catch (JSONException e3) {
                            w = oj0Var.w(exg.f, 51, "Got an exception trying to decode the purchase!", e3);
                        }
                    }
                    if (z2) {
                        i2 = 9;
                        oj0Var.x(26, 9, zj0Var4);
                    } else {
                        i2 = 9;
                    }
                    str2 = d0.getString("INAPP_CONTINUATION_TOKEN");
                    mug.g("BillingClient", "Continuation token: ".concat(String.valueOf(str2)));
                    if (TextUtils.isEmpty(str2)) {
                        w = new rpg(exg.g, arrayList2);
                        break;
                    }
                    exc2 = exc;
                    i3 = 1;
                }
                a = zj0Var4;
                if (a == exg.g) {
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
        f39 f39Var322 = (f39) this.b;
        zj0 zj0Var322 = (zj0) w.c;
        if (arrayList != null) {
            f39Var322.a(zj0Var322, arrayList);
        } else {
            hsg hsgVar3 = tsg.b;
            f39Var322.a(zj0Var322, cvg.e);
        }
        return exc;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Bundle c;
        wlg wlgVar;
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
                oj0 oj0Var = (oj0) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                try {
                    synchronized (oj0Var.a) {
                        wlgVar = oj0Var.i;
                    }
                    if (wlgVar == null) {
                        return mug.c(ws7.r1, exg.h);
                    }
                    return ((llg) wlgVar).a0(oj0Var.g.getPackageName(), str, str2);
                } catch (DeadObjectException e) {
                    zj0 zj0Var = exg.h;
                    String a = nwg.a(e);
                    c = mug.c(5, zj0Var);
                    if (a != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a);
                    }
                    return c;
                } catch (Exception e2) {
                    zj0 zj0Var2 = exg.f;
                    String a2 = nwg.a(e2);
                    c = mug.c(5, zj0Var2);
                    if (a2 != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                    }
                    return c;
                }
        }
    }

    public /* synthetic */ lig(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
