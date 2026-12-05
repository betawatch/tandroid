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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class nhd implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public nhd(ti0 ti0Var, a59 a59Var, String str) {
        this.a = (byte) 3;
        this.b = a59Var;
        this.c = str;
        Objects.requireNonNull(ti0Var);
        this.d = ti0Var;
    }

    private final Object a() {
        eld eldVar;
        int readInt;
        String str;
        ti0 ti0Var = (ti0) this.b;
        jv2 jv2Var = (jv2) this.c;
        iv2 iv2Var = (iv2) this.d;
        if (!ti0Var.n()) {
            fj0 fj0Var = pwd.h;
            ti0Var.y(2, 4, fj0Var);
            jv2Var.d(fj0Var);
            return null;
        }
        String str2 = iv2Var.a;
        try {
            wtd.g("BillingClient", "Consuming purchase with token: ".concat(str2));
            synchronized (ti0Var.a) {
                eldVar = ti0Var.i;
            }
            if (eldVar == null) {
                ti0Var.g(jv2Var, str2, pwd.h, rt7.r1, "Service has been reset to null.", null);
                return null;
            }
            boolean z = ti0Var.n;
            Context context = ti0Var.g;
            if (z) {
                String packageName = context.getPackageName();
                boolean z2 = ti0Var.n;
                String str3 = ti0Var.c;
                String str4 = ti0Var.d;
                long longValue = ti0Var.A.longValue();
                Bundle bundle = new Bundle();
                if (z2) {
                    wtd.b(bundle, str3, str4, longValue);
                }
                Bundle Z = ((tkd) eldVar).Z(packageName, str2, bundle);
                readInt = Z.getInt("RESPONSE_CODE");
                str = wtd.f("BillingClient", Z);
            } else {
                String packageName2 = context.getPackageName();
                tkd tkdVar = (tkd) eldVar;
                Parcel X = tkdVar.X();
                X.writeInt(3);
                X.writeString(packageName2);
                X.writeString(str2);
                Parcel Y = tkdVar.Y(X, 5);
                readInt = Y.readInt();
                Y.recycle();
                str = "";
            }
            fj0 a = pwd.a(readInt, str);
            if (readInt == 0) {
                wtd.g("BillingClient", "Successfully consumed purchase.");
                jv2Var.d(a);
                return null;
            }
            ti0Var.g(jv2Var, str2, a, 23, "Error consuming purchase with token. Response code: " + readInt, null);
            return null;
        } catch (DeadObjectException e) {
            ti0Var.g(jv2Var, str2, pwd.h, 29, "Error consuming purchase!", e);
            return null;
        } catch (Exception e2) {
            ti0Var.g(jv2Var, str2, pwd.f, 29, "Error consuming purchase!", e2);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x00ab, code lost:
    
        r0 = r1.s(pwd.h, rt7.r1, "Service has been reset to null.", r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object b() {
        xp xpVar;
        int i;
        eld eldVar;
        int i2;
        int i3;
        ti0 ti0Var = (ti0) this.b;
        bh0 bh0Var = (bh0) this.c;
        ct8 ct8Var = (ct8) this.d;
        Exception exc = null;
        if (!ti0Var.n()) {
            fj0 fj0Var = pwd.h;
            ti0Var.y(2, 7, fj0Var);
            srd srdVar = esd.b;
            ((aj0) bh0Var.b).b(fj0Var, mud.e);
            return null;
        }
        if (!ti0Var.r) {
            wtd.h("BillingClient", "Querying product details is not supported.");
            fj0 fj0Var2 = pwd.m;
            ti0Var.y(20, 7, fj0Var2);
            srd srdVar2 = esd.b;
            ((aj0) bh0Var.b).b(fj0Var2, mud.e);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i4 = 0;
        String str = ((d79) ((esd) ct8Var.b).get(0)).b;
        esd esdVar = (esd) ct8Var.b;
        int size = esdVar.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                xpVar = new xp(0, "", arrayList, arrayList2);
                break;
            }
            int i6 = i5 + 20;
            ArrayList arrayList3 = new ArrayList(esdVar.subList(i5, i6 > size ? size : i6));
            ArrayList<String> arrayList4 = new ArrayList<>();
            int size2 = arrayList3.size();
            for (int i7 = i4; i7 < size2; i7++) {
                arrayList4.add(((d79) arrayList3.get(i7)).a);
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ITEM_ID_LIST", arrayList4);
            String str2 = ti0Var.c;
            bundle.putString("playBillingLibraryVersion", str2);
            try {
                synchronized (ti0Var.a) {
                    try {
                        eldVar = ti0Var.i;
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
                if (eldVar == null) {
                    break;
                }
                if (ti0Var.s) {
                    ti0Var.x.getClass();
                }
                ti0Var.g.getPackageName();
                ti0Var.g.getPackageName();
                ti0Var.g.getPackageName();
                ti0Var.g.getPackageName();
                i = 43;
                try {
                    Bundle e0 = ((tkd) eldVar).e0(true != ti0Var.t ? 17 : 20, ti0Var.g.getPackageName(), str, bundle, wtd.d(str2, ti0Var.d, arrayList3, new ohd(), ti0Var.A.longValue()));
                    if (e0 == null) {
                        xpVar = ti0Var.s(pwd.n, 44, "queryProductDetailsAsync got empty product details response.", null);
                        break;
                    }
                    if (e0.containsKey("DETAILS_LIST")) {
                        ArrayList<String> stringArrayList = e0.getStringArrayList("DETAILS_LIST");
                        if (stringArrayList == null) {
                            xpVar = ti0Var.s(pwd.n, 46, "queryProductDetailsAsync got null response list", null);
                            break;
                        }
                        ArrayList arrayList5 = new ArrayList();
                        int size3 = stringArrayList.size();
                        int i8 = 0;
                        while (i8 < size3) {
                            try {
                                nv8 nv8Var = new nv8(stringArrayList.get(i8));
                                wtd.g("BillingClient", "Got product details: ".concat(nv8Var.toString()));
                                arrayList5.add(nv8Var);
                                i8++;
                                esdVar = esdVar;
                            } catch (JSONException e) {
                                xpVar = ti0Var.s(pwd.a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e);
                            }
                        }
                        esd esdVar2 = esdVar;
                        ArrayList<String> stringArrayList2 = e0.getStringArrayList("UNFETCHED_PRODUCT_LIST");
                        try {
                            ArrayList arrayList6 = new ArrayList();
                            if (stringArrayList2 != null) {
                                int size4 = stringArrayList2.size();
                                int i9 = 0;
                                while (i9 < size4) {
                                    String str3 = stringArrayList2.get(i9);
                                    i9++;
                                    tgc tgcVar = new tgc(str3);
                                    wtd.g("BillingClient", "Got unfetchedProduct: ".concat(tgcVar.toString()));
                                    arrayList6.add(tgcVar);
                                }
                            } else {
                                int size5 = arrayList3.size();
                                int i10 = 0;
                                while (i10 < size5) {
                                    Object obj = arrayList3.get(i10);
                                    i10++;
                                    d79 d79Var = (d79) obj;
                                    int size6 = arrayList5.size();
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 >= size6) {
                                            i2 = size5;
                                            i3 = size;
                                            arrayList6.add(new tgc(new JSONObject().put("productId", d79Var.a).put(TeXSymbolParser.TYPE_ATTR, d79Var.b).put("statusCode", 0).toString()));
                                            break;
                                        }
                                        Object obj2 = arrayList5.get(i11);
                                        i11++;
                                        nv8 nv8Var2 = (nv8) obj2;
                                        i2 = size5;
                                        i3 = size;
                                        if (!d79Var.a.equals(nv8Var2.c) || !d79Var.b.equals(nv8Var2.d)) {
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
                            esdVar = esdVar2;
                            size = size;
                            exc = null;
                            i4 = 0;
                        } catch (JSONException e2) {
                            xpVar = ti0Var.s(pwd.a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode UnfetchedProduct. \n Exception: ", e2);
                        }
                    } else {
                        int a = wtd.a("BillingClient", e0);
                        String f = wtd.f("BillingClient", e0);
                        xpVar = a != 0 ? ti0Var.s(pwd.a(a, f), 23, io9.j(a, "getSkuDetails() failed for queryProductDetailsAsync. Response code: "), null) : ti0Var.s(pwd.a(6, f), 45, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.", null);
                    }
                } catch (DeadObjectException e3) {
                    e = e3;
                    xpVar = ti0Var.s(pwd.h, i, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                    ((aj0) bh0Var.b).b(pwd.a(xpVar.b, (String) xpVar.d), (ArrayList) xpVar.c);
                    return null;
                } catch (Exception e4) {
                    e = e4;
                    xpVar = ti0Var.s(pwd.f, i, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                    ((aj0) bh0Var.b).b(pwd.a(xpVar.b, (String) xpVar.d), (ArrayList) xpVar.c);
                    return null;
                }
            } catch (DeadObjectException e5) {
                e = e5;
                i = 43;
            } catch (Exception e6) {
                e = e6;
            }
        }
        ((aj0) bh0Var.b).b(pwd.a(xpVar.b, (String) xpVar.d), (ArrayList) xpVar.c);
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x0088, code lost:
    
        r0 = r2.x(pwd.h, rt7.r1, "Service has been reset to null", r3);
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
        dkb x;
        ArrayList arrayList;
        eld eldVar;
        Bundle d0;
        fj0 a;
        int i;
        ti0 ti0Var = (ti0) this.d;
        Exception exc2 = null;
        int i2 = 9;
        if (!ti0Var.n()) {
            fj0 fj0Var = pwd.h;
            ti0Var.y(2, 9, fj0Var);
            a59 a59Var = (a59) this.b;
            srd srdVar = esd.b;
            a59Var.a(fj0Var, mud.e);
            return null;
        }
        String str = (String) this.c;
        if (TextUtils.isEmpty(str)) {
            wtd.h("BillingClient", "Please provide a valid product type.");
            fj0 fj0Var2 = pwd.d;
            ti0Var.y(50, 9, fj0Var2);
            a59 a59Var2 = (a59) this.b;
            srd srdVar2 = esd.b;
            a59Var2.a(fj0Var2, mud.e);
            return null;
        }
        wtd.g("BillingClient", "Querying owned items, item type: ".concat(str));
        ArrayList arrayList2 = new ArrayList();
        boolean z = ti0Var.n;
        ti0Var.x.getClass();
        ti0Var.x.getClass();
        long longValue = ti0Var.A.longValue();
        Bundle bundle = new Bundle();
        wtd.b(bundle, ti0Var.c, ti0Var.d, longValue);
        int i3 = 1;
        if (z) {
            bundle.putBoolean("enablePendingPurchases", true);
        }
        String str2 = null;
        while (true) {
            try {
                synchronized (ti0Var.a) {
                    try {
                        eldVar = ti0Var.i;
                    } catch (Throwable th) {
                        th = th;
                        exc = exc2;
                        while (true) {
                            try {
                                try {
                                    throw th;
                                } catch (DeadObjectException e) {
                                    e = e;
                                    x = ti0Var.x(pwd.h, 52, "Got exception trying to get purchases try to reconnect", e);
                                    arrayList = (ArrayList) x.b;
                                    a59 a59Var3 = (a59) this.b;
                                    fj0 fj0Var3 = (fj0) x.c;
                                    if (arrayList != null) {
                                    }
                                    return exc;
                                } catch (Exception e2) {
                                    e = e2;
                                    x = ti0Var.x(pwd.f, 52, "Got exception trying to get purchases try to reconnect", e);
                                    arrayList = (ArrayList) x.b;
                                    a59 a59Var32 = (a59) this.b;
                                    fj0 fj0Var32 = (fj0) x.c;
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
                if (eldVar == null) {
                    break;
                }
                if (ti0Var.n) {
                    d0 = ((tkd) eldVar).d0(ti0Var.w ? 26 : ti0Var.v ? 24 : ti0Var.s ? 19 : i2, ti0Var.g.getPackageName(), str, str2, bundle);
                } else {
                    d0 = ((tkd) eldVar).c0(ti0Var.g.getPackageName(), str, str2);
                }
                fj0 fj0Var4 = pwd.f;
                if (d0 == null) {
                    wtd.h("BillingClient", "getPurchase() got null owned items list");
                    i = 54;
                } else {
                    int a2 = wtd.a("BillingClient", d0);
                    String f = wtd.f("BillingClient", d0);
                    h1 a3 = fj0.a();
                    a3.a = a2;
                    a3.c = f;
                    a = a3.a();
                    if (a2 != 0) {
                        wtd.h("BillingClient", "getPurchase() failed. Response code: " + a2);
                        i = 23;
                    } else if (d0.containsKey("INAPP_PURCHASE_ITEM_LIST") && d0.containsKey("INAPP_PURCHASE_DATA_LIST") && d0.containsKey("INAPP_DATA_SIGNATURE_LIST")) {
                        ArrayList<String> stringArrayList = d0.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                        ArrayList<String> stringArrayList2 = d0.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                        ArrayList<String> stringArrayList3 = d0.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                        if (stringArrayList == null) {
                            wtd.h("BillingClient", "Bundle returned from getPurchase() contains null SKUs list.");
                            i = 56;
                        } else if (stringArrayList2 == null) {
                            wtd.h("BillingClient", "Bundle returned from getPurchase() contains null purchases list.");
                            i = 57;
                        } else if (stringArrayList3 == null) {
                            wtd.h("BillingClient", "Bundle returned from getPurchase() contains null signatures list.");
                            i = 58;
                        } else {
                            a = pwd.g;
                            i = i3;
                        }
                    } else {
                        wtd.h("BillingClient", "Bundle returned from getPurchase() doesn't contain required fields.");
                        i = 55;
                    }
                    if (a == pwd.g) {
                        x = ti0Var.x(a, i, "Purchase bundle invalid", exc2);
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
                        wtd.g("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList4.get(i4))));
                        try {
                            Purchase purchase = new Purchase(str3, str4);
                            if (TextUtils.isEmpty(purchase.b())) {
                                wtd.h("BillingClient", "BUG: empty/null token!");
                                z2 = true;
                            }
                            arrayList2.add(purchase);
                            i4++;
                            stringArrayList4 = arrayList3;
                        } catch (JSONException e3) {
                            x = ti0Var.x(pwd.f, 51, "Got an exception trying to decode the purchase!", e3);
                        }
                    }
                    if (z2) {
                        i2 = 9;
                        ti0Var.y(26, 9, fj0Var4);
                    } else {
                        i2 = 9;
                    }
                    str2 = d0.getString("INAPP_CONTINUATION_TOKEN");
                    wtd.g("BillingClient", "Continuation token: ".concat(String.valueOf(str2)));
                    if (TextUtils.isEmpty(str2)) {
                        x = new dkb(pwd.g, arrayList2, (byte) 18);
                        break;
                    }
                    exc2 = exc;
                    i3 = 1;
                }
                a = fj0Var4;
                if (a == pwd.g) {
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
        a59 a59Var322 = (a59) this.b;
        fj0 fj0Var322 = (fj0) x.c;
        if (arrayList != null) {
            a59Var322.a(fj0Var322, arrayList);
        } else {
            srd srdVar3 = esd.b;
            a59Var322.a(fj0Var322, mud.e);
        }
        return exc;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Bundle c;
        eld eldVar;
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
                ti0 ti0Var = (ti0) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                try {
                    synchronized (ti0Var.a) {
                        eldVar = ti0Var.i;
                    }
                    if (eldVar == null) {
                        return wtd.c(pwd.h, rt7.r1);
                    }
                    return ((tkd) eldVar).a0(ti0Var.g.getPackageName(), str, str2);
                } catch (DeadObjectException e) {
                    fj0 fj0Var = pwd.h;
                    String a = xvd.a(e);
                    c = wtd.c(fj0Var, 5);
                    if (a != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a);
                    }
                    return c;
                } catch (Exception e2) {
                    fj0 fj0Var2 = pwd.f;
                    String a2 = xvd.a(e2);
                    c = wtd.c(fj0Var2, 5);
                    if (a2 != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                    }
                    return c;
                }
        }
    }

    public /* synthetic */ nhd(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
