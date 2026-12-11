// default package

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.android.billingclient.api.ProxyBillingActivity;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class ej0 extends v1e {
    public final Long A;
    public final eod B;
    public final String c;
    public final String d;
    public volatile pj0 f;
    public final Context g;
    public final qec h;
    public volatile vld i;
    public volatile mqd j;
    public boolean k;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public final rje x;
    public final boolean y;
    public ExecutorService z;
    public final Object a = new Object();
    public volatile byte b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int l = 0;

    public ej0(rje rjeVar, Context context, mj0 mj0Var, mk mkVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = sod.a;
        this.c = "8.0.0";
        String w = w();
        this.d = w;
        this.g = context.getApplicationContext();
        nye x = yye.x();
        x.b();
        yye.v((yye) x.b);
        if (w != null) {
            x.b();
            yye.w((yye) x.b, w);
        }
        String packageName = this.g.getPackageName();
        x.b();
        yye.t((yye) x.b, packageName);
        x.b();
        yye.q((yye) x.b, nextLong);
        x.b();
        yye.u((yye) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        yye.n((yye) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            yye.o((yye) x.b, i2);
        } catch (Throwable th) {
            nud.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new qec(this.g, (yye) x.a());
        if (mj0Var == null) {
            nud.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new pj0(this.g, mj0Var, this.h);
        this.x = rjeVar;
        this.y = false;
        this.g.getPackageName();
    }

    public static Future f(Callable callable, long j, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future submit = executorService.submit(callable);
            handler.postDelayed(new jzd(submit, runnable, (byte) 14), (long) (j * 0.95d));
            return submit;
        } catch (Exception e) {
            nud.i("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    public static void p(ej0 ej0Var, int i) {
        if (i != 0) {
            ej0Var.k(0);
            return;
        }
        synchronized (ej0Var.a) {
            if (ej0Var.b == 3) {
                return;
            }
            ej0Var.k(2);
            pj0 pj0Var = ej0Var.f != null ? ej0Var.f : null;
            if (pj0Var != null) {
                boolean z = ej0Var.u;
                IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                pj0Var.b = z;
                uof uofVar = (uof) pj0Var.f;
                Context context = (Context) pj0Var.a;
                uofVar.a(context, intentFilter2);
                boolean z2 = pj0Var.b;
                uof uofVar2 = (uof) pj0Var.e;
                if (z2) {
                    uofVar2.b(context, intentFilter);
                } else {
                    uofVar2.a(context, intentFilter);
                }
            }
        }
    }

    public static /* bridge */ /* synthetic */ boolean q(ej0 ej0Var) {
        boolean z;
        synchronized (ej0Var.a) {
            z = ej0Var.b == 1;
        }
        return z;
    }

    public static String w() {
        try {
            return (String) Class.forName("com.android.billingclient.ktx.BuildConfig").getField("VERSION_NAME").get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    public final void A(int i, int i2, qj0 qj0Var, String str) {
        try {
            int i3 = owd.a;
            h(owd.b(i, i2, qj0Var, str, qxe.b));
        } catch (Throwable th) {
            nud.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void B(int i, qj0 qj0Var, long j, boolean z) {
        try {
            int i2 = owd.a;
            try {
                this.h.E(owd.b(i, 2, qj0Var, null, qxe.b), this.l, j, z);
            } catch (Throwable th) {
                nud.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            nud.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void C(int i, qj0 qj0Var, String str, long j, boolean z) {
        try {
            int i2 = owd.a;
            try {
                this.h.E(owd.b(i, 2, qj0Var, str, qxe.b), this.l, j, z);
            } catch (Throwable th) {
                nud.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            nud.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void D(qj0 qj0Var) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new gw4((Object) this, (Object) qj0Var, (byte) 16));
    }

    public void a(qv2 qv2Var, rv2 rv2Var) {
        if (f(new eid(this, rv2Var, qv2Var, (byte) 1), 30000L, new gw4(this, rv2Var, qv2Var), r(), e()) == null) {
            qj0 u = u();
            y(25, 4, u);
            rv2Var.e(u);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0693  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0699 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02ef  */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2, types: [qj0] */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r4v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v55, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v26, types: [android.os.BaseBundle, android.os.Bundle] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public qj0 b(Activity activity, final pj0 pj0Var) {
        boolean z;
        int i;
        ?? r16;
        String str;
        long j;
        boolean z2;
        String str2;
        qj0 qj0Var;
        lw8 lw8Var;
        qj0 qj0Var2;
        qj0 a;
        long j2;
        boolean z3;
        Future f;
        boolean z4;
        long j3;
        Object obj;
        int d;
        int i2;
        boolean z5;
        int i3;
        long j4;
        String str3;
        boolean z6;
        String str4;
        boolean z7;
        long nextLong = new Random().nextLong();
        if (this.f == null || ((mj0) this.f.c) == null) {
            qj0 qj0Var3 = gxd.o;
            z(12, qj0Var3, nextLong);
            return qj0Var3;
        }
        try {
            n0e v = v(1);
            TimeUnit.MILLISECONDS.getClass();
            int i4 = ((qj0) ((c0e) v).a).a;
            if (i4 == 0) {
                nud.g("BillingClient", "Reconnection succeeded with result: " + i4);
            } else {
                nud.h("BillingClient", "Reconnection failed with result: " + i4);
            }
        } catch (Exception e) {
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            nud.i("BillingClient", "Error during reconnection attempt: ", e);
        }
        if (!o()) {
            qj0 qj0Var4 = gxd.h;
            z(2, qj0Var4, nextLong);
            D(qj0Var4);
            return qj0Var4;
        }
        synchronized (this.a) {
            z = false;
            if (this.j != null) {
                z = this.j.d > 0;
                i = 0;
            } else {
                i = 0;
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll((ArrayList) pj0Var.f);
        vsd vsdVar = (vsd) pj0Var.e;
        Iterator it = arrayList.iterator();
        if ((it.hasNext() ? it.next() : null) != null) {
            odc.d();
            return null;
        }
        jsd jsdVar = (jsd) vsdVar.iterator();
        nj0 nj0Var = (nj0) (jsdVar.hasNext() ? jsdVar.next() : null);
        ow8 ow8Var = nj0Var.a;
        String str5 = ow8Var.c;
        String str6 = ow8Var.d;
        if (str6.equals("subs") && !this.k) {
            nud.h("BillingClient", "Current client doesn't support subscriptions.");
            qj0 qj0Var5 = gxd.j;
            B(9, qj0Var5, nextLong, z);
            D(qj0Var5);
            return qj0Var5;
        }
        if (((String) pj0Var.a) == null && ((String) pj0Var.c) == null) {
            oj0 oj0Var = (oj0) pj0Var.d;
            oj0Var.getClass();
            if (oj0Var.a == 0 && !pj0Var.b) {
                vsd vsdVar2 = (vsd) pj0Var.e;
                if (vsdVar2 != null) {
                    int size = vsdVar2.size();
                    r16 = 0;
                    for (int i5 = i; i5 < size; i5++) {
                    }
                } else {
                    r16 = 0;
                }
                if (arrayList.size() <= 1 && !this.q) {
                    nud.h("BillingClient", "Current client doesn't support multi-item purchases.");
                    qj0 qj0Var6 = gxd.k;
                    B(19, qj0Var6, nextLong, z);
                    D(qj0Var6);
                    return qj0Var6;
                }
                if (vsdVar.isEmpty() && !this.r) {
                    nud.h("BillingClient", "Current client doesn't support purchases with ProductDetails.");
                    qj0 qj0Var7 = gxd.m;
                    B(20, qj0Var7, nextLong, z);
                    D(qj0Var7);
                    return qj0Var7;
                }
                if (((vsd) pj0Var.e).isEmpty()) {
                    nj0 nj0Var2 = (nj0) ((vsd) pj0Var.e).get(i);
                    int i6 = 1;
                    while (true) {
                        str = str5;
                        if (i6 < ((vsd) pj0Var.e).size()) {
                            nj0 nj0Var3 = (nj0) ((vsd) pj0Var.e).get(i6);
                            int i7 = i6;
                            if (!nj0Var3.a.d.equals(nj0Var2.a.d) && !nj0Var3.a.d.equals("play_pass_subs")) {
                                a = gxd.a(5, "All products should have same ProductType.");
                                break;
                            }
                            i6 = i7 + 1;
                            str5 = str;
                        } else {
                            ow8 ow8Var2 = nj0Var2.a;
                            String optString = ow8Var2.b.optString("packageName");
                            HashMap hashMap = new HashMap();
                            HashSet hashSet = new HashSet();
                            j = nextLong;
                            vsd vsdVar3 = (vsd) pj0Var.e;
                            int size2 = vsdVar3.size();
                            z2 = z;
                            int i8 = 0;
                            while (true) {
                                if (i8 < size2) {
                                    vsd vsdVar4 = vsdVar3;
                                    nj0 nj0Var4 = (nj0) vsdVar3.get(i8);
                                    int i9 = size2;
                                    ow8 ow8Var3 = nj0Var4.a;
                                    int i10 = i8;
                                    ArrayList arrayList2 = ow8Var3.h;
                                    String str7 = ow8Var3.c;
                                    if (arrayList2 != null) {
                                        str2 = str6;
                                        if (nj0Var4.b == null) {
                                            qj0Var = gxd.a(5, "offerToken is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: " + str7);
                                            break;
                                        }
                                    } else {
                                        str2 = str6;
                                    }
                                    if (hashMap.containsKey(str7)) {
                                        qj0Var = gxd.a(5, "ProductId can not be duplicated. Invalid product id: " + ow8Var3.c + ".");
                                        break;
                                    }
                                    hashMap.put(ow8Var3.c, nj0Var4);
                                    if (!ow8Var2.d.equals("play_pass_subs") && !ow8Var3.d.equals("play_pass_subs") && !optString.equals(ow8Var3.b.optString("packageName"))) {
                                        qj0Var = gxd.a(5, "All products must have the same package name.");
                                        break;
                                    }
                                    i8 = i10 + 1;
                                    size2 = i9;
                                    vsdVar3 = vsdVar4;
                                    str6 = str2;
                                } else {
                                    str2 = str6;
                                    Iterator it2 = hashSet.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            String str8 = (String) it2.next();
                                            if (hashMap.containsKey(str8)) {
                                                qj0Var = gxd.a(5, "OldProductId must not be one of the products to be purchased. Invalid old product id: " + str8 + ".");
                                                break;
                                            }
                                        } else {
                                            ArrayList arrayList3 = ow8Var2.i;
                                            String str9 = nj0Var2.b;
                                            if (str9 != null && arrayList3 != null) {
                                                int size3 = arrayList3.size();
                                                int i11 = 0;
                                                while (true) {
                                                    if (i11 >= size3) {
                                                        lw8Var = r16;
                                                        break;
                                                    }
                                                    Object obj2 = arrayList3.get(i11);
                                                    i11++;
                                                    lw8Var = (lw8) obj2;
                                                    if (str9.equals(lw8Var.d)) {
                                                        break;
                                                    }
                                                }
                                                if (lw8Var != null && lw8Var.g != null) {
                                                    qj0Var = gxd.a(5, "Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay.");
                                                }
                                            }
                                            qj0Var = gxd.g;
                                        }
                                    }
                                }
                            }
                            qj0Var2 = qj0Var;
                        }
                    }
                } else {
                    a = gxd.g;
                    str = str5;
                }
                j = nextLong;
                z2 = z;
                qj0Var2 = a;
                str2 = str6;
                if (qj0Var2 == gxd.g) {
                    B(ru7.s1, qj0Var2, j, z2);
                    D(qj0Var2);
                    return qj0Var2;
                }
                long j5 = j;
                boolean z8 = z2;
                if (this.m) {
                    boolean z9 = this.n;
                    this.x.getClass();
                    this.x.getClass();
                    boolean z10 = this.y;
                    String str10 = this.c;
                    String str11 = this.d;
                    long longValue = this.A.longValue();
                    this.g.getPackageName();
                    int i12 = nud.a;
                    z3 = z8;
                    final ?? bundle = new Bundle();
                    nud.b(bundle, str10, str11, longValue);
                    bundle.putLong("billingClientTransactionId", j5);
                    byte b = ((oj0) pj0Var.d).a;
                    if (b != 0) {
                        bundle.putInt("prorationMode", b);
                    }
                    if (!TextUtils.isEmpty((String) pj0Var.a)) {
                        bundle.putString("accountId", (String) pj0Var.a);
                    }
                    if (!TextUtils.isEmpty((String) pj0Var.c)) {
                        bundle.putString("obfuscatedProfileId", (String) pj0Var.c);
                    }
                    if (!TextUtils.isEmpty((String) ((oj0) pj0Var.d).b)) {
                        bundle.putString("oldSkuPurchaseToken", (String) ((oj0) pj0Var.d).b);
                    }
                    ((oj0) pj0Var.d).getClass();
                    if (z9) {
                        z6 = true;
                        bundle.putBoolean("enablePendingPurchases", true);
                    } else {
                        z6 = true;
                    }
                    if (z10) {
                        bundle.putBoolean("enableAlternativeBilling", z6);
                    }
                    ArrayList arrayList4 = new ArrayList();
                    jsd listIterator = ((vsd) pj0Var.e).listIterator(0);
                    while (listIterator.hasNext()) {
                    }
                    if (!arrayList4.isEmpty()) {
                        f3e n = m3e.n();
                        n.b();
                        m3e.o((m3e) n.b, arrayList4);
                        bundle.putByteArray("subscriptionProductReplacementParamsList", ((m3e) n.a()).a());
                    }
                    if (arrayList.isEmpty()) {
                        ArrayList arrayList5 = new ArrayList(vsdVar.size() - 1);
                        ArrayList arrayList6 = new ArrayList(vsdVar.size() - 1);
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        int i13 = 0;
                        while (i13 < vsdVar.size()) {
                            nj0 nj0Var5 = (nj0) vsdVar.get(i13);
                            ow8 ow8Var4 = nj0Var5.a;
                            long j6 = j5;
                            if (!ow8Var4.f.isEmpty()) {
                                arrayList7.add(ow8Var4.f);
                            }
                            arrayList8.add(nj0Var5.b);
                            String str12 = ow8Var4.g;
                            ArrayList arrayList11 = ow8Var4.i;
                            if (arrayList11 != null && !arrayList11.isEmpty()) {
                                ArrayList arrayList12 = ow8Var4.i;
                                int size4 = arrayList12.size();
                                int i14 = 0;
                                while (i14 < size4) {
                                    Object obj3 = arrayList12.get(i14);
                                    i14++;
                                    ArrayList arrayList13 = arrayList12;
                                    lw8 lw8Var2 = (lw8) obj3;
                                    String str13 = str12;
                                    if (!TextUtils.isEmpty(lw8Var2.f)) {
                                        str4 = lw8Var2.f;
                                        break;
                                    }
                                    str12 = str13;
                                    arrayList12 = arrayList13;
                                }
                            }
                            str4 = str12;
                            if (!TextUtils.isEmpty(str4)) {
                                arrayList9.add(str4);
                            }
                            if (i13 > 0) {
                                arrayList5.add(((nj0) vsdVar.get(i13)).a.c);
                                arrayList6.add(((nj0) vsdVar.get(i13)).a.d);
                            }
                            i13++;
                            j5 = j6;
                        }
                        j2 = j5;
                        bundle.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList8);
                        if (!arrayList10.isEmpty()) {
                            bundle.putIntegerArrayList("autoPayBalanceThresholdList", arrayList10);
                        }
                        if (!arrayList7.isEmpty()) {
                            bundle.putStringArrayList("skuDetailsTokens", arrayList7);
                        }
                        if (!arrayList9.isEmpty()) {
                            bundle.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList9);
                        }
                        if (!arrayList5.isEmpty()) {
                            bundle.putStringArrayList("additionalSkus", arrayList5);
                            bundle.putStringArrayList("additionalSkuTypes", arrayList6);
                        }
                    } else {
                        ArrayList arrayList14 = new ArrayList();
                        Iterator it3 = arrayList.iterator();
                        if (it3.hasNext()) {
                            throw xz6.l(it3);
                        }
                        if (!arrayList14.isEmpty()) {
                            bundle.putStringArrayList("skuDetailsTokens", arrayList14);
                        }
                        if (arrayList.size() > 1) {
                            ArrayList arrayList15 = new ArrayList(arrayList.size() - 1);
                            ArrayList arrayList16 = new ArrayList(arrayList.size() - 1);
                            if (1 < arrayList.size()) {
                                arrayList.get(1).getClass();
                                odc.d();
                                return r16;
                            }
                            bundle.putStringArrayList("additionalSkus", arrayList15);
                            bundle.putStringArrayList("additionalSkuTypes", arrayList16);
                        }
                        j2 = j5;
                    }
                    if (bundle.containsKey("SKU_OFFER_ID_TOKEN_LIST") && !this.o) {
                        qj0 qj0Var8 = gxd.l;
                        B(21, qj0Var8, j2, z3);
                        D(qj0Var8);
                        return qj0Var8;
                    }
                    if (TextUtils.isEmpty(nj0Var.a.b.optString("packageName"))) {
                        z7 = false;
                    } else {
                        bundle.putString("skuPackageName", nj0Var.a.b.optString("packageName"));
                        z7 = true;
                    }
                    Intent intent = activity.getIntent();
                    if (intent == null) {
                        nud.h("BillingClient", "Activity's intent is null.");
                    } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                        String stringExtra = intent.getStringExtra("PROXY_PACKAGE");
                        bundle.putString("proxyPackage", stringExtra);
                        try {
                            bundle.putString("proxyPackageVersion", this.g.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                        } catch (PackageManager.NameNotFoundException unused) {
                            bundle.putString("proxyPackageVersion", "package not found");
                        }
                    }
                    final int i15 = (!this.r || vsdVar.isEmpty()) ? (this.p && z7) ? 15 : this.n ? 9 : 6 : 17;
                    final String str14 = str;
                    final ?? r4 = str2;
                    f = f(new Callable(i15, str14, r4, pj0Var, bundle) { // from class: ouf
                        public final /* synthetic */ byte b;
                        public final /* synthetic */ String c;
                        public final /* synthetic */ String d;
                        public final /* synthetic */ Bundle e;

                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            this.e = bundle;
                        }

                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            Bundle c;
                            vld vldVar;
                            ej0 ej0Var = ej0.this;
                            byte b2 = this.b;
                            String str15 = this.c;
                            String str16 = this.d;
                            Bundle bundle2 = this.e;
                            try {
                                synchronized (ej0Var.a) {
                                    vldVar = ej0Var.i;
                                }
                                if (vldVar == null) {
                                    return nud.c(gxd.h, ru7.r1);
                                }
                                return ((kld) vldVar).b0(b2, ej0Var.g.getPackageName(), str15, str16, bundle2);
                            } catch (DeadObjectException e2) {
                                qj0 qj0Var9 = gxd.h;
                                String a2 = owd.a(e2);
                                c = nud.c(qj0Var9, 5);
                                if (a2 != null) {
                                    c.putString("ADDITIONAL_LOG_DETAILS", a2);
                                }
                                return c;
                            } catch (Exception e3) {
                                qj0 qj0Var10 = gxd.f;
                                String a3 = owd.a(e3);
                                c = nud.c(qj0Var10, 5);
                                if (a3 != null) {
                                    c.putString("ADDITIONAL_LOG_DETAILS", a3);
                                }
                                return c;
                            }
                        }
                    }, 5000L, null, this.e, e());
                    j3 = r4;
                    z4 = bundle;
                } else {
                    j2 = j5;
                    z3 = z8;
                    ?? r42 = str2;
                    f = f(new eid(this, str, r42, (byte) 7), 5000L, null, this.e, e());
                    j3 = r42;
                    z4 = z8;
                }
                try {
                    if (f == null) {
                        try {
                            qj0 qj0Var9 = gxd.b;
                            B(25, qj0Var9, j2, z3);
                            D(qj0Var9);
                            return qj0Var9;
                        } catch (CancellationException e2) {
                            e = e2;
                            j3 = j2;
                            z4 = z3;
                            nud.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                            qj0 qj0Var10 = gxd.i;
                            C(4, qj0Var10, owd.a(e), j3, z4);
                            D(qj0Var10);
                            return qj0Var10;
                        } catch (TimeoutException e3) {
                            e = e3;
                            j3 = j2;
                            z4 = z3;
                            nud.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                            qj0 qj0Var102 = gxd.i;
                            C(4, qj0Var102, owd.a(e), j3, z4);
                            D(qj0Var102);
                            return qj0Var102;
                        } catch (Exception e4) {
                            e = e4;
                            j3 = j2;
                            z4 = z3;
                            nud.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                            qj0 qj0Var11 = gxd.h;
                            C(5, qj0Var11, owd.a(e), j3, z4);
                            D(qj0Var11);
                            return qj0Var11;
                        }
                    }
                    long j7 = j2;
                    boolean z11 = z3;
                    Bundle bundle2 = (Bundle) f.get(5000L, TimeUnit.MILLISECONDS);
                    int a2 = nud.a("BillingClient", bundle2);
                    String f2 = nud.f("BillingClient", bundle2);
                    if (a2 == 0) {
                        Intent intent2 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
                        intent2.putExtra("BUY_INTENT", (PendingIntent) bundle2.getParcelable("BUY_INTENT"));
                        intent2.putExtra("billingClientTransactionId", j7);
                        intent2.putExtra("wasServiceAutoReconnected", z11);
                        activity.startActivity(intent2);
                        return gxd.g;
                    }
                    nud.h("BillingClient", "Unable to buy item, Error response code: " + a2);
                    qj0 a3 = gxd.a(a2, f2);
                    try {
                        if (bundle2 != null) {
                            try {
                                obj = bundle2.get("LOG_REASON");
                            } catch (Throwable th) {
                                nud.h("BillingClient", "Failed to get log reason from bundle: ".concat(String.valueOf(th.getMessage())));
                            }
                            if (obj != null) {
                                if (obj instanceof Integer) {
                                    d = gwb.d(((Integer) obj).intValue());
                                    i2 = 1;
                                    if (d == i2) {
                                        d = 23;
                                    }
                                    if (bundle2 != null) {
                                        try {
                                            String string = bundle2.getString("ADDITIONAL_LOG_DETAILS");
                                            z5 = z11;
                                            i3 = d;
                                            j4 = j7;
                                            str3 = string;
                                        } catch (Throwable th2) {
                                            nud.h("BillingClient", "Failed to get additional log details from bundle: ".concat(String.valueOf(th2.getMessage())));
                                        }
                                        C(i3, a3, str3, j4, z5);
                                        D(a3);
                                        return a3;
                                    }
                                    z5 = z11;
                                    i3 = d;
                                    j4 = j7;
                                    str3 = r16;
                                    C(i3, a3, str3, j4, z5);
                                    D(a3);
                                    return a3;
                                }
                                nud.h("BillingClient", "Unexpected type for bundle log reason: " + obj.getClass().getName());
                            }
                        }
                        C(i3, a3, str3, j4, z5);
                        D(a3);
                        return a3;
                    } catch (CancellationException e5) {
                        e = e5;
                        j3 = j4;
                        z4 = z5;
                        nud.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        qj0 qj0Var1022 = gxd.i;
                        C(4, qj0Var1022, owd.a(e), j3, z4);
                        D(qj0Var1022);
                        return qj0Var1022;
                    } catch (TimeoutException e6) {
                        e = e6;
                        j3 = j4;
                        z4 = z5;
                        nud.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        qj0 qj0Var10222 = gxd.i;
                        C(4, qj0Var10222, owd.a(e), j3, z4);
                        D(qj0Var10222);
                        return qj0Var10222;
                    } catch (Exception e7) {
                        e = e7;
                        j3 = j4;
                        z4 = z5;
                        nud.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                        qj0 qj0Var112 = gxd.h;
                        C(5, qj0Var112, owd.a(e), j3, z4);
                        D(qj0Var112);
                        return qj0Var112;
                    }
                    i2 = 1;
                    d = 1;
                    if (d == i2) {
                    }
                    if (bundle2 != null) {
                    }
                    z5 = z11;
                    i3 = d;
                    j4 = j7;
                    str3 = r16;
                } catch (CancellationException e8) {
                    e = e8;
                } catch (TimeoutException e9) {
                    e = e9;
                } catch (Exception e10) {
                    e = e10;
                }
            }
        }
        r16 = 0;
        if (!this.m) {
            nud.h("BillingClient", "Current client doesn't support extra params for buy intent.");
            qj0 qj0Var12 = gxd.e;
            B(18, qj0Var12, nextLong, z);
            D(qj0Var12);
            return qj0Var12;
        }
        if (arrayList.size() <= 1) {
        }
        if (vsdVar.isEmpty()) {
        }
        if (((vsd) pj0Var.e).isEmpty()) {
        }
        j = nextLong;
        z2 = z;
        qj0Var2 = a;
        str2 = str6;
        if (qj0Var2 == gxd.g) {
        }
    }

    public void c(fu8 fu8Var, mh0 mh0Var) {
        if (f(new eid(this, mh0Var, fu8Var, (byte) 2), 30000L, new jzd(this, mh0Var, (byte) 15), r(), e()) == null) {
            qj0 u = u();
            y(25, 7, u);
            jsd jsdVar = vsd.b;
            ((lj0) mh0Var.b).b(u, dvd.e);
        }
    }

    public void d(mj0 mj0Var) {
        l(mj0Var, 0);
    }

    public final synchronized ExecutorService e() {
        ExecutorService executorService;
        executorService = this.z;
        if (executorService == null) {
            executorService = Executors.newFixedThreadPool(nud.a, new rx7(this));
            this.z = executorService;
        }
        return executorService;
    }

    public final void g(rv2 rv2Var, String str, qj0 qj0Var, int i, String str2, Exception exc) {
        nud.i("BillingClient", str2, exc);
        A(i, 4, qj0Var, owd.a(exc));
        rv2Var.e(qj0Var);
    }

    public final void h(sue sueVar) {
        try {
            qec qecVar = this.h;
            int i = this.l;
            qecVar.getClass();
            try {
                nye nyeVar = (nye) ((yye) qecVar.b).g();
                nyeVar.b();
                yye.p((yye) nyeVar.b, i);
                qecVar.b = (yye) nyeVar.a();
                qecVar.B(sueVar);
            } catch (Throwable th) {
                nud.i("BillingLogger", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            nud.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void i(sve sveVar) {
        try {
            qec qecVar = this.h;
            int i = this.l;
            qecVar.getClass();
            try {
                nye nyeVar = (nye) ((yye) qecVar.b).g();
                nyeVar.b();
                yye.p((yye) nyeVar.b, i);
                yye yyeVar = (yye) nyeVar.a();
                qecVar.b = yyeVar;
                try {
                    qecVar.K(sveVar, yyeVar);
                } catch (Throwable th) {
                    nud.i("BillingLogger", "Unable to log.", th);
                }
            } catch (Throwable th2) {
                nud.i("BillingLogger", "Unable to log.", th2);
            }
        } catch (Throwable th3) {
            nud.i("BillingClient", "Unable to log.", th3);
        }
    }

    public final void j(int i, int i2, qj0 qj0Var) {
        try {
            int i3 = owd.a;
            gue gueVar = (gue) owd.b(i, 6, qj0Var, null, qxe.b).g();
            i4f r = q4f.r();
            r.c(i2 > 0);
            r.d(i2);
            gueVar.d(r);
            h((sue) gueVar.a());
        } catch (Throwable th) {
            nud.i("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(int i) {
        synchronized (this.a) {
            if (this.b == 3) {
                return;
            }
            byte b = this.b;
            nud.g("BillingClient", "Setting clientState from " + (b != 0 ? b != 1 ? b != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED") + " to " + (i != 0 ? i != 1 ? i != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED"));
            this.b = i;
        }
    }

    public final void l(fj0 fj0Var, int i) {
        int i2;
        qj0 qj0Var;
        qj0 qj0Var2;
        synchronized (this.a) {
            if (o()) {
                qj0Var = t(i);
            } else {
                if (this.b == 1) {
                    nud.h("BillingClient", "Client is already in the process of connecting to billing service.");
                    qj0Var2 = gxd.c;
                    j(37, i, qj0Var2);
                } else if (this.b == 3) {
                    nud.h("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                    qj0Var2 = gxd.h;
                    j(38, i, qj0Var2);
                } else {
                    k(1);
                    if (i == 0) {
                        i = 0;
                    }
                    m();
                    nud.g("BillingClient", "Starting in-app billing setup.");
                    this.j = new mqd(this, fj0Var, i);
                    yqd yqdVar = this.j.b;
                    yqdVar.c = 0L;
                    yqdVar.b = false;
                    yqdVar.a();
                    Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
                    intent.setPackage("com.android.vending");
                    List<ResolveInfo> queryIntentServices = this.g.getPackageManager().queryIntentServices(intent, 0);
                    if (queryIntentServices == null || queryIntentServices.isEmpty()) {
                        i2 = 41;
                    } else {
                        ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
                        i2 = 40;
                        if (serviceInfo != null) {
                            String str = serviceInfo.packageName;
                            String str2 = serviceInfo.name;
                            if (!Objects.equals(str, "com.android.vending") || str2 == null) {
                                nud.h("BillingClient", "The device doesn't have valid Play Store.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                intent2.putExtra("playBillingLibraryVersion", this.c);
                                synchronized (this.a) {
                                    if (this.b == 2) {
                                        qj0Var = t(i);
                                    } else if (this.b != 1) {
                                        nud.h("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                        qj0Var2 = gxd.h;
                                        j(ru7.p1, i, qj0Var2);
                                    } else {
                                        mqd mqdVar = this.j;
                                        if ((i <= 0 || Build.VERSION.SDK_INT < 29) ? this.g.bindService(intent2, mqdVar, 1) : this.g.bindService(intent2, 1, e(), mqdVar)) {
                                            nud.g("BillingClient", "Service was bonded successfully.");
                                            qj0Var = null;
                                        } else {
                                            nud.h("BillingClient", "Connection to Billing service is blocked.");
                                            i2 = 39;
                                        }
                                    }
                                }
                            }
                        } else {
                            nud.h("BillingClient", "The device doesn't have valid Play Store.");
                        }
                    }
                    k(0);
                    nud.g("BillingClient", "Billing service unavailable on device.");
                    qj0 qj0Var3 = gxd.a;
                    j(i2, i, qj0Var3);
                    qj0Var = qj0Var3;
                }
                qj0Var = qj0Var2;
            }
        }
        if (qj0Var != null) {
            fj0Var.a(qj0Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m() {
        synchronized (this.a) {
            if (this.j != null) {
                try {
                    this.g.unbindService(this.j);
                } catch (Throwable th) {
                    try {
                        nud.i("BillingClient", "There was an exception while unbinding service!", th);
                        this.i = null;
                        this.j = null;
                    } finally {
                        this.i = null;
                        this.j = null;
                    }
                }
            }
        }
    }

    public final boolean n() {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        eod eodVar = this.B;
        if (eodVar == null) {
            t8d.i("ticker");
            return false;
        }
        long a = eodVar.a();
        long j = 30000;
        int i = 1;
        long j2 = 30000;
        while (i <= 3) {
            try {
            } catch (Exception e) {
                if (e instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                nud.i("BillingClient", "Error during reconnection attempt: ", e);
            }
            if (Math.max(0L, j2) <= 0) {
                nud.h("BillingClient", "No time remaining for reconnection attempt.");
                return o();
            }
            c0e c0eVar = (c0e) v(i);
            timeUnit.getClass();
            int i2 = ((qj0) c0eVar.a).a;
            if (i2 == 0) {
                nud.g("BillingClient", "Reconnection succeeded with result: " + i2);
                return o();
            }
            nud.h("BillingClient", "Reconnection failed with result: " + i2);
            j2 = j - (((eodVar.a() - a) + 0) / 1000000);
            long j3 = j;
            long pow = ((long) Math.pow(2.0d, i - 1)) * 1000;
            if (j2 < pow) {
                nud.h("BillingClient", "Reconnection failed due to timeout limit reached.");
                return o();
            }
            if (i < 3 && pow > 0) {
                try {
                    Thread.sleep(pow);
                    j2 = j3 - (((eodVar.a() - a) + 0) / 1000000);
                } catch (InterruptedException e2) {
                    Thread.currentThread().interrupt();
                    nud.i("BillingClient", "Error sleeping during reconnection attempt: ", e2);
                }
            }
            i++;
            j = j3;
        }
        nud.h("BillingClient", "Max retries reached.");
        return o();
    }

    public final boolean o() {
        boolean z;
        synchronized (this.a) {
            z = false;
            if (this.b == 2 && this.i != null && this.j != null) {
                z = true;
            }
        }
        return z;
    }

    public final Handler r() {
        return Looper.myLooper() == null ? this.e : new Handler(Looper.myLooper());
    }

    public final jq s(qj0 qj0Var, int i, String str, Exception exc) {
        nud.i("BillingClient", str, exc);
        A(i, 7, qj0Var, owd.a(exc));
        return new jq(qj0Var.a, qj0Var.c, new ArrayList(), new ArrayList());
    }

    public final qj0 t(int i) {
        nud.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        ave s = sve.s();
        s.b();
        sve.r((sve) s.b, 6);
        i4f r = q4f.r();
        r.b();
        q4f.q((q4f) r.b);
        r.c(i > 0);
        r.d(i);
        s.b();
        sve.q((sve) s.b, (q4f) r.a());
        i((sve) s.a());
        return gxd.g;
    }

    public final qj0 u() {
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i = 0; i < 2; i++) {
                if (this.b == iArr[i]) {
                    return gxd.h;
                }
            }
            return gxd.f;
        }
    }

    public final n0e v(int i) {
        nud.g("BillingClient", "Already connected or not opted into auto reconnection.");
        return new c0e(gxd.g);
    }

    public final qec x(qj0 qj0Var, int i, String str, Exception exc) {
        A(i, 9, qj0Var, owd.a(exc));
        nud.i("BillingClient", str, exc);
        return new qec(qj0Var, null, (byte) 16);
    }

    public final void y(int i, int i2, qj0 qj0Var) {
        try {
            int i3 = owd.a;
            h(owd.b(i, i2, qj0Var, null, qxe.b));
        } catch (Throwable th) {
            nud.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void z(int i, qj0 qj0Var, long j) {
        try {
            int i2 = owd.a;
            try {
                this.h.C(owd.b(i, 2, qj0Var, null, qxe.b), this.l, j);
            } catch (Throwable th) {
                nud.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            nud.i("BillingClient", "Unable to log.", th2);
        }
    }

    public ej0(rje rjeVar, Context context, mk mkVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = sod.a;
        this.c = "8.0.0";
        String w = w();
        this.d = w;
        this.g = context.getApplicationContext();
        nye x = yye.x();
        x.b();
        yye.v((yye) x.b);
        if (w != null) {
            x.b();
            yye.w((yye) x.b, w);
        }
        String packageName = this.g.getPackageName();
        x.b();
        yye.t((yye) x.b, packageName);
        x.b();
        yye.q((yye) x.b, nextLong);
        x.b();
        yye.u((yye) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        yye.n((yye) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            yye.o((yye) x.b, i2);
        } catch (Throwable th) {
            nud.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new qec(this.g, (yye) x.a());
        nud.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new pj0(this.g, null, this.h);
        this.x = rjeVar;
        this.g.getPackageName();
    }
}
