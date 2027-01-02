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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fig implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public fig(nj0 nj0Var, wz8 wz8Var, String str) {
        this.a = (byte) 3;
        this.b = wz8Var;
        this.c = str;
        Objects.requireNonNull(nj0Var);
        this.d = nj0Var;
    }

    private final Object a() {
        qlg qlgVar;
        int readInt;
        String str;
        nj0 nj0Var = (nj0) this.b;
        bt2 bt2Var = (bt2) this.c;
        at2 at2Var = (at2) this.d;
        if (!nj0Var.n()) {
            yj0 yj0Var = xwg.h;
            nj0Var.x(2, 4, yj0Var);
            bt2Var.b(yj0Var);
            return null;
        }
        String str2 = at2Var.a;
        try {
            fug.g("BillingClient", "Consuming purchase with token: ".concat(str2));
            synchronized (nj0Var.a) {
                qlgVar = nj0Var.i;
            }
            if (qlgVar == null) {
                nj0Var.g(bt2Var, str2, xwg.h, jq7.r1, "Service has been reset to null.", null);
                return null;
            }
            boolean z = nj0Var.n;
            Context context = nj0Var.g;
            if (z) {
                String packageName = context.getPackageName();
                boolean z2 = nj0Var.n;
                String str3 = nj0Var.c;
                String str4 = nj0Var.d;
                long longValue = nj0Var.A.longValue();
                Bundle bundle = new Bundle();
                if (z2) {
                    fug.b(bundle, str3, str4, longValue);
                }
                Bundle Z = ((flg) qlgVar).Z(packageName, str2, bundle);
                readInt = Z.getInt("RESPONSE_CODE");
                str = fug.f("BillingClient", Z);
            } else {
                String packageName2 = context.getPackageName();
                flg flgVar = (flg) qlgVar;
                Parcel X = flgVar.X();
                X.writeInt(3);
                X.writeString(packageName2);
                X.writeString(str2);
                Parcel Y = flgVar.Y(X, 5);
                readInt = Y.readInt();
                Y.recycle();
                str = "";
            }
            yj0 a = xwg.a(readInt, str);
            if (readInt == 0) {
                fug.g("BillingClient", "Successfully consumed purchase.");
                bt2Var.b(a);
                return null;
            }
            nj0Var.g(bt2Var, str2, a, 23, "Error consuming purchase with token. Response code: " + readInt, null);
            return null;
        } catch (DeadObjectException e) {
            nj0Var.g(bt2Var, str2, xwg.h, 29, "Error consuming purchase!", e);
            return null;
        } catch (Exception e2) {
            nj0Var.g(bt2Var, str2, xwg.f, 29, "Error consuming purchase!", e2);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x00ab, code lost:
    
        r0 = r1.s(xwg.h, jq7.r1, "Service has been reset to null.", r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object b() {
        yq yqVar;
        int i;
        qlg qlgVar;
        int i2;
        int i3;
        nj0 nj0Var = (nj0) this.b;
        tf0 tf0Var = (tf0) this.c;
        vm7 vm7Var = (vm7) this.d;
        Exception exc = null;
        if (!nj0Var.n()) {
            yj0 yj0Var = xwg.h;
            nj0Var.x(2, 7, yj0Var);
            asg asgVar = msg.b;
            ((uj0) tf0Var.b).d(yj0Var, vug.e);
            return null;
        }
        if (!nj0Var.r) {
            fug.h("BillingClient", "Querying product details is not supported.");
            yj0 yj0Var2 = xwg.m;
            nj0Var.x(20, 7, yj0Var2);
            asg asgVar2 = msg.b;
            ((uj0) tf0Var.b).d(yj0Var2, vug.e);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i4 = 0;
        String str = ((z19) ((msg) vm7Var.b).get(0)).b;
        msg msgVar = (msg) vm7Var.b;
        int size = msgVar.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                yqVar = new yq(0, "", arrayList, arrayList2);
                break;
            }
            int i6 = i5 + 20;
            ArrayList arrayList3 = new ArrayList(msgVar.subList(i5, i6 > size ? size : i6));
            ArrayList<String> arrayList4 = new ArrayList<>();
            int size2 = arrayList3.size();
            for (int i7 = i4; i7 < size2; i7++) {
                arrayList4.add(((z19) arrayList3.get(i7)).a);
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ITEM_ID_LIST", arrayList4);
            String str2 = nj0Var.c;
            bundle.putString("playBillingLibraryVersion", str2);
            try {
                synchronized (nj0Var.a) {
                    try {
                        qlgVar = nj0Var.i;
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
                if (qlgVar == null) {
                    break;
                }
                if (nj0Var.s) {
                    nj0Var.x.getClass();
                }
                nj0Var.g.getPackageName();
                nj0Var.g.getPackageName();
                nj0Var.g.getPackageName();
                nj0Var.g.getPackageName();
                i = 43;
                try {
                    Bundle e0 = ((flg) qlgVar).e0(true != nj0Var.t ? 17 : 20, nj0Var.g.getPackageName(), str, bundle, fug.d(str2, nj0Var.d, arrayList3, new lqf(), nj0Var.A.longValue()));
                    if (e0 == null) {
                        yqVar = nj0Var.s(xwg.n, 44, "queryProductDetailsAsync got empty product details response.", null);
                        break;
                    }
                    if (e0.containsKey("DETAILS_LIST")) {
                        ArrayList<String> stringArrayList = e0.getStringArrayList("DETAILS_LIST");
                        if (stringArrayList == null) {
                            yqVar = nj0Var.s(xwg.n, 46, "queryProductDetailsAsync got null response list", null);
                            break;
                        }
                        ArrayList arrayList5 = new ArrayList();
                        int size3 = stringArrayList.size();
                        int i8 = 0;
                        while (i8 < size3) {
                            try {
                                wq8 wq8Var = new wq8(stringArrayList.get(i8));
                                fug.g("BillingClient", "Got product details: ".concat(wq8Var.toString()));
                                arrayList5.add(wq8Var);
                                i8++;
                                msgVar = msgVar;
                            } catch (JSONException e) {
                                yqVar = nj0Var.s(xwg.a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e);
                            }
                        }
                        msg msgVar2 = msgVar;
                        ArrayList<String> stringArrayList2 = e0.getStringArrayList("UNFETCHED_PRODUCT_LIST");
                        try {
                            ArrayList arrayList6 = new ArrayList();
                            if (stringArrayList2 != null) {
                                int size4 = stringArrayList2.size();
                                int i9 = 0;
                                while (i9 < size4) {
                                    String str3 = stringArrayList2.get(i9);
                                    i9++;
                                    cgf cgfVar = new cgf(str3);
                                    fug.g("BillingClient", "Got unfetchedProduct: ".concat(cgfVar.toString()));
                                    arrayList6.add(cgfVar);
                                }
                            } else {
                                int size5 = arrayList3.size();
                                int i10 = 0;
                                while (i10 < size5) {
                                    Object obj = arrayList3.get(i10);
                                    i10++;
                                    z19 z19Var = (z19) obj;
                                    int size6 = arrayList5.size();
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 >= size6) {
                                            i2 = size5;
                                            i3 = size;
                                            arrayList6.add(new cgf(new JSONObject().put("productId", z19Var.a).put(TeXSymbolParser.TYPE_ATTR, z19Var.b).put("statusCode", 0).toString()));
                                            break;
                                        }
                                        Object obj2 = arrayList5.get(i11);
                                        i11++;
                                        wq8 wq8Var2 = (wq8) obj2;
                                        i2 = size5;
                                        i3 = size;
                                        if (!z19Var.a.equals(wq8Var2.c) || !z19Var.b.equals(wq8Var2.d)) {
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
                            msgVar = msgVar2;
                            size = size;
                            exc = null;
                            i4 = 0;
                        } catch (JSONException e2) {
                            yqVar = nj0Var.s(xwg.a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode UnfetchedProduct. \n Exception: ", e2);
                        }
                    } else {
                        int a = fug.a("BillingClient", e0);
                        String f = fug.f("BillingClient", e0);
                        yqVar = a != 0 ? nj0Var.s(xwg.a(a, f), 23, dja.j(a, "getSkuDetails() failed for queryProductDetailsAsync. Response code: "), null) : nj0Var.s(xwg.a(6, f), 45, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.", null);
                    }
                } catch (DeadObjectException e3) {
                    e = e3;
                    yqVar = nj0Var.s(xwg.h, i, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                    ((uj0) tf0Var.b).d(xwg.a(yqVar.b, (String) yqVar.d), (ArrayList) yqVar.c);
                    return null;
                } catch (Exception e4) {
                    e = e4;
                    yqVar = nj0Var.s(xwg.f, i, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                    ((uj0) tf0Var.b).d(xwg.a(yqVar.b, (String) yqVar.d), (ArrayList) yqVar.c);
                    return null;
                }
            } catch (DeadObjectException e5) {
                e = e5;
                i = 43;
            } catch (Exception e6) {
                e = e6;
            }
        }
        ((uj0) tf0Var.b).d(xwg.a(yqVar.b, (String) yqVar.d), (ArrayList) yqVar.c);
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x0088, code lost:
    
        r0 = r2.w(xwg.h, jq7.r1, "Service has been reset to null", r3);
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
        ubg w;
        ArrayList arrayList;
        qlg qlgVar;
        Bundle d0;
        yj0 a;
        int i;
        nj0 nj0Var = (nj0) this.d;
        Exception exc2 = null;
        int i2 = 9;
        if (!nj0Var.n()) {
            yj0 yj0Var = xwg.h;
            nj0Var.x(2, 9, yj0Var);
            wz8 wz8Var = (wz8) this.b;
            asg asgVar = msg.b;
            wz8Var.a(yj0Var, vug.e);
            return null;
        }
        String str = (String) this.c;
        if (TextUtils.isEmpty(str)) {
            fug.h("BillingClient", "Please provide a valid product type.");
            yj0 yj0Var2 = xwg.d;
            nj0Var.x(50, 9, yj0Var2);
            wz8 wz8Var2 = (wz8) this.b;
            asg asgVar2 = msg.b;
            wz8Var2.a(yj0Var2, vug.e);
            return null;
        }
        fug.g("BillingClient", "Querying owned items, item type: ".concat(str));
        ArrayList arrayList2 = new ArrayList();
        boolean z = nj0Var.n;
        nj0Var.x.getClass();
        nj0Var.x.getClass();
        long longValue = nj0Var.A.longValue();
        Bundle bundle = new Bundle();
        fug.b(bundle, nj0Var.c, nj0Var.d, longValue);
        int i3 = 1;
        if (z) {
            bundle.putBoolean("enablePendingPurchases", true);
        }
        String str2 = null;
        while (true) {
            try {
                synchronized (nj0Var.a) {
                    try {
                        qlgVar = nj0Var.i;
                    } catch (Throwable th) {
                        th = th;
                        exc = exc2;
                        while (true) {
                            try {
                                try {
                                    throw th;
                                } catch (DeadObjectException e) {
                                    e = e;
                                    w = nj0Var.w(xwg.h, 52, "Got exception trying to get purchases try to reconnect", e);
                                    arrayList = (ArrayList) w.b;
                                    wz8 wz8Var3 = (wz8) this.b;
                                    yj0 yj0Var3 = (yj0) w.c;
                                    if (arrayList != null) {
                                    }
                                    return exc;
                                } catch (Exception e2) {
                                    e = e2;
                                    w = nj0Var.w(xwg.f, 52, "Got exception trying to get purchases try to reconnect", e);
                                    arrayList = (ArrayList) w.b;
                                    wz8 wz8Var32 = (wz8) this.b;
                                    yj0 yj0Var32 = (yj0) w.c;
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
                if (qlgVar == null) {
                    break;
                }
                if (nj0Var.n) {
                    d0 = ((flg) qlgVar).d0(nj0Var.w ? 26 : nj0Var.v ? 24 : nj0Var.s ? 19 : i2, nj0Var.g.getPackageName(), str, str2, bundle);
                } else {
                    d0 = ((flg) qlgVar).c0(nj0Var.g.getPackageName(), str, str2);
                }
                yj0 yj0Var4 = xwg.f;
                if (d0 == null) {
                    fug.h("BillingClient", "getPurchase() got null owned items list");
                    i = 54;
                } else {
                    int a2 = fug.a("BillingClient", d0);
                    String f = fug.f("BillingClient", d0);
                    g1 a3 = yj0.a();
                    a3.a = a2;
                    a3.c = f;
                    a = a3.a();
                    if (a2 != 0) {
                        fug.h("BillingClient", "getPurchase() failed. Response code: " + a2);
                        i = 23;
                    } else if (d0.containsKey("INAPP_PURCHASE_ITEM_LIST") && d0.containsKey("INAPP_PURCHASE_DATA_LIST") && d0.containsKey("INAPP_DATA_SIGNATURE_LIST")) {
                        ArrayList<String> stringArrayList = d0.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                        ArrayList<String> stringArrayList2 = d0.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                        ArrayList<String> stringArrayList3 = d0.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                        if (stringArrayList == null) {
                            fug.h("BillingClient", "Bundle returned from getPurchase() contains null SKUs list.");
                            i = 56;
                        } else if (stringArrayList2 == null) {
                            fug.h("BillingClient", "Bundle returned from getPurchase() contains null purchases list.");
                            i = 57;
                        } else if (stringArrayList3 == null) {
                            fug.h("BillingClient", "Bundle returned from getPurchase() contains null signatures list.");
                            i = 58;
                        } else {
                            a = xwg.g;
                            i = i3;
                        }
                    } else {
                        fug.h("BillingClient", "Bundle returned from getPurchase() doesn't contain required fields.");
                        i = 55;
                    }
                    if (a == xwg.g) {
                        w = nj0Var.w(a, i, "Purchase bundle invalid", exc2);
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
                        fug.g("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList4.get(i4))));
                        try {
                            Purchase purchase = new Purchase(str3, str4);
                            if (TextUtils.isEmpty(purchase.b())) {
                                fug.h("BillingClient", "BUG: empty/null token!");
                                z2 = true;
                            }
                            arrayList2.add(purchase);
                            i4++;
                            stringArrayList4 = arrayList3;
                        } catch (JSONException e3) {
                            w = nj0Var.w(xwg.f, 51, "Got an exception trying to decode the purchase!", e3);
                        }
                    }
                    if (z2) {
                        i2 = 9;
                        nj0Var.x(26, 9, yj0Var4);
                    } else {
                        i2 = 9;
                    }
                    str2 = d0.getString("INAPP_CONTINUATION_TOKEN");
                    fug.g("BillingClient", "Continuation token: ".concat(String.valueOf(str2)));
                    if (TextUtils.isEmpty(str2)) {
                        w = new ubg(xwg.g, arrayList2, (byte) 11);
                        break;
                    }
                    exc2 = exc;
                    i3 = 1;
                }
                a = yj0Var4;
                if (a == xwg.g) {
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
        wz8 wz8Var322 = (wz8) this.b;
        yj0 yj0Var322 = (yj0) w.c;
        if (arrayList != null) {
            wz8Var322.a(yj0Var322, arrayList);
        } else {
            asg asgVar3 = msg.b;
            wz8Var322.a(yj0Var322, vug.e);
        }
        return exc;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Bundle c;
        qlg qlgVar;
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
                nj0 nj0Var = (nj0) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                try {
                    synchronized (nj0Var.a) {
                        qlgVar = nj0Var.i;
                    }
                    if (qlgVar == null) {
                        return fug.c(jq7.r1, xwg.h);
                    }
                    return ((flg) qlgVar).a0(nj0Var.g.getPackageName(), str, str2);
                } catch (DeadObjectException e) {
                    yj0 yj0Var = xwg.h;
                    String a = gwg.a(e);
                    c = fug.c(5, yj0Var);
                    if (a != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a);
                    }
                    return c;
                } catch (Exception e2) {
                    yj0 yj0Var2 = xwg.f;
                    String a2 = gwg.a(e2);
                    c = fug.c(5, yj0Var2);
                    if (a2 != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                    }
                    return c;
                }
        }
    }

    public /* synthetic */ fig(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
