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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class b7g implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public b7g(uj0 uj0Var, v69 v69Var, String str) {
        this.a = (byte) 3;
        this.b = v69Var;
        this.c = str;
        Objects.requireNonNull(uj0Var);
        this.d = uj0Var;
    }

    private final Object a() {
        nag nagVar;
        int readInt;
        String str;
        uj0 uj0Var = (uj0) this.b;
        mv2 mv2Var = (mv2) this.c;
        lv2 lv2Var = (lv2) this.d;
        if (!uj0Var.n()) {
            fk0 fk0Var = wlg.h;
            uj0Var.x(2, 4, fk0Var);
            mv2Var.b(fk0Var);
            return null;
        }
        String str2 = lv2Var.b;
        try {
            djg.g("BillingClient", "Consuming purchase with token: ".concat(str2));
            synchronized (uj0Var.a) {
                nagVar = uj0Var.i;
            }
            if (nagVar == null) {
                uj0Var.g(mv2Var, str2, wlg.h, yv7.r1, "Service has been reset to null.", null);
                return null;
            }
            boolean z = uj0Var.n;
            Context context = uj0Var.g;
            if (z) {
                String packageName = context.getPackageName();
                boolean z2 = uj0Var.n;
                String str3 = uj0Var.c;
                String str4 = uj0Var.d;
                long longValue = uj0Var.A.longValue();
                Bundle bundle = new Bundle();
                if (z2) {
                    djg.b(bundle, str3, str4, longValue);
                }
                Bundle Z = ((cag) nagVar).Z(packageName, str2, bundle);
                readInt = Z.getInt("RESPONSE_CODE");
                str = djg.f("BillingClient", Z);
            } else {
                String packageName2 = context.getPackageName();
                cag cagVar = (cag) nagVar;
                Parcel X = cagVar.X();
                X.writeInt(3);
                X.writeString(packageName2);
                X.writeString(str2);
                Parcel Y = cagVar.Y(X, 5);
                readInt = Y.readInt();
                Y.recycle();
                str = "";
            }
            fk0 a = wlg.a(readInt, str);
            if (readInt == 0) {
                djg.g("BillingClient", "Successfully consumed purchase.");
                mv2Var.b(a);
                return null;
            }
            uj0Var.g(mv2Var, str2, a, 23, "Error consuming purchase with token. Response code: " + readInt, null);
            return null;
        } catch (DeadObjectException e) {
            uj0Var.g(mv2Var, str2, wlg.h, 29, "Error consuming purchase!", e);
            return null;
        } catch (Exception e2) {
            uj0Var.g(mv2Var, str2, wlg.f, 29, "Error consuming purchase!", e2);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x00ab, code lost:
    
        r0 = r1.s(wlg.h, yv7.r1, "Service has been reset to null.", r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object b() {
        wq wqVar;
        int i;
        nag nagVar;
        int i2;
        int i3;
        uj0 uj0Var = (uj0) this.b;
        ag0 ag0Var = (ag0) this.c;
        q19 q19Var = (q19) this.d;
        Exception exc = null;
        if (!uj0Var.n()) {
            fk0 fk0Var = wlg.h;
            uj0Var.x(2, 7, fk0Var);
            xgg xggVar = khg.b;
            ((bk0) ag0Var.b).e(fk0Var, tjg.e);
            return null;
        }
        if (!uj0Var.r) {
            djg.h("BillingClient", "Querying product details is not supported.");
            fk0 fk0Var2 = wlg.m;
            uj0Var.x(20, 7, fk0Var2);
            xgg xggVar2 = khg.b;
            ((bk0) ag0Var.b).e(fk0Var2, tjg.e);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i4 = 0;
        String str = ((a99) ((khg) q19Var.b).get(0)).b;
        khg khgVar = (khg) q19Var.b;
        int size = khgVar.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                wqVar = new wq(0, "", arrayList, arrayList2);
                break;
            }
            int i6 = i5 + 20;
            ArrayList arrayList3 = new ArrayList(khgVar.subList(i5, i6 > size ? size : i6));
            ArrayList<String> arrayList4 = new ArrayList<>();
            int size2 = arrayList3.size();
            for (int i7 = i4; i7 < size2; i7++) {
                arrayList4.add(((a99) arrayList3.get(i7)).a);
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ITEM_ID_LIST", arrayList4);
            String str2 = uj0Var.c;
            bundle.putString("playBillingLibraryVersion", str2);
            try {
                synchronized (uj0Var.a) {
                    try {
                        nagVar = uj0Var.i;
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
                if (nagVar == null) {
                    break;
                }
                if (uj0Var.s) {
                    uj0Var.x.getClass();
                }
                uj0Var.g.getPackageName();
                uj0Var.g.getPackageName();
                uj0Var.g.getPackageName();
                uj0Var.g.getPackageName();
                i = 43;
                try {
                    Bundle e0 = ((cag) nagVar).e0(true != uj0Var.t ? 17 : 20, uj0Var.g.getPackageName(), str, bundle, djg.d(str2, uj0Var.d, arrayList3, new mef(), uj0Var.A.longValue()));
                    if (e0 == null) {
                        wqVar = uj0Var.s(wlg.n, 44, "queryProductDetailsAsync got empty product details response.", null);
                        break;
                    }
                    if (e0.containsKey("DETAILS_LIST")) {
                        ArrayList<String> stringArrayList = e0.getStringArrayList("DETAILS_LIST");
                        if (stringArrayList == null) {
                            wqVar = uj0Var.s(wlg.n, 46, "queryProductDetailsAsync got null response list", null);
                            break;
                        }
                        ArrayList arrayList5 = new ArrayList();
                        int size3 = stringArrayList.size();
                        int i8 = 0;
                        while (i8 < size3) {
                            try {
                                ix8 ix8Var = new ix8(stringArrayList.get(i8));
                                djg.g("BillingClient", "Got product details: ".concat(ix8Var.toString()));
                                arrayList5.add(ix8Var);
                                i8++;
                                khgVar = khgVar;
                            } catch (JSONException e) {
                                wqVar = uj0Var.s(wlg.a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e);
                            }
                        }
                        khg khgVar2 = khgVar;
                        ArrayList<String> stringArrayList2 = e0.getStringArrayList("UNFETCHED_PRODUCT_LIST");
                        try {
                            ArrayList arrayList6 = new ArrayList();
                            if (stringArrayList2 != null) {
                                int size4 = stringArrayList2.size();
                                int i9 = 0;
                                while (i9 < size4) {
                                    String str3 = stringArrayList2.get(i9);
                                    i9++;
                                    h4f h4fVar = new h4f(str3);
                                    djg.g("BillingClient", "Got unfetchedProduct: ".concat(h4fVar.toString()));
                                    arrayList6.add(h4fVar);
                                }
                            } else {
                                int size5 = arrayList3.size();
                                int i10 = 0;
                                while (i10 < size5) {
                                    Object obj = arrayList3.get(i10);
                                    i10++;
                                    a99 a99Var = (a99) obj;
                                    int size6 = arrayList5.size();
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 >= size6) {
                                            i2 = size5;
                                            i3 = size;
                                            arrayList6.add(new h4f(new JSONObject().put("productId", a99Var.a).put(TeXSymbolParser.TYPE_ATTR, a99Var.b).put("statusCode", 0).toString()));
                                            break;
                                        }
                                        Object obj2 = arrayList5.get(i11);
                                        i11++;
                                        ix8 ix8Var2 = (ix8) obj2;
                                        i2 = size5;
                                        i3 = size;
                                        if (!a99Var.a.equals(ix8Var2.c) || !a99Var.b.equals(ix8Var2.d)) {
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
                            khgVar = khgVar2;
                            size = size;
                            exc = null;
                            i4 = 0;
                        } catch (JSONException e2) {
                            wqVar = uj0Var.s(wlg.a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode UnfetchedProduct. \n Exception: ", e2);
                        }
                    } else {
                        int a = djg.a("BillingClient", e0);
                        String f = djg.f("BillingClient", e0);
                        wqVar = a != 0 ? uj0Var.s(wlg.a(a, f), 23, emb.j(a, "getSkuDetails() failed for queryProductDetailsAsync. Response code: "), null) : uj0Var.s(wlg.a(6, f), 45, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.", null);
                    }
                } catch (DeadObjectException e3) {
                    e = e3;
                    wqVar = uj0Var.s(wlg.h, i, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                    ((bk0) ag0Var.b).e(wlg.a(wqVar.b, (String) wqVar.d), (ArrayList) wqVar.c);
                    return null;
                } catch (Exception e4) {
                    e = e4;
                    wqVar = uj0Var.s(wlg.f, i, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                    ((bk0) ag0Var.b).e(wlg.a(wqVar.b, (String) wqVar.d), (ArrayList) wqVar.c);
                    return null;
                }
            } catch (DeadObjectException e5) {
                e = e5;
                i = 43;
            } catch (Exception e6) {
                e = e6;
            }
        }
        ((bk0) ag0Var.b).e(wlg.a(wqVar.b, (String) wqVar.d), (ArrayList) wqVar.c);
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x0088, code lost:
    
        r0 = r2.w(wlg.h, yv7.r1, "Service has been reset to null", r3);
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
        cj9 w;
        ArrayList arrayList;
        nag nagVar;
        Bundle d0;
        fk0 a;
        int i;
        uj0 uj0Var = (uj0) this.d;
        Exception exc2 = null;
        int i2 = 9;
        if (!uj0Var.n()) {
            fk0 fk0Var = wlg.h;
            uj0Var.x(2, 9, fk0Var);
            v69 v69Var = (v69) this.b;
            xgg xggVar = khg.b;
            v69Var.a(fk0Var, tjg.e);
            return null;
        }
        String str = (String) this.c;
        if (TextUtils.isEmpty(str)) {
            djg.h("BillingClient", "Please provide a valid product type.");
            fk0 fk0Var2 = wlg.d;
            uj0Var.x(50, 9, fk0Var2);
            v69 v69Var2 = (v69) this.b;
            xgg xggVar2 = khg.b;
            v69Var2.a(fk0Var2, tjg.e);
            return null;
        }
        djg.g("BillingClient", "Querying owned items, item type: ".concat(str));
        ArrayList arrayList2 = new ArrayList();
        boolean z = uj0Var.n;
        uj0Var.x.getClass();
        uj0Var.x.getClass();
        long longValue = uj0Var.A.longValue();
        Bundle bundle = new Bundle();
        djg.b(bundle, uj0Var.c, uj0Var.d, longValue);
        int i3 = 1;
        if (z) {
            bundle.putBoolean("enablePendingPurchases", true);
        }
        String str2 = null;
        while (true) {
            try {
                synchronized (uj0Var.a) {
                    try {
                        nagVar = uj0Var.i;
                    } catch (Throwable th) {
                        th = th;
                        exc = exc2;
                        while (true) {
                            try {
                                try {
                                    throw th;
                                } catch (DeadObjectException e) {
                                    e = e;
                                    w = uj0Var.w(wlg.h, 52, "Got exception trying to get purchases try to reconnect", e);
                                    arrayList = (ArrayList) w.b;
                                    v69 v69Var3 = (v69) this.b;
                                    fk0 fk0Var3 = (fk0) w.c;
                                    if (arrayList != null) {
                                    }
                                    return exc;
                                } catch (Exception e2) {
                                    e = e2;
                                    w = uj0Var.w(wlg.f, 52, "Got exception trying to get purchases try to reconnect", e);
                                    arrayList = (ArrayList) w.b;
                                    v69 v69Var32 = (v69) this.b;
                                    fk0 fk0Var32 = (fk0) w.c;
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
                if (nagVar == null) {
                    break;
                }
                if (uj0Var.n) {
                    d0 = ((cag) nagVar).d0(uj0Var.w ? 26 : uj0Var.v ? 24 : uj0Var.s ? 19 : i2, uj0Var.g.getPackageName(), str, str2, bundle);
                } else {
                    d0 = ((cag) nagVar).c0(uj0Var.g.getPackageName(), str, str2);
                }
                fk0 fk0Var4 = wlg.f;
                if (d0 == null) {
                    djg.h("BillingClient", "getPurchase() got null owned items list");
                    i = 54;
                } else {
                    int a2 = djg.a("BillingClient", d0);
                    String f = djg.f("BillingClient", d0);
                    g1 a3 = fk0.a();
                    a3.a = a2;
                    a3.c = f;
                    a = a3.a();
                    if (a2 != 0) {
                        djg.h("BillingClient", "getPurchase() failed. Response code: " + a2);
                        i = 23;
                    } else if (d0.containsKey("INAPP_PURCHASE_ITEM_LIST") && d0.containsKey("INAPP_PURCHASE_DATA_LIST") && d0.containsKey("INAPP_DATA_SIGNATURE_LIST")) {
                        ArrayList<String> stringArrayList = d0.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                        ArrayList<String> stringArrayList2 = d0.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                        ArrayList<String> stringArrayList3 = d0.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                        if (stringArrayList == null) {
                            djg.h("BillingClient", "Bundle returned from getPurchase() contains null SKUs list.");
                            i = 56;
                        } else if (stringArrayList2 == null) {
                            djg.h("BillingClient", "Bundle returned from getPurchase() contains null purchases list.");
                            i = 57;
                        } else if (stringArrayList3 == null) {
                            djg.h("BillingClient", "Bundle returned from getPurchase() contains null signatures list.");
                            i = 58;
                        } else {
                            a = wlg.g;
                            i = i3;
                        }
                    } else {
                        djg.h("BillingClient", "Bundle returned from getPurchase() doesn't contain required fields.");
                        i = 55;
                    }
                    if (a == wlg.g) {
                        w = uj0Var.w(a, i, "Purchase bundle invalid", exc2);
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
                        djg.g("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList4.get(i4))));
                        try {
                            Purchase purchase = new Purchase(str3, str4);
                            if (TextUtils.isEmpty(purchase.b())) {
                                djg.h("BillingClient", "BUG: empty/null token!");
                                z2 = true;
                            }
                            arrayList2.add(purchase);
                            i4++;
                            stringArrayList4 = arrayList3;
                        } catch (JSONException e3) {
                            w = uj0Var.w(wlg.f, 51, "Got an exception trying to decode the purchase!", e3);
                        }
                    }
                    if (z2) {
                        i2 = 9;
                        uj0Var.x(26, 9, fk0Var4);
                    } else {
                        i2 = 9;
                    }
                    str2 = d0.getString("INAPP_CONTINUATION_TOKEN");
                    djg.g("BillingClient", "Continuation token: ".concat(String.valueOf(str2)));
                    if (TextUtils.isEmpty(str2)) {
                        w = new cj9(wlg.g, arrayList2, (byte) 27);
                        break;
                    }
                    exc2 = exc;
                    i3 = 1;
                }
                a = fk0Var4;
                if (a == wlg.g) {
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
        v69 v69Var322 = (v69) this.b;
        fk0 fk0Var322 = (fk0) w.c;
        if (arrayList != null) {
            v69Var322.a(fk0Var322, arrayList);
        } else {
            xgg xggVar3 = khg.b;
            v69Var322.a(fk0Var322, tjg.e);
        }
        return exc;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Bundle c;
        nag nagVar;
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
                uj0 uj0Var = (uj0) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                try {
                    synchronized (uj0Var.a) {
                        nagVar = uj0Var.i;
                    }
                    if (nagVar == null) {
                        return djg.c(yv7.r1, wlg.h);
                    }
                    return ((cag) nagVar).a0(uj0Var.g.getPackageName(), str, str2);
                } catch (DeadObjectException e) {
                    fk0 fk0Var = wlg.h;
                    String a = elg.a(e);
                    c = djg.c(5, fk0Var);
                    if (a != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a);
                    }
                    return c;
                } catch (Exception e2) {
                    fk0 fk0Var2 = wlg.f;
                    String a2 = elg.a(e2);
                    c = djg.c(5, fk0Var2);
                    if (a2 != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                    }
                    return c;
                }
        }
    }

    public /* synthetic */ b7g(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
