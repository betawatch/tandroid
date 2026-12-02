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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class afd implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public afd(fi0 fi0Var, a39 a39Var, String str) {
        this.a = (byte) 3;
        this.b = a39Var;
        this.c = str;
        Objects.requireNonNull(fi0Var);
        this.d = fi0Var;
    }

    private final Object a() {
        qid qidVar;
        int readInt;
        String str;
        fi0 fi0Var = (fi0) this.b;
        qu2 qu2Var = (qu2) this.c;
        pu2 pu2Var = (pu2) this.d;
        if (!fi0Var.n()) {
            ri0 ri0Var = bud.h;
            fi0Var.y(2, 4, ri0Var);
            qu2Var.d(ri0Var);
            return null;
        }
        String str2 = pu2Var.a;
        try {
            hrd.g("BillingClient", "Consuming purchase with token: ".concat(str2));
            synchronized (fi0Var.a) {
                qidVar = fi0Var.i;
            }
            if (qidVar == null) {
                fi0Var.g(qu2Var, str2, bud.h, or7.r1, "Service has been reset to null.", null);
                return null;
            }
            boolean z = fi0Var.n;
            Context context = fi0Var.g;
            if (z) {
                String packageName = context.getPackageName();
                boolean z2 = fi0Var.n;
                String str3 = fi0Var.c;
                String str4 = fi0Var.d;
                long longValue = fi0Var.A.longValue();
                Bundle bundle = new Bundle();
                if (z2) {
                    hrd.b(bundle, str3, str4, longValue);
                }
                Bundle Z = ((fid) qidVar).Z(packageName, str2, bundle);
                readInt = Z.getInt("RESPONSE_CODE");
                str = hrd.f("BillingClient", Z);
            } else {
                String packageName2 = context.getPackageName();
                fid fidVar = (fid) qidVar;
                Parcel X = fidVar.X();
                X.writeInt(3);
                X.writeString(packageName2);
                X.writeString(str2);
                Parcel Y = fidVar.Y(X, 5);
                readInt = Y.readInt();
                Y.recycle();
                str = "";
            }
            ri0 a = bud.a(readInt, str);
            if (readInt == 0) {
                hrd.g("BillingClient", "Successfully consumed purchase.");
                qu2Var.d(a);
                return null;
            }
            fi0Var.g(qu2Var, str2, a, 23, "Error consuming purchase with token. Response code: " + readInt, null);
            return null;
        } catch (DeadObjectException e) {
            fi0Var.g(qu2Var, str2, bud.h, 29, "Error consuming purchase!", e);
            return null;
        } catch (Exception e2) {
            fi0Var.g(qu2Var, str2, bud.f, 29, "Error consuming purchase!", e2);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x00ab, code lost:
    
        r0 = r1.s(bud.h, or7.r1, "Service has been reset to null.", r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object b() {
        jp jpVar;
        int i;
        qid qidVar;
        int i2;
        int i3;
        fi0 fi0Var = (fi0) this.b;
        ng0 ng0Var = (ng0) this.c;
        ru8 ru8Var = (ru8) this.d;
        Exception exc = null;
        if (!fi0Var.n()) {
            ri0 ri0Var = bud.h;
            fi0Var.y(2, 7, ri0Var);
            dpd dpdVar = ppd.b;
            ((mi0) ng0Var.b).f(ri0Var, xrd.e);
            return null;
        }
        if (!fi0Var.r) {
            hrd.h("BillingClient", "Querying product details is not supported.");
            ri0 ri0Var2 = bud.m;
            fi0Var.y(20, 7, ri0Var2);
            dpd dpdVar2 = ppd.b;
            ((mi0) ng0Var.b).f(ri0Var2, xrd.e);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i4 = 0;
        String str = ((d59) ((ppd) ru8Var.b).get(0)).b;
        ppd ppdVar = (ppd) ru8Var.b;
        int size = ppdVar.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                jpVar = new jp(0, "", arrayList, arrayList2);
                break;
            }
            int i6 = i5 + 20;
            ArrayList arrayList3 = new ArrayList(ppdVar.subList(i5, i6 > size ? size : i6));
            ArrayList<String> arrayList4 = new ArrayList<>();
            int size2 = arrayList3.size();
            for (int i7 = i4; i7 < size2; i7++) {
                arrayList4.add(((d59) arrayList3.get(i7)).a);
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ITEM_ID_LIST", arrayList4);
            String str2 = fi0Var.c;
            bundle.putString("playBillingLibraryVersion", str2);
            try {
                synchronized (fi0Var.a) {
                    try {
                        qidVar = fi0Var.i;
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
                if (qidVar == null) {
                    break;
                }
                if (fi0Var.s) {
                    fi0Var.x.getClass();
                }
                fi0Var.g.getPackageName();
                fi0Var.g.getPackageName();
                fi0Var.g.getPackageName();
                fi0Var.g.getPackageName();
                i = 43;
                try {
                    Bundle e0 = ((fid) qidVar).e0(true != fi0Var.t ? 17 : 20, fi0Var.g.getPackageName(), str, bundle, hrd.d(str2, fi0Var.d, arrayList3, new bfd(), fi0Var.A.longValue()));
                    if (e0 == null) {
                        jpVar = fi0Var.s(bud.n, 44, "queryProductDetailsAsync got empty product details response.", null);
                        break;
                    }
                    if (e0.containsKey("DETAILS_LIST")) {
                        ArrayList<String> stringArrayList = e0.getStringArrayList("DETAILS_LIST");
                        if (stringArrayList == null) {
                            jpVar = fi0Var.s(bud.n, 46, "queryProductDetailsAsync got null response list", null);
                            break;
                        }
                        ArrayList arrayList5 = new ArrayList();
                        int size3 = stringArrayList.size();
                        int i8 = 0;
                        while (i8 < size3) {
                            try {
                                pt8 pt8Var = new pt8(stringArrayList.get(i8));
                                hrd.g("BillingClient", "Got product details: ".concat(pt8Var.toString()));
                                arrayList5.add(pt8Var);
                                i8++;
                                ppdVar = ppdVar;
                            } catch (JSONException e) {
                                jpVar = fi0Var.s(bud.a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e);
                            }
                        }
                        ppd ppdVar2 = ppdVar;
                        ArrayList<String> stringArrayList2 = e0.getStringArrayList("UNFETCHED_PRODUCT_LIST");
                        try {
                            ArrayList arrayList6 = new ArrayList();
                            if (stringArrayList2 != null) {
                                int size4 = stringArrayList2.size();
                                int i9 = 0;
                                while (i9 < size4) {
                                    String str3 = stringArrayList2.get(i9);
                                    i9++;
                                    jec jecVar = new jec(str3);
                                    hrd.g("BillingClient", "Got unfetchedProduct: ".concat(jecVar.toString()));
                                    arrayList6.add(jecVar);
                                }
                            } else {
                                int size5 = arrayList3.size();
                                int i10 = 0;
                                while (i10 < size5) {
                                    Object obj = arrayList3.get(i10);
                                    i10++;
                                    d59 d59Var = (d59) obj;
                                    int size6 = arrayList5.size();
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 >= size6) {
                                            i2 = size5;
                                            i3 = size;
                                            arrayList6.add(new jec(new JSONObject().put("productId", d59Var.a).put(TeXSymbolParser.TYPE_ATTR, d59Var.b).put("statusCode", 0).toString()));
                                            break;
                                        }
                                        Object obj2 = arrayList5.get(i11);
                                        i11++;
                                        pt8 pt8Var2 = (pt8) obj2;
                                        i2 = size5;
                                        i3 = size;
                                        if (!d59Var.a.equals(pt8Var2.c) || !d59Var.b.equals(pt8Var2.d)) {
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
                            ppdVar = ppdVar2;
                            size = size;
                            exc = null;
                            i4 = 0;
                        } catch (JSONException e2) {
                            jpVar = fi0Var.s(bud.a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode UnfetchedProduct. \n Exception: ", e2);
                        }
                    } else {
                        int a = hrd.a("BillingClient", e0);
                        String f = hrd.f("BillingClient", e0);
                        jpVar = a != 0 ? fi0Var.s(bud.a(a, f), 23, nm9.j(a, "getSkuDetails() failed for queryProductDetailsAsync. Response code: "), null) : fi0Var.s(bud.a(6, f), 45, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.", null);
                    }
                } catch (DeadObjectException e3) {
                    e = e3;
                    jpVar = fi0Var.s(bud.h, i, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                    ((mi0) ng0Var.b).f(bud.a(jpVar.b, (String) jpVar.d), (ArrayList) jpVar.c);
                    return null;
                } catch (Exception e4) {
                    e = e4;
                    jpVar = fi0Var.s(bud.f, i, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                    ((mi0) ng0Var.b).f(bud.a(jpVar.b, (String) jpVar.d), (ArrayList) jpVar.c);
                    return null;
                }
            } catch (DeadObjectException e5) {
                e = e5;
                i = 43;
            } catch (Exception e6) {
                e = e6;
            }
        }
        ((mi0) ng0Var.b).f(bud.a(jpVar.b, (String) jpVar.d), (ArrayList) jpVar.c);
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x0088, code lost:
    
        r0 = r2.x(bud.h, or7.r1, "Service has been reset to null", r3);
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
        qob x;
        ArrayList arrayList;
        qid qidVar;
        Bundle d0;
        ri0 a;
        int i;
        fi0 fi0Var = (fi0) this.d;
        Exception exc2 = null;
        int i2 = 9;
        if (!fi0Var.n()) {
            ri0 ri0Var = bud.h;
            fi0Var.y(2, 9, ri0Var);
            a39 a39Var = (a39) this.b;
            dpd dpdVar = ppd.b;
            a39Var.a(ri0Var, xrd.e);
            return null;
        }
        String str = (String) this.c;
        if (TextUtils.isEmpty(str)) {
            hrd.h("BillingClient", "Please provide a valid product type.");
            ri0 ri0Var2 = bud.d;
            fi0Var.y(50, 9, ri0Var2);
            a39 a39Var2 = (a39) this.b;
            dpd dpdVar2 = ppd.b;
            a39Var2.a(ri0Var2, xrd.e);
            return null;
        }
        hrd.g("BillingClient", "Querying owned items, item type: ".concat(str));
        ArrayList arrayList2 = new ArrayList();
        boolean z = fi0Var.n;
        fi0Var.x.getClass();
        fi0Var.x.getClass();
        long longValue = fi0Var.A.longValue();
        Bundle bundle = new Bundle();
        hrd.b(bundle, fi0Var.c, fi0Var.d, longValue);
        int i3 = 1;
        if (z) {
            bundle.putBoolean("enablePendingPurchases", true);
        }
        String str2 = null;
        while (true) {
            try {
                synchronized (fi0Var.a) {
                    try {
                        qidVar = fi0Var.i;
                    } catch (Throwable th) {
                        th = th;
                        exc = exc2;
                        while (true) {
                            try {
                                try {
                                    throw th;
                                } catch (DeadObjectException e) {
                                    e = e;
                                    x = fi0Var.x(bud.h, 52, "Got exception trying to get purchases try to reconnect", e);
                                    arrayList = (ArrayList) x.b;
                                    a39 a39Var3 = (a39) this.b;
                                    ri0 ri0Var3 = (ri0) x.c;
                                    if (arrayList != null) {
                                    }
                                    return exc;
                                } catch (Exception e2) {
                                    e = e2;
                                    x = fi0Var.x(bud.f, 52, "Got exception trying to get purchases try to reconnect", e);
                                    arrayList = (ArrayList) x.b;
                                    a39 a39Var32 = (a39) this.b;
                                    ri0 ri0Var32 = (ri0) x.c;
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
                if (qidVar == null) {
                    break;
                }
                if (fi0Var.n) {
                    d0 = ((fid) qidVar).d0(fi0Var.w ? 26 : fi0Var.v ? 24 : fi0Var.s ? 19 : i2, fi0Var.g.getPackageName(), str, str2, bundle);
                } else {
                    d0 = ((fid) qidVar).c0(fi0Var.g.getPackageName(), str, str2);
                }
                ri0 ri0Var4 = bud.f;
                if (d0 == null) {
                    hrd.h("BillingClient", "getPurchase() got null owned items list");
                    i = 54;
                } else {
                    int a2 = hrd.a("BillingClient", d0);
                    String f = hrd.f("BillingClient", d0);
                    h1 a3 = ri0.a();
                    a3.a = a2;
                    a3.c = f;
                    a = a3.a();
                    if (a2 != 0) {
                        hrd.h("BillingClient", "getPurchase() failed. Response code: " + a2);
                        i = 23;
                    } else if (d0.containsKey("INAPP_PURCHASE_ITEM_LIST") && d0.containsKey("INAPP_PURCHASE_DATA_LIST") && d0.containsKey("INAPP_DATA_SIGNATURE_LIST")) {
                        ArrayList<String> stringArrayList = d0.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                        ArrayList<String> stringArrayList2 = d0.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                        ArrayList<String> stringArrayList3 = d0.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                        if (stringArrayList == null) {
                            hrd.h("BillingClient", "Bundle returned from getPurchase() contains null SKUs list.");
                            i = 56;
                        } else if (stringArrayList2 == null) {
                            hrd.h("BillingClient", "Bundle returned from getPurchase() contains null purchases list.");
                            i = 57;
                        } else if (stringArrayList3 == null) {
                            hrd.h("BillingClient", "Bundle returned from getPurchase() contains null signatures list.");
                            i = 58;
                        } else {
                            a = bud.g;
                            i = i3;
                        }
                    } else {
                        hrd.h("BillingClient", "Bundle returned from getPurchase() doesn't contain required fields.");
                        i = 55;
                    }
                    if (a == bud.g) {
                        x = fi0Var.x(a, i, "Purchase bundle invalid", exc2);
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
                        hrd.g("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList4.get(i4))));
                        try {
                            Purchase purchase = new Purchase(str3, str4);
                            if (TextUtils.isEmpty(purchase.b())) {
                                hrd.h("BillingClient", "BUG: empty/null token!");
                                z2 = true;
                            }
                            arrayList2.add(purchase);
                            i4++;
                            stringArrayList4 = arrayList3;
                        } catch (JSONException e3) {
                            x = fi0Var.x(bud.f, 51, "Got an exception trying to decode the purchase!", e3);
                        }
                    }
                    if (z2) {
                        i2 = 9;
                        fi0Var.y(26, 9, ri0Var4);
                    } else {
                        i2 = 9;
                    }
                    str2 = d0.getString("INAPP_CONTINUATION_TOKEN");
                    hrd.g("BillingClient", "Continuation token: ".concat(String.valueOf(str2)));
                    if (TextUtils.isEmpty(str2)) {
                        x = new qob(bud.g, arrayList2, (byte) 16);
                        break;
                    }
                    exc2 = exc;
                    i3 = 1;
                }
                a = ri0Var4;
                if (a == bud.g) {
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
        a39 a39Var322 = (a39) this.b;
        ri0 ri0Var322 = (ri0) x.c;
        if (arrayList != null) {
            a39Var322.a(ri0Var322, arrayList);
        } else {
            dpd dpdVar3 = ppd.b;
            a39Var322.a(ri0Var322, xrd.e);
        }
        return exc;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Bundle c;
        qid qidVar;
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
                fi0 fi0Var = (fi0) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                try {
                    synchronized (fi0Var.a) {
                        qidVar = fi0Var.i;
                    }
                    if (qidVar == null) {
                        return hrd.c(bud.h, or7.r1);
                    }
                    return ((fid) qidVar).a0(fi0Var.g.getPackageName(), str, str2);
                } catch (DeadObjectException e) {
                    ri0 ri0Var = bud.h;
                    String a = jtd.a(e);
                    c = hrd.c(ri0Var, 5);
                    if (a != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a);
                    }
                    return c;
                } catch (Exception e2) {
                    ri0 ri0Var2 = bud.f;
                    String a2 = jtd.a(e2);
                    c = hrd.c(ri0Var2, 5);
                    if (a2 != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                    }
                    return c;
                }
        }
    }

    public /* synthetic */ afd(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
