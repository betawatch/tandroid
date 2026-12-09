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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class mid implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public mid(dj0 dj0Var, r69 r69Var, String str) {
        this.a = (byte) 3;
        this.b = r69Var;
        this.c = str;
        Objects.requireNonNull(dj0Var);
        this.d = dj0Var;
    }

    private final Object a() {
        cmd cmdVar;
        int readInt;
        String str;
        dj0 dj0Var = (dj0) this.b;
        tv2 tv2Var = (tv2) this.c;
        sv2 sv2Var = (sv2) this.d;
        if (!dj0Var.n()) {
            pj0 pj0Var = nxd.h;
            dj0Var.y(2, 4, pj0Var);
            tv2Var.e(pj0Var);
            return null;
        }
        String str2 = sv2Var.b;
        try {
            tud.g("BillingClient", "Consuming purchase with token: ".concat(str2));
            synchronized (dj0Var.a) {
                cmdVar = dj0Var.i;
            }
            if (cmdVar == null) {
                dj0Var.g(tv2Var, str2, nxd.h, dv7.r1, "Service has been reset to null.", null);
                return null;
            }
            boolean z = dj0Var.n;
            Context context = dj0Var.g;
            if (z) {
                String packageName = context.getPackageName();
                boolean z2 = dj0Var.n;
                String str3 = dj0Var.c;
                String str4 = dj0Var.d;
                long longValue = dj0Var.A.longValue();
                Bundle bundle = new Bundle();
                if (z2) {
                    tud.b(bundle, str3, str4, longValue);
                }
                Bundle Z = ((rld) cmdVar).Z(packageName, str2, bundle);
                readInt = Z.getInt("RESPONSE_CODE");
                str = tud.f("BillingClient", Z);
            } else {
                String packageName2 = context.getPackageName();
                rld rldVar = (rld) cmdVar;
                Parcel X = rldVar.X();
                X.writeInt(3);
                X.writeString(packageName2);
                X.writeString(str2);
                Parcel Y = rldVar.Y(X, 5);
                readInt = Y.readInt();
                Y.recycle();
                str = "";
            }
            pj0 a = nxd.a(readInt, str);
            if (readInt == 0) {
                tud.g("BillingClient", "Successfully consumed purchase.");
                tv2Var.e(a);
                return null;
            }
            dj0Var.g(tv2Var, str2, a, 23, "Error consuming purchase with token. Response code: " + readInt, null);
            return null;
        } catch (DeadObjectException e) {
            dj0Var.g(tv2Var, str2, nxd.h, 29, "Error consuming purchase!", e);
            return null;
        } catch (Exception e2) {
            dj0Var.g(tv2Var, str2, nxd.f, 29, "Error consuming purchase!", e2);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x00ab, code lost:
    
        r0 = r1.s(nxd.h, dv7.r1, "Service has been reset to null.", r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object b() {
        jq jqVar;
        int i;
        cmd cmdVar;
        int i2;
        int i3;
        dj0 dj0Var = (dj0) this.b;
        lh0 lh0Var = (lh0) this.c;
        n19 n19Var = (n19) this.d;
        Exception exc = null;
        if (!dj0Var.n()) {
            pj0 pj0Var = nxd.h;
            dj0Var.y(2, 7, pj0Var);
            psd psdVar = btd.b;
            ((kj0) lh0Var.b).b(pj0Var, jvd.e);
            return null;
        }
        if (!dj0Var.r) {
            tud.h("BillingClient", "Querying product details is not supported.");
            pj0 pj0Var2 = nxd.m;
            dj0Var.y(20, 7, pj0Var2);
            psd psdVar2 = btd.b;
            ((kj0) lh0Var.b).b(pj0Var2, jvd.e);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i4 = 0;
        String str = ((s89) ((btd) n19Var.b).get(0)).b;
        btd btdVar = (btd) n19Var.b;
        int size = btdVar.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                jqVar = new jq(0, "", arrayList, arrayList2);
                break;
            }
            int i6 = i5 + 20;
            ArrayList arrayList3 = new ArrayList(btdVar.subList(i5, i6 > size ? size : i6));
            ArrayList<String> arrayList4 = new ArrayList<>();
            int size2 = arrayList3.size();
            for (int i7 = i4; i7 < size2; i7++) {
                arrayList4.add(((s89) arrayList3.get(i7)).a);
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ITEM_ID_LIST", arrayList4);
            String str2 = dj0Var.c;
            bundle.putString("playBillingLibraryVersion", str2);
            try {
                synchronized (dj0Var.a) {
                    try {
                        cmdVar = dj0Var.i;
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
                if (cmdVar == null) {
                    break;
                }
                if (dj0Var.s) {
                    dj0Var.x.getClass();
                }
                dj0Var.g.getPackageName();
                dj0Var.g.getPackageName();
                dj0Var.g.getPackageName();
                dj0Var.g.getPackageName();
                i = 43;
                try {
                    Bundle e0 = ((rld) cmdVar).e0(true != dj0Var.t ? 17 : 20, dj0Var.g.getPackageName(), str, bundle, tud.d(str2, dj0Var.d, arrayList3, new nid(), dj0Var.A.longValue()));
                    if (e0 == null) {
                        jqVar = dj0Var.s(nxd.n, 44, "queryProductDetailsAsync got empty product details response.", null);
                        break;
                    }
                    if (e0.containsKey("DETAILS_LIST")) {
                        ArrayList<String> stringArrayList = e0.getStringArrayList("DETAILS_LIST");
                        if (stringArrayList == null) {
                            jqVar = dj0Var.s(nxd.n, 46, "queryProductDetailsAsync got null response list", null);
                            break;
                        }
                        ArrayList arrayList5 = new ArrayList();
                        int size3 = stringArrayList.size();
                        int i8 = 0;
                        while (i8 < size3) {
                            try {
                                xw8 xw8Var = new xw8(stringArrayList.get(i8));
                                tud.g("BillingClient", "Got product details: ".concat(xw8Var.toString()));
                                arrayList5.add(xw8Var);
                                i8++;
                                btdVar = btdVar;
                            } catch (JSONException e) {
                                jqVar = dj0Var.s(nxd.a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e);
                            }
                        }
                        btd btdVar2 = btdVar;
                        ArrayList<String> stringArrayList2 = e0.getStringArrayList("UNFETCHED_PRODUCT_LIST");
                        try {
                            ArrayList arrayList6 = new ArrayList();
                            if (stringArrayList2 != null) {
                                int size4 = stringArrayList2.size();
                                int i9 = 0;
                                while (i9 < size4) {
                                    String str3 = stringArrayList2.get(i9);
                                    i9++;
                                    uhc uhcVar = new uhc(str3);
                                    tud.g("BillingClient", "Got unfetchedProduct: ".concat(uhcVar.toString()));
                                    arrayList6.add(uhcVar);
                                }
                            } else {
                                int size5 = arrayList3.size();
                                int i10 = 0;
                                while (i10 < size5) {
                                    Object obj = arrayList3.get(i10);
                                    i10++;
                                    s89 s89Var = (s89) obj;
                                    int size6 = arrayList5.size();
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 >= size6) {
                                            i2 = size5;
                                            i3 = size;
                                            arrayList6.add(new uhc(new JSONObject().put("productId", s89Var.a).put(TeXSymbolParser.TYPE_ATTR, s89Var.b).put("statusCode", 0).toString()));
                                            break;
                                        }
                                        Object obj2 = arrayList5.get(i11);
                                        i11++;
                                        xw8 xw8Var2 = (xw8) obj2;
                                        i2 = size5;
                                        i3 = size;
                                        if (!s89Var.a.equals(xw8Var2.c) || !s89Var.b.equals(xw8Var2.d)) {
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
                            btdVar = btdVar2;
                            size = size;
                            exc = null;
                            i4 = 0;
                        } catch (JSONException e2) {
                            jqVar = dj0Var.s(nxd.a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode UnfetchedProduct. \n Exception: ", e2);
                        }
                    } else {
                        int a = tud.a("BillingClient", e0);
                        String f = tud.f("BillingClient", e0);
                        jqVar = a != 0 ? dj0Var.s(nxd.a(a, f), 23, op9.k(a, "getSkuDetails() failed for queryProductDetailsAsync. Response code: "), null) : dj0Var.s(nxd.a(6, f), 45, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.", null);
                    }
                } catch (DeadObjectException e3) {
                    e = e3;
                    jqVar = dj0Var.s(nxd.h, i, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                    ((kj0) lh0Var.b).b(nxd.a(jqVar.b, (String) jqVar.d), (ArrayList) jqVar.c);
                    return null;
                } catch (Exception e4) {
                    e = e4;
                    jqVar = dj0Var.s(nxd.f, i, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                    ((kj0) lh0Var.b).b(nxd.a(jqVar.b, (String) jqVar.d), (ArrayList) jqVar.c);
                    return null;
                }
            } catch (DeadObjectException e5) {
                e = e5;
                i = 43;
            } catch (Exception e6) {
                e = e6;
            }
        }
        ((kj0) lh0Var.b).b(nxd.a(jqVar.b, (String) jqVar.d), (ArrayList) jqVar.c);
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x0088, code lost:
    
        r0 = r2.x(nxd.h, dv7.r1, "Service has been reset to null", r3);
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
        vec x;
        ArrayList arrayList;
        cmd cmdVar;
        Bundle d0;
        pj0 a;
        int i;
        dj0 dj0Var = (dj0) this.d;
        Exception exc2 = null;
        int i2 = 9;
        if (!dj0Var.n()) {
            pj0 pj0Var = nxd.h;
            dj0Var.y(2, 9, pj0Var);
            r69 r69Var = (r69) this.b;
            psd psdVar = btd.b;
            r69Var.a(pj0Var, jvd.e);
            return null;
        }
        String str = (String) this.c;
        if (TextUtils.isEmpty(str)) {
            tud.h("BillingClient", "Please provide a valid product type.");
            pj0 pj0Var2 = nxd.d;
            dj0Var.y(50, 9, pj0Var2);
            r69 r69Var2 = (r69) this.b;
            psd psdVar2 = btd.b;
            r69Var2.a(pj0Var2, jvd.e);
            return null;
        }
        tud.g("BillingClient", "Querying owned items, item type: ".concat(str));
        ArrayList arrayList2 = new ArrayList();
        boolean z = dj0Var.n;
        dj0Var.x.getClass();
        dj0Var.x.getClass();
        long longValue = dj0Var.A.longValue();
        Bundle bundle = new Bundle();
        tud.b(bundle, dj0Var.c, dj0Var.d, longValue);
        int i3 = 1;
        if (z) {
            bundle.putBoolean("enablePendingPurchases", true);
        }
        String str2 = null;
        while (true) {
            try {
                synchronized (dj0Var.a) {
                    try {
                        cmdVar = dj0Var.i;
                    } catch (Throwable th) {
                        th = th;
                        exc = exc2;
                        while (true) {
                            try {
                                try {
                                    throw th;
                                } catch (DeadObjectException e) {
                                    e = e;
                                    x = dj0Var.x(nxd.h, 52, "Got exception trying to get purchases try to reconnect", e);
                                    arrayList = (ArrayList) x.b;
                                    r69 r69Var3 = (r69) this.b;
                                    pj0 pj0Var3 = (pj0) x.c;
                                    if (arrayList != null) {
                                    }
                                    return exc;
                                } catch (Exception e2) {
                                    e = e2;
                                    x = dj0Var.x(nxd.f, 52, "Got exception trying to get purchases try to reconnect", e);
                                    arrayList = (ArrayList) x.b;
                                    r69 r69Var32 = (r69) this.b;
                                    pj0 pj0Var32 = (pj0) x.c;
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
                if (cmdVar == null) {
                    break;
                }
                if (dj0Var.n) {
                    d0 = ((rld) cmdVar).d0(dj0Var.w ? 26 : dj0Var.v ? 24 : dj0Var.s ? 19 : i2, dj0Var.g.getPackageName(), str, str2, bundle);
                } else {
                    d0 = ((rld) cmdVar).c0(dj0Var.g.getPackageName(), str, str2);
                }
                pj0 pj0Var4 = nxd.f;
                if (d0 == null) {
                    tud.h("BillingClient", "getPurchase() got null owned items list");
                    i = 54;
                } else {
                    int a2 = tud.a("BillingClient", d0);
                    String f = tud.f("BillingClient", d0);
                    h1 a3 = pj0.a();
                    a3.a = a2;
                    a3.c = f;
                    a = a3.a();
                    if (a2 != 0) {
                        tud.h("BillingClient", "getPurchase() failed. Response code: " + a2);
                        i = 23;
                    } else if (d0.containsKey("INAPP_PURCHASE_ITEM_LIST") && d0.containsKey("INAPP_PURCHASE_DATA_LIST") && d0.containsKey("INAPP_DATA_SIGNATURE_LIST")) {
                        ArrayList<String> stringArrayList = d0.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                        ArrayList<String> stringArrayList2 = d0.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                        ArrayList<String> stringArrayList3 = d0.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                        if (stringArrayList == null) {
                            tud.h("BillingClient", "Bundle returned from getPurchase() contains null SKUs list.");
                            i = 56;
                        } else if (stringArrayList2 == null) {
                            tud.h("BillingClient", "Bundle returned from getPurchase() contains null purchases list.");
                            i = 57;
                        } else if (stringArrayList3 == null) {
                            tud.h("BillingClient", "Bundle returned from getPurchase() contains null signatures list.");
                            i = 58;
                        } else {
                            a = nxd.g;
                            i = i3;
                        }
                    } else {
                        tud.h("BillingClient", "Bundle returned from getPurchase() doesn't contain required fields.");
                        i = 55;
                    }
                    if (a == nxd.g) {
                        x = dj0Var.x(a, i, "Purchase bundle invalid", exc2);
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
                        tud.g("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList4.get(i4))));
                        try {
                            Purchase purchase = new Purchase(str3, str4);
                            if (TextUtils.isEmpty(purchase.b())) {
                                tud.h("BillingClient", "BUG: empty/null token!");
                                z2 = true;
                            }
                            arrayList2.add(purchase);
                            i4++;
                            stringArrayList4 = arrayList3;
                        } catch (JSONException e3) {
                            x = dj0Var.x(nxd.f, 51, "Got an exception trying to decode the purchase!", e3);
                        }
                    }
                    if (z2) {
                        i2 = 9;
                        dj0Var.y(26, 9, pj0Var4);
                    } else {
                        i2 = 9;
                    }
                    str2 = d0.getString("INAPP_CONTINUATION_TOKEN");
                    tud.g("BillingClient", "Continuation token: ".concat(String.valueOf(str2)));
                    if (TextUtils.isEmpty(str2)) {
                        x = new vec(nxd.g, arrayList2, (byte) 16);
                        break;
                    }
                    exc2 = exc;
                    i3 = 1;
                }
                a = pj0Var4;
                if (a == nxd.g) {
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
        r69 r69Var322 = (r69) this.b;
        pj0 pj0Var322 = (pj0) x.c;
        if (arrayList != null) {
            r69Var322.a(pj0Var322, arrayList);
        } else {
            psd psdVar3 = btd.b;
            r69Var322.a(pj0Var322, jvd.e);
        }
        return exc;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Bundle c;
        cmd cmdVar;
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
                dj0 dj0Var = (dj0) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                try {
                    synchronized (dj0Var.a) {
                        cmdVar = dj0Var.i;
                    }
                    if (cmdVar == null) {
                        return tud.c(nxd.h, dv7.r1);
                    }
                    return ((rld) cmdVar).a0(dj0Var.g.getPackageName(), str, str2);
                } catch (DeadObjectException e) {
                    pj0 pj0Var = nxd.h;
                    String a = vwd.a(e);
                    c = tud.c(pj0Var, 5);
                    if (a != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a);
                    }
                    return c;
                } catch (Exception e2) {
                    pj0 pj0Var2 = nxd.f;
                    String a2 = vwd.a(e2);
                    c = tud.c(pj0Var2, 5);
                    if (a2 != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                    }
                    return c;
                }
        }
    }

    public /* synthetic */ mid(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
