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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class lkd implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public lkd(ej0 ej0Var, o79 o79Var, String str) {
        this.a = (byte) 3;
        this.b = o79Var;
        this.c = str;
        Objects.requireNonNull(ej0Var);
        this.d = ej0Var;
    }

    private final Object a() {
        bod bodVar;
        int readInt;
        String str;
        ej0 ej0Var = (ej0) this.b;
        dw2 dw2Var = (dw2) this.c;
        cw2 cw2Var = (cw2) this.d;
        if (!ej0Var.n()) {
            qj0 qj0Var = mzd.h;
            ej0Var.y(2, 4, qj0Var);
            dw2Var.d(qj0Var);
            return null;
        }
        String str2 = cw2Var.a;
        try {
            swd.g("BillingClient", "Consuming purchase with token: ".concat(str2));
            synchronized (ej0Var.a) {
                bodVar = ej0Var.i;
            }
            if (bodVar == null) {
                ej0Var.g(dw2Var, str2, mzd.h, uv7.r1, "Service has been reset to null.", null);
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
                    swd.b(bundle, str3, str4, longValue);
                }
                Bundle Z = ((qnd) bodVar).Z(packageName, str2, bundle);
                readInt = Z.getInt("RESPONSE_CODE");
                str = swd.f("BillingClient", Z);
            } else {
                String packageName2 = context.getPackageName();
                qnd qndVar = (qnd) bodVar;
                Parcel X = qndVar.X();
                X.writeInt(3);
                X.writeString(packageName2);
                X.writeString(str2);
                Parcel Y = qndVar.Y(X, 5);
                readInt = Y.readInt();
                Y.recycle();
                str = "";
            }
            qj0 a = mzd.a(readInt, str);
            if (readInt == 0) {
                swd.g("BillingClient", "Successfully consumed purchase.");
                dw2Var.d(a);
                return null;
            }
            ej0Var.g(dw2Var, str2, a, 23, "Error consuming purchase with token. Response code: " + readInt, null);
            return null;
        } catch (DeadObjectException e) {
            ej0Var.g(dw2Var, str2, mzd.h, 29, "Error consuming purchase!", e);
            return null;
        } catch (Exception e2) {
            ej0Var.g(dw2Var, str2, mzd.f, 29, "Error consuming purchase!", e2);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x00ab, code lost:
    
        r0 = r1.s(mzd.h, uv7.r1, "Service has been reset to null.", r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object b() {
        kq kqVar;
        int i;
        bod bodVar;
        int i2;
        int i3;
        ej0 ej0Var = (ej0) this.b;
        mh0 mh0Var = (mh0) this.c;
        c09 c09Var = (c09) this.d;
        Exception exc = null;
        if (!ej0Var.n()) {
            qj0 qj0Var = mzd.h;
            ej0Var.y(2, 7, qj0Var);
            oud oudVar = avd.b;
            ((lj0) mh0Var.b).b(qj0Var, ixd.e);
            return null;
        }
        if (!ej0Var.r) {
            swd.h("BillingClient", "Querying product details is not supported.");
            qj0 qj0Var2 = mzd.m;
            ej0Var.y(20, 7, qj0Var2);
            oud oudVar2 = avd.b;
            ((lj0) mh0Var.b).b(qj0Var2, ixd.e);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i4 = 0;
        String str = ((q99) ((avd) c09Var.b).get(0)).b;
        avd avdVar = (avd) c09Var.b;
        int size = avdVar.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                kqVar = new kq(0, "", arrayList, arrayList2);
                break;
            }
            int i6 = i5 + 20;
            ArrayList arrayList3 = new ArrayList(avdVar.subList(i5, i6 > size ? size : i6));
            ArrayList<String> arrayList4 = new ArrayList<>();
            int size2 = arrayList3.size();
            for (int i7 = i4; i7 < size2; i7++) {
                arrayList4.add(((q99) arrayList3.get(i7)).a);
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ITEM_ID_LIST", arrayList4);
            String str2 = ej0Var.c;
            bundle.putString("playBillingLibraryVersion", str2);
            try {
                synchronized (ej0Var.a) {
                    try {
                        bodVar = ej0Var.i;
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
                if (bodVar == null) {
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
                    Bundle e0 = ((qnd) bodVar).e0(true != ej0Var.t ? 17 : 20, ej0Var.g.getPackageName(), str, bundle, swd.d(str2, ej0Var.d, arrayList3, new mkd(), ej0Var.A.longValue()));
                    if (e0 == null) {
                        kqVar = ej0Var.s(mzd.n, 44, "queryProductDetailsAsync got empty product details response.", null);
                        break;
                    }
                    if (e0.containsKey("DETAILS_LIST")) {
                        ArrayList<String> stringArrayList = e0.getStringArrayList("DETAILS_LIST");
                        if (stringArrayList == null) {
                            kqVar = ej0Var.s(mzd.n, 46, "queryProductDetailsAsync got null response list", null);
                            break;
                        }
                        ArrayList arrayList5 = new ArrayList();
                        int size3 = stringArrayList.size();
                        int i8 = 0;
                        while (i8 < size3) {
                            try {
                                ux8 ux8Var = new ux8(stringArrayList.get(i8));
                                swd.g("BillingClient", "Got product details: ".concat(ux8Var.toString()));
                                arrayList5.add(ux8Var);
                                i8++;
                                avdVar = avdVar;
                            } catch (JSONException e) {
                                kqVar = ej0Var.s(mzd.a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e);
                            }
                        }
                        avd avdVar2 = avdVar;
                        ArrayList<String> stringArrayList2 = e0.getStringArrayList("UNFETCHED_PRODUCT_LIST");
                        try {
                            ArrayList arrayList6 = new ArrayList();
                            if (stringArrayList2 != null) {
                                int size4 = stringArrayList2.size();
                                int i9 = 0;
                                while (i9 < size4) {
                                    String str3 = stringArrayList2.get(i9);
                                    i9++;
                                    ojc ojcVar = new ojc(str3);
                                    swd.g("BillingClient", "Got unfetchedProduct: ".concat(ojcVar.toString()));
                                    arrayList6.add(ojcVar);
                                }
                            } else {
                                int size5 = arrayList3.size();
                                int i10 = 0;
                                while (i10 < size5) {
                                    Object obj = arrayList3.get(i10);
                                    i10++;
                                    q99 q99Var = (q99) obj;
                                    int size6 = arrayList5.size();
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 >= size6) {
                                            i2 = size5;
                                            i3 = size;
                                            arrayList6.add(new ojc(new JSONObject().put("productId", q99Var.a).put(TeXSymbolParser.TYPE_ATTR, q99Var.b).put("statusCode", 0).toString()));
                                            break;
                                        }
                                        Object obj2 = arrayList5.get(i11);
                                        i11++;
                                        ux8 ux8Var2 = (ux8) obj2;
                                        i2 = size5;
                                        i3 = size;
                                        if (!q99Var.a.equals(ux8Var2.c) || !q99Var.b.equals(ux8Var2.d)) {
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
                            avdVar = avdVar2;
                            size = size;
                            exc = null;
                            i4 = 0;
                        } catch (JSONException e2) {
                            kqVar = ej0Var.s(mzd.a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode UnfetchedProduct. \n Exception: ", e2);
                        }
                    } else {
                        int a = swd.a("BillingClient", e0);
                        String f = swd.f("BillingClient", e0);
                        kqVar = a != 0 ? ej0Var.s(mzd.a(a, f), 23, ss9.j(a, "getSkuDetails() failed for queryProductDetailsAsync. Response code: "), null) : ej0Var.s(mzd.a(6, f), 45, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.", null);
                    }
                } catch (DeadObjectException e3) {
                    e = e3;
                    kqVar = ej0Var.s(mzd.h, i, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                    ((lj0) mh0Var.b).b(mzd.a(kqVar.b, (String) kqVar.d), (ArrayList) kqVar.c);
                    return null;
                } catch (Exception e4) {
                    e = e4;
                    kqVar = ej0Var.s(mzd.f, i, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                    ((lj0) mh0Var.b).b(mzd.a(kqVar.b, (String) kqVar.d), (ArrayList) kqVar.c);
                    return null;
                }
            } catch (DeadObjectException e5) {
                e = e5;
                i = 43;
            } catch (Exception e6) {
                e = e6;
            }
        }
        ((lj0) mh0Var.b).b(mzd.a(kqVar.b, (String) kqVar.d), (ArrayList) kqVar.c);
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x0088, code lost:
    
        r0 = r2.x(mzd.h, uv7.r1, "Service has been reset to null", r3);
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
        ugc x;
        ArrayList arrayList;
        bod bodVar;
        Bundle d0;
        qj0 a;
        int i;
        ej0 ej0Var = (ej0) this.d;
        Exception exc2 = null;
        int i2 = 9;
        if (!ej0Var.n()) {
            qj0 qj0Var = mzd.h;
            ej0Var.y(2, 9, qj0Var);
            o79 o79Var = (o79) this.b;
            oud oudVar = avd.b;
            o79Var.a(qj0Var, ixd.e);
            return null;
        }
        String str = (String) this.c;
        if (TextUtils.isEmpty(str)) {
            swd.h("BillingClient", "Please provide a valid product type.");
            qj0 qj0Var2 = mzd.d;
            ej0Var.y(50, 9, qj0Var2);
            o79 o79Var2 = (o79) this.b;
            oud oudVar2 = avd.b;
            o79Var2.a(qj0Var2, ixd.e);
            return null;
        }
        swd.g("BillingClient", "Querying owned items, item type: ".concat(str));
        ArrayList arrayList2 = new ArrayList();
        boolean z = ej0Var.n;
        ej0Var.x.getClass();
        ej0Var.x.getClass();
        long longValue = ej0Var.A.longValue();
        Bundle bundle = new Bundle();
        swd.b(bundle, ej0Var.c, ej0Var.d, longValue);
        int i3 = 1;
        if (z) {
            bundle.putBoolean("enablePendingPurchases", true);
        }
        String str2 = null;
        while (true) {
            try {
                synchronized (ej0Var.a) {
                    try {
                        bodVar = ej0Var.i;
                    } catch (Throwable th) {
                        th = th;
                        exc = exc2;
                        while (true) {
                            try {
                                try {
                                    throw th;
                                } catch (DeadObjectException e) {
                                    e = e;
                                    x = ej0Var.x(mzd.h, 52, "Got exception trying to get purchases try to reconnect", e);
                                    arrayList = (ArrayList) x.b;
                                    o79 o79Var3 = (o79) this.b;
                                    qj0 qj0Var3 = (qj0) x.c;
                                    if (arrayList != null) {
                                    }
                                    return exc;
                                } catch (Exception e2) {
                                    e = e2;
                                    x = ej0Var.x(mzd.f, 52, "Got exception trying to get purchases try to reconnect", e);
                                    arrayList = (ArrayList) x.b;
                                    o79 o79Var32 = (o79) this.b;
                                    qj0 qj0Var32 = (qj0) x.c;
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
                if (bodVar == null) {
                    break;
                }
                if (ej0Var.n) {
                    d0 = ((qnd) bodVar).d0(ej0Var.w ? 26 : ej0Var.v ? 24 : ej0Var.s ? 19 : i2, ej0Var.g.getPackageName(), str, str2, bundle);
                } else {
                    d0 = ((qnd) bodVar).c0(ej0Var.g.getPackageName(), str, str2);
                }
                qj0 qj0Var4 = mzd.f;
                if (d0 == null) {
                    swd.h("BillingClient", "getPurchase() got null owned items list");
                    i = 54;
                } else {
                    int a2 = swd.a("BillingClient", d0);
                    String f = swd.f("BillingClient", d0);
                    h1 a3 = qj0.a();
                    a3.a = a2;
                    a3.c = f;
                    a = a3.a();
                    if (a2 != 0) {
                        swd.h("BillingClient", "getPurchase() failed. Response code: " + a2);
                        i = 23;
                    } else if (d0.containsKey("INAPP_PURCHASE_ITEM_LIST") && d0.containsKey("INAPP_PURCHASE_DATA_LIST") && d0.containsKey("INAPP_DATA_SIGNATURE_LIST")) {
                        ArrayList<String> stringArrayList = d0.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                        ArrayList<String> stringArrayList2 = d0.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                        ArrayList<String> stringArrayList3 = d0.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                        if (stringArrayList == null) {
                            swd.h("BillingClient", "Bundle returned from getPurchase() contains null SKUs list.");
                            i = 56;
                        } else if (stringArrayList2 == null) {
                            swd.h("BillingClient", "Bundle returned from getPurchase() contains null purchases list.");
                            i = 57;
                        } else if (stringArrayList3 == null) {
                            swd.h("BillingClient", "Bundle returned from getPurchase() contains null signatures list.");
                            i = 58;
                        } else {
                            a = mzd.g;
                            i = i3;
                        }
                    } else {
                        swd.h("BillingClient", "Bundle returned from getPurchase() doesn't contain required fields.");
                        i = 55;
                    }
                    if (a == mzd.g) {
                        x = ej0Var.x(a, i, "Purchase bundle invalid", exc2);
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
                        swd.g("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList4.get(i4))));
                        try {
                            Purchase purchase = new Purchase(str3, str4);
                            if (TextUtils.isEmpty(purchase.b())) {
                                swd.h("BillingClient", "BUG: empty/null token!");
                                z2 = true;
                            }
                            arrayList2.add(purchase);
                            i4++;
                            stringArrayList4 = arrayList3;
                        } catch (JSONException e3) {
                            x = ej0Var.x(mzd.f, 51, "Got an exception trying to decode the purchase!", e3);
                        }
                    }
                    if (z2) {
                        i2 = 9;
                        ej0Var.y(26, 9, qj0Var4);
                    } else {
                        i2 = 9;
                    }
                    str2 = d0.getString("INAPP_CONTINUATION_TOKEN");
                    swd.g("BillingClient", "Continuation token: ".concat(String.valueOf(str2)));
                    if (TextUtils.isEmpty(str2)) {
                        x = new ugc(mzd.g, arrayList2, (byte) 16);
                        break;
                    }
                    exc2 = exc;
                    i3 = 1;
                }
                a = qj0Var4;
                if (a == mzd.g) {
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
        o79 o79Var322 = (o79) this.b;
        qj0 qj0Var322 = (qj0) x.c;
        if (arrayList != null) {
            o79Var322.a(qj0Var322, arrayList);
        } else {
            oud oudVar3 = avd.b;
            o79Var322.a(qj0Var322, ixd.e);
        }
        return exc;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Bundle c;
        bod bodVar;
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
                        bodVar = ej0Var.i;
                    }
                    if (bodVar == null) {
                        return swd.c(mzd.h, uv7.r1);
                    }
                    return ((qnd) bodVar).a0(ej0Var.g.getPackageName(), str, str2);
                } catch (DeadObjectException e) {
                    qj0 qj0Var = mzd.h;
                    String a = uyd.a(e);
                    c = swd.c(qj0Var, 5);
                    if (a != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a);
                    }
                    return c;
                } catch (Exception e2) {
                    qj0 qj0Var2 = mzd.f;
                    String a2 = uyd.a(e2);
                    c = swd.c(qj0Var2, 5);
                    if (a2 != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                    }
                    return c;
                }
        }
    }

    public /* synthetic */ lkd(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
