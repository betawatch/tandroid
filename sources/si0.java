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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class si0 extends ozd {
    public final Long A;
    public final xld B;
    public final String c;
    public final String d;
    public volatile dj0 f;
    public final Context g;
    public final pib h;
    public volatile ojd i;
    public volatile god j;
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
    public final khe x;
    public final boolean y;
    public ExecutorService z;
    public final Object a = new Object();
    public volatile byte b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int l = 0;

    public si0(khe kheVar, Context context, aj0 aj0Var, ak akVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = lmd.a;
        this.c = "8.0.0";
        String w = w();
        this.d = w;
        this.g = context.getApplicationContext();
        hwe x = swe.x();
        x.b();
        swe.v((swe) x.b);
        if (w != null) {
            x.b();
            swe.w((swe) x.b, w);
        }
        String packageName = this.g.getPackageName();
        x.b();
        swe.t((swe) x.b, packageName);
        x.b();
        swe.q((swe) x.b, nextLong);
        x.b();
        swe.u((swe) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        swe.n((swe) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            swe.o((swe) x.b, i2);
        } catch (Throwable th) {
            gsd.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new pib(this.g, (swe) x.a());
        if (aj0Var == null) {
            gsd.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new dj0(this.g, aj0Var, this.h);
        this.x = kheVar;
        this.y = false;
        this.g.getPackageName();
    }

    public static Future f(Callable callable, long j, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future submit = executorService.submit(callable);
            handler.postDelayed(new cxd(submit, runnable, (byte) 14), (long) (j * 0.95d));
            return submit;
        } catch (Exception e) {
            gsd.i("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    public static void p(si0 si0Var, int i) {
        if (i != 0) {
            si0Var.k(0);
            return;
        }
        synchronized (si0Var.a) {
            if (si0Var.b == 3) {
                return;
            }
            si0Var.k(2);
            dj0 dj0Var = si0Var.f != null ? si0Var.f : null;
            if (dj0Var != null) {
                boolean z = si0Var.u;
                IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                dj0Var.b = z;
                omf omfVar = (omf) dj0Var.f;
                Context context = (Context) dj0Var.a;
                omfVar.a(context, intentFilter2);
                boolean z2 = dj0Var.b;
                omf omfVar2 = (omf) dj0Var.e;
                if (z2) {
                    omfVar2.b(context, intentFilter);
                } else {
                    omfVar2.a(context, intentFilter);
                }
            }
        }
    }

    public static /* bridge */ /* synthetic */ boolean q(si0 si0Var) {
        boolean z;
        synchronized (si0Var.a) {
            z = si0Var.b == 1;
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

    public final void A(int i, int i2, ej0 ej0Var, String str) {
        try {
            int i3 = hud.a;
            h(hud.b(i, i2, ej0Var, str, kve.b));
        } catch (Throwable th) {
            gsd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void B(int i, ej0 ej0Var, long j, boolean z) {
        try {
            int i2 = hud.a;
            try {
                this.h.B(hud.b(i, 2, ej0Var, null, kve.b), this.l, j, z);
            } catch (Throwable th) {
                gsd.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            gsd.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void C(int i, ej0 ej0Var, String str, long j, boolean z) {
        try {
            int i2 = hud.a;
            try {
                this.h.B(hud.b(i, 2, ej0Var, str, kve.b), this.l, j, z);
            } catch (Throwable th) {
                gsd.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            gsd.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void D(ej0 ej0Var) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new ov4((Object) this, (Object) ej0Var, (byte) 16));
    }

    public void a(iv2 iv2Var, jv2 jv2Var) {
        if (f(new yfd(this, jv2Var, iv2Var, (byte) 1), 30000L, new ov4(this, jv2Var, iv2Var), r(), e()) == null) {
            ej0 u = u();
            y(25, 4, u);
            jv2Var.d(u);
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
    /* JADX WARN: Type inference failed for: r16v2, types: [ej0] */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r4v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v55, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v26, types: [android.os.BaseBundle, android.os.Bundle] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ej0 b(Activity activity, final dj0 dj0Var) {
        boolean z;
        int i;
        ?? r16;
        String str;
        long j;
        boolean z2;
        String str2;
        ej0 ej0Var;
        bu8 bu8Var;
        ej0 ej0Var2;
        ej0 a;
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
        if (this.f == null || ((aj0) this.f.c) == null) {
            ej0 ej0Var3 = zud.o;
            z(12, ej0Var3, nextLong);
            return ej0Var3;
        }
        try {
            hyd v = v(1);
            TimeUnit.MILLISECONDS.getClass();
            int i4 = ((ej0) ((wxd) v).a).a;
            if (i4 == 0) {
                gsd.g("BillingClient", "Reconnection succeeded with result: " + i4);
            } else {
                gsd.h("BillingClient", "Reconnection failed with result: " + i4);
            }
        } catch (Exception e) {
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            gsd.i("BillingClient", "Error during reconnection attempt: ", e);
        }
        if (!o()) {
            ej0 ej0Var4 = zud.h;
            z(2, ej0Var4, nextLong);
            D(ej0Var4);
            return ej0Var4;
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
        arrayList.addAll((ArrayList) dj0Var.f);
        oqd oqdVar = (oqd) dj0Var.e;
        Iterator it = arrayList.iterator();
        if ((it.hasNext() ? it.next() : null) != null) {
            qkc.c();
            return null;
        }
        cqd cqdVar = (cqd) oqdVar.iterator();
        bj0 bj0Var = (bj0) (cqdVar.hasNext() ? cqdVar.next() : null);
        fu8 fu8Var = bj0Var.a;
        String str5 = fu8Var.c;
        String str6 = fu8Var.d;
        if (str6.equals("subs") && !this.k) {
            gsd.h("BillingClient", "Current client doesn't support subscriptions.");
            ej0 ej0Var5 = zud.j;
            B(9, ej0Var5, nextLong, z);
            D(ej0Var5);
            return ej0Var5;
        }
        if (((String) dj0Var.a) == null && ((String) dj0Var.c) == null) {
            cj0 cj0Var = (cj0) dj0Var.d;
            cj0Var.getClass();
            if (cj0Var.a == 0 && !dj0Var.b) {
                oqd oqdVar2 = (oqd) dj0Var.e;
                if (oqdVar2 != null) {
                    int size = oqdVar2.size();
                    r16 = 0;
                    for (int i5 = i; i5 < size; i5++) {
                    }
                } else {
                    r16 = 0;
                }
                if (arrayList.size() <= 1 && !this.q) {
                    gsd.h("BillingClient", "Current client doesn't support multi-item purchases.");
                    ej0 ej0Var6 = zud.k;
                    B(19, ej0Var6, nextLong, z);
                    D(ej0Var6);
                    return ej0Var6;
                }
                if (oqdVar.isEmpty() && !this.r) {
                    gsd.h("BillingClient", "Current client doesn't support purchases with ProductDetails.");
                    ej0 ej0Var7 = zud.m;
                    B(20, ej0Var7, nextLong, z);
                    D(ej0Var7);
                    return ej0Var7;
                }
                if (((oqd) dj0Var.e).isEmpty()) {
                    bj0 bj0Var2 = (bj0) ((oqd) dj0Var.e).get(i);
                    int i6 = 1;
                    while (true) {
                        str = str5;
                        if (i6 < ((oqd) dj0Var.e).size()) {
                            bj0 bj0Var3 = (bj0) ((oqd) dj0Var.e).get(i6);
                            int i7 = i6;
                            if (!bj0Var3.a.d.equals(bj0Var2.a.d) && !bj0Var3.a.d.equals("play_pass_subs")) {
                                a = zud.a(5, "All products should have same ProductType.");
                                break;
                            }
                            i6 = i7 + 1;
                            str5 = str;
                        } else {
                            fu8 fu8Var2 = bj0Var2.a;
                            String optString = fu8Var2.b.optString("packageName");
                            HashMap hashMap = new HashMap();
                            HashSet hashSet = new HashSet();
                            j = nextLong;
                            oqd oqdVar3 = (oqd) dj0Var.e;
                            int size2 = oqdVar3.size();
                            z2 = z;
                            int i8 = 0;
                            while (true) {
                                if (i8 < size2) {
                                    oqd oqdVar4 = oqdVar3;
                                    bj0 bj0Var4 = (bj0) oqdVar3.get(i8);
                                    int i9 = size2;
                                    fu8 fu8Var3 = bj0Var4.a;
                                    int i10 = i8;
                                    ArrayList arrayList2 = fu8Var3.h;
                                    String str7 = fu8Var3.c;
                                    if (arrayList2 != null) {
                                        str2 = str6;
                                        if (bj0Var4.b == null) {
                                            ej0Var = zud.a(5, "offerToken is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: " + str7);
                                            break;
                                        }
                                    } else {
                                        str2 = str6;
                                    }
                                    if (hashMap.containsKey(str7)) {
                                        ej0Var = zud.a(5, "ProductId can not be duplicated. Invalid product id: " + fu8Var3.c + ".");
                                        break;
                                    }
                                    hashMap.put(fu8Var3.c, bj0Var4);
                                    if (!fu8Var2.d.equals("play_pass_subs") && !fu8Var3.d.equals("play_pass_subs") && !optString.equals(fu8Var3.b.optString("packageName"))) {
                                        ej0Var = zud.a(5, "All products must have the same package name.");
                                        break;
                                    }
                                    i8 = i10 + 1;
                                    size2 = i9;
                                    oqdVar3 = oqdVar4;
                                    str6 = str2;
                                } else {
                                    str2 = str6;
                                    Iterator it2 = hashSet.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            String str8 = (String) it2.next();
                                            if (hashMap.containsKey(str8)) {
                                                ej0Var = zud.a(5, "OldProductId must not be one of the products to be purchased. Invalid old product id: " + str8 + ".");
                                                break;
                                            }
                                        } else {
                                            ArrayList arrayList3 = fu8Var2.i;
                                            String str9 = bj0Var2.b;
                                            if (str9 != null && arrayList3 != null) {
                                                int size3 = arrayList3.size();
                                                int i11 = 0;
                                                while (true) {
                                                    if (i11 >= size3) {
                                                        bu8Var = r16;
                                                        break;
                                                    }
                                                    Object obj2 = arrayList3.get(i11);
                                                    i11++;
                                                    bu8Var = (bu8) obj2;
                                                    if (str9.equals(bu8Var.d)) {
                                                        break;
                                                    }
                                                }
                                                if (bu8Var != null && bu8Var.g != null) {
                                                    ej0Var = zud.a(5, "Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay.");
                                                }
                                            }
                                            ej0Var = zud.g;
                                        }
                                    }
                                }
                            }
                            ej0Var2 = ej0Var;
                        }
                    }
                } else {
                    a = zud.g;
                    str = str5;
                }
                j = nextLong;
                z2 = z;
                ej0Var2 = a;
                str2 = str6;
                if (ej0Var2 == zud.g) {
                    B(ds7.s1, ej0Var2, j, z2);
                    D(ej0Var2);
                    return ej0Var2;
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
                    int i12 = gsd.a;
                    z3 = z8;
                    final ?? bundle = new Bundle();
                    gsd.b(bundle, str10, str11, longValue);
                    bundle.putLong("billingClientTransactionId", j5);
                    byte b = ((cj0) dj0Var.d).a;
                    if (b != 0) {
                        bundle.putInt("prorationMode", b);
                    }
                    if (!TextUtils.isEmpty((String) dj0Var.a)) {
                        bundle.putString("accountId", (String) dj0Var.a);
                    }
                    if (!TextUtils.isEmpty((String) dj0Var.c)) {
                        bundle.putString("obfuscatedProfileId", (String) dj0Var.c);
                    }
                    if (!TextUtils.isEmpty((String) ((cj0) dj0Var.d).b)) {
                        bundle.putString("oldSkuPurchaseToken", (String) ((cj0) dj0Var.d).b);
                    }
                    ((cj0) dj0Var.d).getClass();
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
                    cqd listIterator = ((oqd) dj0Var.e).listIterator(0);
                    while (listIterator.hasNext()) {
                    }
                    if (!arrayList4.isEmpty()) {
                        y0e n = f1e.n();
                        n.b();
                        f1e.o((f1e) n.b, arrayList4);
                        bundle.putByteArray("subscriptionProductReplacementParamsList", ((f1e) n.a()).a());
                    }
                    if (arrayList.isEmpty()) {
                        ArrayList arrayList5 = new ArrayList(oqdVar.size() - 1);
                        ArrayList arrayList6 = new ArrayList(oqdVar.size() - 1);
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        int i13 = 0;
                        while (i13 < oqdVar.size()) {
                            bj0 bj0Var5 = (bj0) oqdVar.get(i13);
                            fu8 fu8Var4 = bj0Var5.a;
                            long j6 = j5;
                            if (!fu8Var4.f.isEmpty()) {
                                arrayList7.add(fu8Var4.f);
                            }
                            arrayList8.add(bj0Var5.b);
                            String str12 = fu8Var4.g;
                            ArrayList arrayList11 = fu8Var4.i;
                            if (arrayList11 != null && !arrayList11.isEmpty()) {
                                ArrayList arrayList12 = fu8Var4.i;
                                int size4 = arrayList12.size();
                                int i14 = 0;
                                while (i14 < size4) {
                                    Object obj3 = arrayList12.get(i14);
                                    i14++;
                                    ArrayList arrayList13 = arrayList12;
                                    bu8 bu8Var2 = (bu8) obj3;
                                    String str13 = str12;
                                    if (!TextUtils.isEmpty(bu8Var2.f)) {
                                        str4 = bu8Var2.f;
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
                                arrayList5.add(((bj0) oqdVar.get(i13)).a.c);
                                arrayList6.add(((bj0) oqdVar.get(i13)).a.d);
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
                            throw my6.l(it3);
                        }
                        if (!arrayList14.isEmpty()) {
                            bundle.putStringArrayList("skuDetailsTokens", arrayList14);
                        }
                        if (arrayList.size() > 1) {
                            ArrayList arrayList15 = new ArrayList(arrayList.size() - 1);
                            ArrayList arrayList16 = new ArrayList(arrayList.size() - 1);
                            if (1 < arrayList.size()) {
                                arrayList.get(1).getClass();
                                qkc.c();
                                return r16;
                            }
                            bundle.putStringArrayList("additionalSkus", arrayList15);
                            bundle.putStringArrayList("additionalSkuTypes", arrayList16);
                        }
                        j2 = j5;
                    }
                    if (bundle.containsKey("SKU_OFFER_ID_TOKEN_LIST") && !this.o) {
                        ej0 ej0Var8 = zud.l;
                        B(21, ej0Var8, j2, z3);
                        D(ej0Var8);
                        return ej0Var8;
                    }
                    if (TextUtils.isEmpty(bj0Var.a.b.optString("packageName"))) {
                        z7 = false;
                    } else {
                        bundle.putString("skuPackageName", bj0Var.a.b.optString("packageName"));
                        z7 = true;
                    }
                    Intent intent = activity.getIntent();
                    if (intent == null) {
                        gsd.h("BillingClient", "Activity's intent is null.");
                    } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                        String stringExtra = intent.getStringExtra("PROXY_PACKAGE");
                        bundle.putString("proxyPackage", stringExtra);
                        try {
                            bundle.putString("proxyPackageVersion", this.g.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                        } catch (PackageManager.NameNotFoundException unused) {
                            bundle.putString("proxyPackageVersion", "package not found");
                        }
                    }
                    final int i15 = (!this.r || oqdVar.isEmpty()) ? (this.p && z7) ? 15 : this.n ? 9 : 6 : 17;
                    final String str14 = str;
                    final ?? r4 = str2;
                    f = f(new Callable(i15, str14, r4, dj0Var, bundle) { // from class: isf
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
                            ojd ojdVar;
                            si0 si0Var = si0.this;
                            byte b2 = this.b;
                            String str15 = this.c;
                            String str16 = this.d;
                            Bundle bundle2 = this.e;
                            try {
                                synchronized (si0Var.a) {
                                    ojdVar = si0Var.i;
                                }
                                if (ojdVar == null) {
                                    return gsd.c(zud.h, ds7.r1);
                                }
                                return ((djd) ojdVar).b0(b2, si0Var.g.getPackageName(), str15, str16, bundle2);
                            } catch (DeadObjectException e2) {
                                ej0 ej0Var9 = zud.h;
                                String a2 = hud.a(e2);
                                c = gsd.c(ej0Var9, 5);
                                if (a2 != null) {
                                    c.putString("ADDITIONAL_LOG_DETAILS", a2);
                                }
                                return c;
                            } catch (Exception e3) {
                                ej0 ej0Var10 = zud.f;
                                String a3 = hud.a(e3);
                                c = gsd.c(ej0Var10, 5);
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
                    f = f(new yfd(this, str, r42, (byte) 7), 5000L, null, this.e, e());
                    j3 = r42;
                    z4 = z8;
                }
                try {
                    if (f == null) {
                        try {
                            ej0 ej0Var9 = zud.b;
                            B(25, ej0Var9, j2, z3);
                            D(ej0Var9);
                            return ej0Var9;
                        } catch (CancellationException e2) {
                            e = e2;
                            j3 = j2;
                            z4 = z3;
                            gsd.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                            ej0 ej0Var10 = zud.i;
                            C(4, ej0Var10, hud.a(e), j3, z4);
                            D(ej0Var10);
                            return ej0Var10;
                        } catch (TimeoutException e3) {
                            e = e3;
                            j3 = j2;
                            z4 = z3;
                            gsd.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                            ej0 ej0Var102 = zud.i;
                            C(4, ej0Var102, hud.a(e), j3, z4);
                            D(ej0Var102);
                            return ej0Var102;
                        } catch (Exception e4) {
                            e = e4;
                            j3 = j2;
                            z4 = z3;
                            gsd.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                            ej0 ej0Var11 = zud.h;
                            C(5, ej0Var11, hud.a(e), j3, z4);
                            D(ej0Var11);
                            return ej0Var11;
                        }
                    }
                    long j7 = j2;
                    boolean z11 = z3;
                    Bundle bundle2 = (Bundle) f.get(5000L, TimeUnit.MILLISECONDS);
                    int a2 = gsd.a("BillingClient", bundle2);
                    String f2 = gsd.f("BillingClient", bundle2);
                    if (a2 == 0) {
                        Intent intent2 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
                        intent2.putExtra("BUY_INTENT", (PendingIntent) bundle2.getParcelable("BUY_INTENT"));
                        intent2.putExtra("billingClientTransactionId", j7);
                        intent2.putExtra("wasServiceAutoReconnected", z11);
                        activity.startActivity(intent2);
                        return zud.g;
                    }
                    gsd.h("BillingClient", "Unable to buy item, Error response code: " + a2);
                    ej0 a3 = zud.a(a2, f2);
                    try {
                        if (bundle2 != null) {
                            try {
                                obj = bundle2.get("LOG_REASON");
                            } catch (Throwable th) {
                                gsd.h("BillingClient", "Failed to get log reason from bundle: ".concat(String.valueOf(th.getMessage())));
                            }
                            if (obj != null) {
                                if (obj instanceof Integer) {
                                    d = ttb.d(((Integer) obj).intValue());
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
                                            gsd.h("BillingClient", "Failed to get additional log details from bundle: ".concat(String.valueOf(th2.getMessage())));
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
                                gsd.h("BillingClient", "Unexpected type for bundle log reason: " + obj.getClass().getName());
                            }
                        }
                        C(i3, a3, str3, j4, z5);
                        D(a3);
                        return a3;
                    } catch (CancellationException e5) {
                        e = e5;
                        j3 = j4;
                        z4 = z5;
                        gsd.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        ej0 ej0Var1022 = zud.i;
                        C(4, ej0Var1022, hud.a(e), j3, z4);
                        D(ej0Var1022);
                        return ej0Var1022;
                    } catch (TimeoutException e6) {
                        e = e6;
                        j3 = j4;
                        z4 = z5;
                        gsd.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        ej0 ej0Var10222 = zud.i;
                        C(4, ej0Var10222, hud.a(e), j3, z4);
                        D(ej0Var10222);
                        return ej0Var10222;
                    } catch (Exception e7) {
                        e = e7;
                        j3 = j4;
                        z4 = z5;
                        gsd.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                        ej0 ej0Var112 = zud.h;
                        C(5, ej0Var112, hud.a(e), j3, z4);
                        D(ej0Var112);
                        return ej0Var112;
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
            gsd.h("BillingClient", "Current client doesn't support extra params for buy intent.");
            ej0 ej0Var12 = zud.e;
            B(18, ej0Var12, nextLong, z);
            D(ej0Var12);
            return ej0Var12;
        }
        if (arrayList.size() <= 1) {
        }
        if (oqdVar.isEmpty()) {
        }
        if (((oqd) dj0Var.e).isEmpty()) {
        }
        j = nextLong;
        z2 = z;
        ej0Var2 = a;
        str2 = str6;
        if (ej0Var2 == zud.g) {
        }
    }

    public void c(u59 u59Var, ah0 ah0Var) {
        if (f(new yfd(this, ah0Var, u59Var, (byte) 2), 30000L, new cxd(this, ah0Var, (byte) 15), r(), e()) == null) {
            ej0 u = u();
            y(25, 7, u);
            cqd cqdVar = oqd.b;
            ((zi0) ah0Var.b).f(u, wsd.e);
        }
    }

    public void d(aj0 aj0Var) {
        l(aj0Var, 0);
    }

    public final synchronized ExecutorService e() {
        ExecutorService executorService;
        executorService = this.z;
        if (executorService == null) {
            executorService = Executors.newFixedThreadPool(gsd.a, new hv7(this));
            this.z = executorService;
        }
        return executorService;
    }

    public final void g(jv2 jv2Var, String str, ej0 ej0Var, int i, String str2, Exception exc) {
        gsd.i("BillingClient", str2, exc);
        A(i, 4, ej0Var, hud.a(exc));
        jv2Var.d(ej0Var);
    }

    public final void h(mse mseVar) {
        try {
            pib pibVar = this.h;
            int i = this.l;
            pibVar.getClass();
            try {
                hwe hweVar = (hwe) ((swe) pibVar.b).g();
                hweVar.b();
                swe.p((swe) hweVar.b, i);
                pibVar.b = (swe) hweVar.a();
                pibVar.y(mseVar);
            } catch (Throwable th) {
                gsd.i("BillingLogger", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            gsd.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void i(mte mteVar) {
        try {
            pib pibVar = this.h;
            int i = this.l;
            pibVar.getClass();
            try {
                hwe hweVar = (hwe) ((swe) pibVar.b).g();
                hweVar.b();
                swe.p((swe) hweVar.b, i);
                swe sweVar = (swe) hweVar.a();
                pibVar.b = sweVar;
                try {
                    pibVar.J(mteVar, sweVar);
                } catch (Throwable th) {
                    gsd.i("BillingLogger", "Unable to log.", th);
                }
            } catch (Throwable th2) {
                gsd.i("BillingLogger", "Unable to log.", th2);
            }
        } catch (Throwable th3) {
            gsd.i("BillingClient", "Unable to log.", th3);
        }
    }

    public final void j(int i, int i2, ej0 ej0Var) {
        try {
            int i3 = hud.a;
            ase aseVar = (ase) hud.b(i, 6, ej0Var, null, kve.b).g();
            c2f r = k2f.r();
            r.c(i2 > 0);
            r.d(i2);
            aseVar.d(r);
            h((mse) aseVar.a());
        } catch (Throwable th) {
            gsd.i("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(int i) {
        synchronized (this.a) {
            if (this.b == 3) {
                return;
            }
            byte b = this.b;
            gsd.g("BillingClient", "Setting clientState from " + (b != 0 ? b != 1 ? b != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED") + " to " + (i != 0 ? i != 1 ? i != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED"));
            this.b = i;
        }
    }

    public final void l(ti0 ti0Var, int i) {
        int i2;
        ej0 ej0Var;
        ej0 ej0Var2;
        synchronized (this.a) {
            if (o()) {
                ej0Var = t(i);
            } else {
                if (this.b == 1) {
                    gsd.h("BillingClient", "Client is already in the process of connecting to billing service.");
                    ej0Var2 = zud.c;
                    j(37, i, ej0Var2);
                } else if (this.b == 3) {
                    gsd.h("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                    ej0Var2 = zud.h;
                    j(38, i, ej0Var2);
                } else {
                    k(1);
                    if (i == 0) {
                        i = 0;
                    }
                    m();
                    gsd.g("BillingClient", "Starting in-app billing setup.");
                    this.j = new god(this, ti0Var, i);
                    sod sodVar = this.j.b;
                    sodVar.c = 0L;
                    sodVar.b = false;
                    sodVar.a();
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
                                gsd.h("BillingClient", "The device doesn't have valid Play Store.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                intent2.putExtra("playBillingLibraryVersion", this.c);
                                synchronized (this.a) {
                                    if (this.b == 2) {
                                        ej0Var = t(i);
                                    } else if (this.b != 1) {
                                        gsd.h("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                        ej0Var2 = zud.h;
                                        j(ds7.p1, i, ej0Var2);
                                    } else {
                                        god godVar = this.j;
                                        if ((i <= 0 || Build.VERSION.SDK_INT < 29) ? this.g.bindService(intent2, godVar, 1) : this.g.bindService(intent2, 1, e(), godVar)) {
                                            gsd.g("BillingClient", "Service was bonded successfully.");
                                            ej0Var = null;
                                        } else {
                                            gsd.h("BillingClient", "Connection to Billing service is blocked.");
                                            i2 = 39;
                                        }
                                    }
                                }
                            }
                        } else {
                            gsd.h("BillingClient", "The device doesn't have valid Play Store.");
                        }
                    }
                    k(0);
                    gsd.g("BillingClient", "Billing service unavailable on device.");
                    ej0 ej0Var3 = zud.a;
                    j(i2, i, ej0Var3);
                    ej0Var = ej0Var3;
                }
                ej0Var = ej0Var2;
            }
        }
        if (ej0Var != null) {
            ti0Var.a(ej0Var);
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
                        gsd.i("BillingClient", "There was an exception while unbinding service!", th);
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
        xld xldVar = this.B;
        if (xldVar == null) {
            g7d.j("ticker");
            return false;
        }
        long a = xldVar.a();
        long j = 30000;
        int i = 1;
        long j2 = 30000;
        while (i <= 3) {
            try {
            } catch (Exception e) {
                if (e instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                gsd.i("BillingClient", "Error during reconnection attempt: ", e);
            }
            if (Math.max(0L, j2) <= 0) {
                gsd.h("BillingClient", "No time remaining for reconnection attempt.");
                return o();
            }
            wxd wxdVar = (wxd) v(i);
            timeUnit.getClass();
            int i2 = ((ej0) wxdVar.a).a;
            if (i2 == 0) {
                gsd.g("BillingClient", "Reconnection succeeded with result: " + i2);
                return o();
            }
            gsd.h("BillingClient", "Reconnection failed with result: " + i2);
            j2 = j - (((xldVar.a() - a) + 0) / 1000000);
            long j3 = j;
            long pow = ((long) Math.pow(2.0d, i - 1)) * 1000;
            if (j2 < pow) {
                gsd.h("BillingClient", "Reconnection failed due to timeout limit reached.");
                return o();
            }
            if (i < 3 && pow > 0) {
                try {
                    Thread.sleep(pow);
                    j2 = j3 - (((xldVar.a() - a) + 0) / 1000000);
                } catch (InterruptedException e2) {
                    Thread.currentThread().interrupt();
                    gsd.i("BillingClient", "Error sleeping during reconnection attempt: ", e2);
                }
            }
            i++;
            j = j3;
        }
        gsd.h("BillingClient", "Max retries reached.");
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

    public final wp s(ej0 ej0Var, int i, String str, Exception exc) {
        gsd.i("BillingClient", str, exc);
        A(i, 7, ej0Var, hud.a(exc));
        return new wp(ej0Var.a, ej0Var.c, new ArrayList(), new ArrayList());
    }

    public final ej0 t(int i) {
        gsd.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        use s = mte.s();
        s.b();
        mte.r((mte) s.b, 6);
        c2f r = k2f.r();
        r.b();
        k2f.q((k2f) r.b);
        r.c(i > 0);
        r.d(i);
        s.b();
        mte.q((mte) s.b, (k2f) r.a());
        i((mte) s.a());
        return zud.g;
    }

    public final ej0 u() {
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i = 0; i < 2; i++) {
                if (this.b == iArr[i]) {
                    return zud.h;
                }
            }
            return zud.f;
        }
    }

    public final hyd v(int i) {
        gsd.g("BillingClient", "Already connected or not opted into auto reconnection.");
        return new wxd(zud.g);
    }

    public final pib x(ej0 ej0Var, int i, String str, Exception exc) {
        A(i, 9, ej0Var, hud.a(exc));
        gsd.i("BillingClient", str, exc);
        return new pib(ej0Var, null, (byte) 18);
    }

    public final void y(int i, int i2, ej0 ej0Var) {
        try {
            int i3 = hud.a;
            h(hud.b(i, i2, ej0Var, null, kve.b));
        } catch (Throwable th) {
            gsd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void z(int i, ej0 ej0Var, long j) {
        try {
            int i2 = hud.a;
            try {
                this.h.z(hud.b(i, 2, ej0Var, null, kve.b), this.l, j);
            } catch (Throwable th) {
                gsd.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            gsd.i("BillingClient", "Unable to log.", th2);
        }
    }

    public si0(khe kheVar, Context context, ak akVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = lmd.a;
        this.c = "8.0.0";
        String w = w();
        this.d = w;
        this.g = context.getApplicationContext();
        hwe x = swe.x();
        x.b();
        swe.v((swe) x.b);
        if (w != null) {
            x.b();
            swe.w((swe) x.b, w);
        }
        String packageName = this.g.getPackageName();
        x.b();
        swe.t((swe) x.b, packageName);
        x.b();
        swe.q((swe) x.b, nextLong);
        x.b();
        swe.u((swe) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        swe.n((swe) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            swe.o((swe) x.b, i2);
        } catch (Throwable th) {
            gsd.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new pib(this.g, (swe) x.a());
        gsd.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new dj0(this.g, null, this.h);
        this.x = kheVar;
        this.g.getPackageName();
    }
}
