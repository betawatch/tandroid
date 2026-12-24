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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class ej0 {
    public final Long A;
    public final std B;
    public final String c;
    public final String d;
    public volatile oj0 f;
    public final Context g;
    public final zob h;
    public volatile jrd i;
    public volatile bwd j;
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
    public final gpe x;
    public final boolean y;
    public ExecutorService z;
    public final Object a = new Object();
    public volatile byte b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int l = 0;

    public ej0(gpe gpeVar, Context context, mj0 mj0Var, nk nkVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = gud.a;
        this.c = "8.0.0";
        String v = v();
        this.d = v;
        this.g = context.getApplicationContext();
        c4f x = n4f.x();
        x.b();
        n4f.v((n4f) x.b);
        if (v != null) {
            x.b();
            n4f.w((n4f) x.b, v);
        }
        String packageName = this.g.getPackageName();
        x.b();
        n4f.t((n4f) x.b, packageName);
        x.b();
        n4f.q((n4f) x.b, nextLong);
        x.b();
        n4f.u((n4f) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        n4f.n((n4f) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            n4f.o((n4f) x.b, i2);
        } catch (Throwable th) {
            d0e.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new zob(this.g, (n4f) x.a());
        if (mj0Var == null) {
            d0e.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new oj0(this.g, mj0Var, this.h);
        this.x = gpeVar;
        this.y = false;
        this.g.getPackageName();
    }

    public static Future f(Callable callable, long j, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future submit = executorService.submit(callable);
            handler.postDelayed(new y4e(submit, runnable, (byte) 14), (long) (j * 0.95d));
            return submit;
        } catch (Exception e) {
            d0e.i("BillingClient", "Async task throws exception!", e);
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
            oj0 oj0Var = ej0Var.f != null ? ej0Var.f : null;
            if (oj0Var != null) {
                boolean z = ej0Var.u;
                IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                oj0Var.b = z;
                juf jufVar = (juf) oj0Var.f;
                Context context = (Context) oj0Var.a;
                jufVar.a(context, intentFilter2);
                boolean z2 = oj0Var.b;
                juf jufVar2 = (juf) oj0Var.e;
                if (z2) {
                    jufVar2.b(context, intentFilter);
                } else {
                    jufVar2.a(context, intentFilter);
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

    public static String v() {
        try {
            return (String) Class.forName("com.android.billingclient.ktx.BuildConfig").getField("VERSION_NAME").get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    public final void A(int i, pj0 pj0Var, long j, boolean z) {
        try {
            int i2 = e2e.a;
            try {
                this.h.G(e2e.b(i, 2, pj0Var, null, f3f.b), this.l, j, z);
            } catch (Throwable th) {
                d0e.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            d0e.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void B(int i, pj0 pj0Var, String str, long j, boolean z) {
        try {
            int i2 = e2e.a;
            try {
                this.h.G(e2e.b(i, 2, pj0Var, str, f3f.b), this.l, j, z);
            } catch (Throwable th) {
                d0e.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            d0e.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void C(pj0 pj0Var) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new dx4((Object) this, (Object) pj0Var, (byte) 16));
    }

    public void a(aw2 aw2Var, bw2 bw2Var) {
        if (f(new tnd(this, bw2Var, aw2Var, (byte) 1), 30000L, new dx4(this, bw2Var, aw2Var), r(), e()) == null) {
            pj0 u = u();
            x(25, 4, u);
            bw2Var.d(u);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0682  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0688 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02df  */
    /* JADX WARN: Type inference failed for: r4v26, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v60, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v40, types: [android.os.BaseBundle, android.os.Bundle] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public pj0 b(Activity activity, final oj0 oj0Var) {
        String str;
        long j;
        String str2;
        pj0 pj0Var;
        gz8 gz8Var;
        pj0 pj0Var2;
        HashSet hashSet;
        pj0 a;
        long j2;
        boolean z;
        Future f;
        long j3;
        Object obj;
        int d;
        int i;
        boolean z2;
        int i2;
        long j4;
        String str3;
        boolean z3;
        String str4;
        boolean z4;
        long nextLong = new Random().nextLong();
        if (this.f == null || ((mj0) this.f.c) == null) {
            pj0 pj0Var3 = w2e.o;
            y(12, pj0Var3, nextLong);
            return pj0Var3;
        }
        try {
            d0e.g("BillingClient", "Already connected or not opted into auto reconnection.");
            pj0 pj0Var4 = w2e.g;
            TimeUnit.MILLISECONDS.getClass();
            int i3 = pj0Var4.a;
            if (i3 == 0) {
                d0e.g("BillingClient", "Reconnection succeeded with result: " + i3);
            } else {
                d0e.h("BillingClient", "Reconnection failed with result: " + i3);
            }
        } catch (Exception e) {
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            d0e.i("BillingClient", "Error during reconnection attempt: ", e);
        }
        if (!o()) {
            pj0 pj0Var5 = w2e.h;
            y(2, pj0Var5, nextLong);
            C(pj0Var5);
            return pj0Var5;
        }
        synchronized (this.a) {
            if (this.j != null) {
                this.j.getClass();
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll((ArrayList) oj0Var.f);
        jyd jydVar = (jyd) oj0Var.e;
        Iterator it = arrayList.iterator();
        if ((it.hasNext() ? it.next() : null) != null) {
            gic.e();
            return null;
        }
        xxd xxdVar = (xxd) jydVar.iterator();
        nj0 nj0Var = (nj0) (xxdVar.hasNext() ? xxdVar.next() : null);
        jz8 jz8Var = nj0Var.a;
        String str5 = jz8Var.c;
        String str6 = jz8Var.d;
        if (str6.equals("subs") && !this.k) {
            d0e.h("BillingClient", "Current client doesn't support subscriptions.");
            pj0 pj0Var6 = w2e.j;
            A(9, pj0Var6, nextLong, false);
            C(pj0Var6);
            return pj0Var6;
        }
        if (((String) oj0Var.a) == null && ((String) oj0Var.c) == null) {
            syd sydVar = (syd) oj0Var.d;
            sydVar.getClass();
            if (sydVar.a == 0 && !oj0Var.b) {
                jyd jydVar2 = (jyd) oj0Var.e;
                if (jydVar2 != null) {
                    int size = jydVar2.size();
                    for (int i4 = 0; i4 < size; i4++) {
                    }
                }
                if (arrayList.size() <= 1 && !this.q) {
                    d0e.h("BillingClient", "Current client doesn't support multi-item purchases.");
                    pj0 pj0Var7 = w2e.k;
                    A(19, pj0Var7, nextLong, false);
                    C(pj0Var7);
                    return pj0Var7;
                }
                if (jydVar.isEmpty() && !this.r) {
                    d0e.h("BillingClient", "Current client doesn't support purchases with ProductDetails.");
                    pj0 pj0Var8 = w2e.m;
                    A(20, pj0Var8, nextLong, false);
                    C(pj0Var8);
                    return pj0Var8;
                }
                if (((jyd) oj0Var.e).isEmpty()) {
                    nj0 nj0Var2 = (nj0) ((jyd) oj0Var.e).get(0);
                    int i5 = 1;
                    while (i5 < ((jyd) oj0Var.e).size()) {
                        nj0 nj0Var3 = (nj0) ((jyd) oj0Var.e).get(i5);
                        str = str5;
                        if (nj0Var3.a.d.equals(nj0Var2.a.d) || nj0Var3.a.d.equals("play_pass_subs")) {
                            i5++;
                            str5 = str;
                        } else {
                            a = w2e.a(5, "All products should have same ProductType.");
                        }
                    }
                    str = str5;
                    jz8 jz8Var2 = nj0Var2.a;
                    String optString = jz8Var2.b.optString("packageName");
                    HashMap hashMap = new HashMap();
                    HashSet hashSet2 = new HashSet();
                    j = nextLong;
                    jyd jydVar3 = (jyd) oj0Var.e;
                    int size2 = jydVar3.size();
                    str2 = str6;
                    int i6 = 0;
                    while (true) {
                        if (i6 < size2) {
                            jyd jydVar4 = jydVar3;
                            nj0 nj0Var4 = (nj0) jydVar3.get(i6);
                            int i7 = size2;
                            jz8 jz8Var3 = nj0Var4.a;
                            int i8 = i6;
                            ArrayList arrayList2 = jz8Var3.h;
                            String str7 = jz8Var3.c;
                            if (arrayList2 != null) {
                                hashSet = hashSet2;
                                if (nj0Var4.b == null) {
                                    pj0Var = w2e.a(5, "offerToken is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: " + str7);
                                    break;
                                }
                            } else {
                                hashSet = hashSet2;
                            }
                            if (hashMap.containsKey(str7)) {
                                pj0Var = w2e.a(5, "ProductId can not be duplicated. Invalid product id: " + jz8Var3.c + ".");
                                break;
                            }
                            hashMap.put(jz8Var3.c, nj0Var4);
                            if (!jz8Var2.d.equals("play_pass_subs") && !jz8Var3.d.equals("play_pass_subs") && !optString.equals(jz8Var3.b.optString("packageName"))) {
                                pj0Var = w2e.a(5, "All products must have the same package name.");
                                break;
                            }
                            i6 = i8 + 1;
                            size2 = i7;
                            jydVar3 = jydVar4;
                            hashSet2 = hashSet;
                        } else {
                            Iterator it2 = hashSet2.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    String str8 = (String) it2.next();
                                    if (hashMap.containsKey(str8)) {
                                        pj0Var = w2e.a(5, "OldProductId must not be one of the products to be purchased. Invalid old product id: " + str8 + ".");
                                        break;
                                    }
                                } else {
                                    ArrayList arrayList3 = jz8Var2.i;
                                    String str9 = nj0Var2.b;
                                    if (str9 != null && arrayList3 != null) {
                                        int size3 = arrayList3.size();
                                        int i9 = 0;
                                        while (true) {
                                            if (i9 >= size3) {
                                                gz8Var = null;
                                                break;
                                            }
                                            Object obj2 = arrayList3.get(i9);
                                            i9++;
                                            gz8Var = (gz8) obj2;
                                            if (str9.equals(gz8Var.d)) {
                                                break;
                                            }
                                        }
                                        if (gz8Var != null && gz8Var.g != null) {
                                            pj0Var = w2e.a(5, "Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay.");
                                        }
                                    }
                                    pj0Var = w2e.g;
                                }
                            }
                        }
                    }
                    pj0Var2 = pj0Var;
                    if (pj0Var2 != w2e.g) {
                        A(xw7.s1, pj0Var2, j, false);
                        C(pj0Var2);
                        return pj0Var2;
                    }
                    boolean z5 = false;
                    long j5 = j;
                    if (this.m) {
                        boolean z6 = this.n;
                        this.x.getClass();
                        this.x.getClass();
                        boolean z7 = this.y;
                        String str10 = this.c;
                        String str11 = this.d;
                        long longValue = this.A.longValue();
                        this.g.getPackageName();
                        int i10 = d0e.a;
                        z = false;
                        final ?? bundle = new Bundle();
                        d0e.b(bundle, str10, str11, longValue);
                        bundle.putLong("billingClientTransactionId", j5);
                        byte b = ((syd) oj0Var.d).a;
                        if (b != 0) {
                            bundle.putInt("prorationMode", b);
                        }
                        if (!TextUtils.isEmpty((String) oj0Var.a)) {
                            bundle.putString("accountId", (String) oj0Var.a);
                        }
                        if (!TextUtils.isEmpty((String) oj0Var.c)) {
                            bundle.putString("obfuscatedProfileId", (String) oj0Var.c);
                        }
                        if (!TextUtils.isEmpty((String) ((syd) oj0Var.d).b)) {
                            bundle.putString("oldSkuPurchaseToken", (String) ((syd) oj0Var.d).b);
                        }
                        ((syd) oj0Var.d).getClass();
                        if (z6) {
                            z3 = true;
                            bundle.putBoolean("enablePendingPurchases", true);
                        } else {
                            z3 = true;
                        }
                        if (z7) {
                            bundle.putBoolean("enableAlternativeBilling", z3);
                        }
                        ArrayList arrayList4 = new ArrayList();
                        xxd listIterator = ((jyd) oj0Var.e).listIterator(0);
                        while (listIterator.hasNext()) {
                        }
                        if (!arrayList4.isEmpty()) {
                            t8e n = a9e.n();
                            n.b();
                            a9e.o((a9e) n.b, arrayList4);
                            bundle.putByteArray("subscriptionProductReplacementParamsList", ((a9e) n.a()).a());
                        }
                        if (arrayList.isEmpty()) {
                            ArrayList arrayList5 = new ArrayList(jydVar.size() - 1);
                            ArrayList arrayList6 = new ArrayList(jydVar.size() - 1);
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = new ArrayList();
                            int i11 = 0;
                            while (i11 < jydVar.size()) {
                                nj0 nj0Var5 = (nj0) jydVar.get(i11);
                                jz8 jz8Var4 = nj0Var5.a;
                                long j6 = j5;
                                if (!jz8Var4.f.isEmpty()) {
                                    arrayList7.add(jz8Var4.f);
                                }
                                arrayList8.add(nj0Var5.b);
                                String str12 = jz8Var4.g;
                                ArrayList arrayList11 = jz8Var4.i;
                                if (arrayList11 != null && !arrayList11.isEmpty()) {
                                    ArrayList arrayList12 = jz8Var4.i;
                                    int size4 = arrayList12.size();
                                    int i12 = 0;
                                    while (i12 < size4) {
                                        Object obj3 = arrayList12.get(i12);
                                        i12++;
                                        ArrayList arrayList13 = arrayList12;
                                        gz8 gz8Var2 = (gz8) obj3;
                                        String str13 = str12;
                                        if (!TextUtils.isEmpty(gz8Var2.f)) {
                                            str4 = gz8Var2.f;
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
                                if (i11 > 0) {
                                    arrayList5.add(((nj0) jydVar.get(i11)).a.c);
                                    arrayList6.add(((nj0) jydVar.get(i11)).a.d);
                                }
                                i11++;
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
                                throw j47.l(it3);
                            }
                            if (!arrayList14.isEmpty()) {
                                bundle.putStringArrayList("skuDetailsTokens", arrayList14);
                            }
                            if (arrayList.size() > 1) {
                                ArrayList arrayList15 = new ArrayList(arrayList.size() - 1);
                                ArrayList arrayList16 = new ArrayList(arrayList.size() - 1);
                                if (1 < arrayList.size()) {
                                    arrayList.get(1).getClass();
                                    gic.e();
                                    return null;
                                }
                                bundle.putStringArrayList("additionalSkus", arrayList15);
                                bundle.putStringArrayList("additionalSkuTypes", arrayList16);
                            }
                            j2 = j5;
                        }
                        if (bundle.containsKey("SKU_OFFER_ID_TOKEN_LIST") && !this.o) {
                            pj0 pj0Var9 = w2e.l;
                            A(21, pj0Var9, j2, false);
                            C(pj0Var9);
                            return pj0Var9;
                        }
                        if (TextUtils.isEmpty(nj0Var.a.b.optString("packageName"))) {
                            z4 = false;
                        } else {
                            bundle.putString("skuPackageName", nj0Var.a.b.optString("packageName"));
                            z4 = true;
                        }
                        Intent intent = activity.getIntent();
                        if (intent == null) {
                            d0e.h("BillingClient", "Activity's intent is null.");
                        } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                            String stringExtra = intent.getStringExtra("PROXY_PACKAGE");
                            bundle.putString("proxyPackage", stringExtra);
                            try {
                                bundle.putString("proxyPackageVersion", this.g.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                            } catch (PackageManager.NameNotFoundException unused) {
                                bundle.putString("proxyPackageVersion", "package not found");
                            }
                        }
                        final int i13 = (!this.r || jydVar.isEmpty()) ? (this.p && z4) ? 15 : this.n ? 9 : 6 : 17;
                        final String str14 = str;
                        final ?? r4 = str2;
                        f = f(new Callable(i13, str14, r4, oj0Var, bundle) { // from class: d0g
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
                                jrd jrdVar;
                                ej0 ej0Var = ej0.this;
                                byte b2 = this.b;
                                String str15 = this.c;
                                String str16 = this.d;
                                Bundle bundle2 = this.e;
                                try {
                                    synchronized (ej0Var.a) {
                                        jrdVar = ej0Var.i;
                                    }
                                    if (jrdVar == null) {
                                        return d0e.c(xw7.r1, w2e.h);
                                    }
                                    return ((yqd) jrdVar).b0(b2, ej0Var.g.getPackageName(), str15, str16, bundle2);
                                } catch (DeadObjectException e2) {
                                    pj0 pj0Var10 = w2e.h;
                                    String a2 = e2e.a(e2);
                                    c = d0e.c(5, pj0Var10);
                                    if (a2 != null) {
                                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                                    }
                                    return c;
                                } catch (Exception e3) {
                                    pj0 pj0Var11 = w2e.f;
                                    String a3 = e2e.a(e3);
                                    c = d0e.c(5, pj0Var11);
                                    if (a3 != null) {
                                        c.putString("ADDITIONAL_LOG_DETAILS", a3);
                                    }
                                    return c;
                                }
                            }
                        }, 5000L, null, this.e, e());
                        j3 = r4;
                        z5 = bundle;
                    } else {
                        j2 = j5;
                        z = false;
                        ?? r42 = str2;
                        f = f(new tnd(this, str, r42, (byte) 7), 5000L, null, this.e, e());
                        j3 = r42;
                    }
                    try {
                        if (f == null) {
                            try {
                                pj0 pj0Var10 = w2e.b;
                                A(25, pj0Var10, j2, z);
                                C(pj0Var10);
                                return pj0Var10;
                            } catch (CancellationException e2) {
                                e = e2;
                                z5 = z;
                                j3 = j2;
                                d0e.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                                pj0 pj0Var11 = w2e.i;
                                B(4, pj0Var11, e2e.a(e), j3, z5);
                                C(pj0Var11);
                                return pj0Var11;
                            } catch (TimeoutException e3) {
                                e = e3;
                                z5 = z;
                                j3 = j2;
                                d0e.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                                pj0 pj0Var112 = w2e.i;
                                B(4, pj0Var112, e2e.a(e), j3, z5);
                                C(pj0Var112);
                                return pj0Var112;
                            } catch (Exception e4) {
                                e = e4;
                                z5 = z;
                                j3 = j2;
                                d0e.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                                pj0 pj0Var12 = w2e.h;
                                B(5, pj0Var12, e2e.a(e), j3, z5);
                                C(pj0Var12);
                                return pj0Var12;
                            }
                        }
                        z5 = z;
                        j3 = j2;
                        Bundle bundle2 = (Bundle) f.get(5000L, TimeUnit.MILLISECONDS);
                        int a2 = d0e.a("BillingClient", bundle2);
                        String f2 = d0e.f("BillingClient", bundle2);
                        if (a2 == 0) {
                            Intent intent2 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
                            intent2.putExtra("BUY_INTENT", (PendingIntent) bundle2.getParcelable("BUY_INTENT"));
                            intent2.putExtra("billingClientTransactionId", j3);
                            intent2.putExtra("wasServiceAutoReconnected", z5);
                            activity.startActivity(intent2);
                            return w2e.g;
                        }
                        d0e.h("BillingClient", "Unable to buy item, Error response code: " + a2);
                        pj0 a3 = w2e.a(a2, f2);
                        try {
                            if (bundle2 != null) {
                                try {
                                    obj = bundle2.get("LOG_REASON");
                                } catch (Throwable th) {
                                    d0e.h("BillingClient", "Failed to get log reason from bundle: ".concat(String.valueOf(th.getMessage())));
                                }
                                if (obj != null) {
                                    if (obj instanceof Integer) {
                                        d = m0c.d(((Integer) obj).intValue());
                                        i = 1;
                                        if (d == i) {
                                            d = 23;
                                        }
                                        if (bundle2 != null) {
                                            try {
                                                String string = bundle2.getString("ADDITIONAL_LOG_DETAILS");
                                                z2 = z5 ? 1 : 0;
                                                i2 = d;
                                                j4 = j3;
                                                str3 = string;
                                            } catch (Throwable th2) {
                                                d0e.h("BillingClient", "Failed to get additional log details from bundle: ".concat(String.valueOf(th2.getMessage())));
                                            }
                                            B(i2, a3, str3, j4, z2);
                                            C(a3);
                                            return a3;
                                        }
                                        z2 = z5 ? 1 : 0;
                                        i2 = d;
                                        j4 = j3;
                                        str3 = null;
                                        B(i2, a3, str3, j4, z2);
                                        C(a3);
                                        return a3;
                                    }
                                    d0e.h("BillingClient", "Unexpected type for bundle log reason: " + obj.getClass().getName());
                                }
                            }
                            B(i2, a3, str3, j4, z2);
                            C(a3);
                            return a3;
                        } catch (CancellationException e5) {
                            e = e5;
                            j3 = j4;
                            z5 = z2;
                            d0e.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                            pj0 pj0Var1122 = w2e.i;
                            B(4, pj0Var1122, e2e.a(e), j3, z5);
                            C(pj0Var1122);
                            return pj0Var1122;
                        } catch (TimeoutException e6) {
                            e = e6;
                            j3 = j4;
                            z5 = z2;
                            d0e.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                            pj0 pj0Var11222 = w2e.i;
                            B(4, pj0Var11222, e2e.a(e), j3, z5);
                            C(pj0Var11222);
                            return pj0Var11222;
                        } catch (Exception e7) {
                            e = e7;
                            j3 = j4;
                            z5 = z2;
                            d0e.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                            pj0 pj0Var122 = w2e.h;
                            B(5, pj0Var122, e2e.a(e), j3, z5);
                            C(pj0Var122);
                            return pj0Var122;
                        }
                        i = 1;
                        d = 1;
                        if (d == i) {
                        }
                        if (bundle2 != null) {
                        }
                        z2 = z5 ? 1 : 0;
                        i2 = d;
                        j4 = j3;
                        str3 = null;
                    } catch (CancellationException e8) {
                        e = e8;
                        d0e.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        pj0 pj0Var112222 = w2e.i;
                        B(4, pj0Var112222, e2e.a(e), j3, z5);
                        C(pj0Var112222);
                        return pj0Var112222;
                    } catch (TimeoutException e9) {
                        e = e9;
                        d0e.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        pj0 pj0Var1122222 = w2e.i;
                        B(4, pj0Var1122222, e2e.a(e), j3, z5);
                        C(pj0Var1122222);
                        return pj0Var1122222;
                    } catch (Exception e10) {
                        e = e10;
                        d0e.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                        pj0 pj0Var1222 = w2e.h;
                        B(5, pj0Var1222, e2e.a(e), j3, z5);
                        C(pj0Var1222);
                        return pj0Var1222;
                    }
                } else {
                    a = w2e.g;
                    str = str5;
                }
                j = nextLong;
                pj0Var2 = a;
                str2 = str6;
                if (pj0Var2 != w2e.g) {
                }
            }
        }
        if (!this.m) {
            d0e.h("BillingClient", "Current client doesn't support extra params for buy intent.");
            pj0 pj0Var13 = w2e.e;
            A(18, pj0Var13, nextLong, false);
            C(pj0Var13);
            return pj0Var13;
        }
        if (arrayList.size() <= 1) {
        }
        if (jydVar.isEmpty()) {
        }
        if (((jyd) oj0Var.e).isEmpty()) {
        }
        j = nextLong;
        pj0Var2 = a;
        str2 = str6;
        if (pj0Var2 != w2e.g) {
        }
    }

    public void c(en4 en4Var, mh0 mh0Var) {
        if (f(new tnd(this, mh0Var, en4Var, (byte) 2), 30000L, new y4e(this, mh0Var, (byte) 15), r(), e()) == null) {
            pj0 u = u();
            x(25, 7, u);
            xxd xxdVar = jyd.b;
            ((lj0) mh0Var.b).b(u, t0e.e);
        }
    }

    public void d(mj0 mj0Var) {
        l(mj0Var);
    }

    public final synchronized ExecutorService e() {
        ExecutorService executorService;
        executorService = this.z;
        if (executorService == null) {
            executorService = Executors.newFixedThreadPool(d0e.a, new xz7(this));
            this.z = executorService;
        }
        return executorService;
    }

    public final void g(bw2 bw2Var, String str, pj0 pj0Var, int i, String str2, Exception exc) {
        d0e.i("BillingClient", str2, exc);
        z(i, 4, pj0Var, e2e.a(exc));
        bw2Var.d(pj0Var);
    }

    public final void h(h0f h0fVar) {
        try {
            zob zobVar = this.h;
            int i = this.l;
            zobVar.getClass();
            try {
                c4f c4fVar = (c4f) ((n4f) zobVar.b).g();
                c4fVar.b();
                n4f.p((n4f) c4fVar.b, i);
                zobVar.b = (n4f) c4fVar.a();
                zobVar.D(h0fVar);
            } catch (Throwable th) {
                d0e.i("BillingLogger", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            d0e.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void i(h1f h1fVar) {
        try {
            zob zobVar = this.h;
            int i = this.l;
            zobVar.getClass();
            try {
                c4f c4fVar = (c4f) ((n4f) zobVar.b).g();
                c4fVar.b();
                n4f.p((n4f) c4fVar.b, i);
                n4f n4fVar = (n4f) c4fVar.a();
                zobVar.b = n4fVar;
                try {
                    zobVar.L(h1fVar, n4fVar);
                } catch (Throwable th) {
                    d0e.i("BillingLogger", "Unable to log.", th);
                }
            } catch (Throwable th2) {
                d0e.i("BillingLogger", "Unable to log.", th2);
            }
        } catch (Throwable th3) {
            d0e.i("BillingClient", "Unable to log.", th3);
        }
    }

    public final void j(int i, pj0 pj0Var) {
        try {
            int i2 = e2e.a;
            vze vzeVar = (vze) e2e.b(i, 6, pj0Var, null, f3f.b).g();
            x9f r = faf.r();
            r.c(false);
            r.d();
            vzeVar.d(r);
            h((h0f) vzeVar.a());
        } catch (Throwable th) {
            d0e.i("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(int i) {
        synchronized (this.a) {
            if (this.b == 3) {
                return;
            }
            byte b = this.b;
            d0e.g("BillingClient", "Setting clientState from " + (b != 0 ? b != 1 ? b != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED") + " to " + (i != 0 ? i != 1 ? i != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED"));
            this.b = i;
        }
    }

    public final void l(fj0 fj0Var) {
        int i;
        pj0 pj0Var;
        pj0 pj0Var2;
        synchronized (this.a) {
            if (o()) {
                pj0Var = t();
            } else {
                if (this.b == 1) {
                    d0e.h("BillingClient", "Client is already in the process of connecting to billing service.");
                    pj0Var2 = w2e.c;
                    j(37, pj0Var2);
                } else if (this.b == 3) {
                    d0e.h("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                    pj0Var2 = w2e.h;
                    j(38, pj0Var2);
                } else {
                    k(1);
                    m();
                    d0e.g("BillingClient", "Starting in-app billing setup.");
                    this.j = new bwd(this, fj0Var);
                    nwd nwdVar = this.j.b;
                    nwdVar.c = 0L;
                    nwdVar.b = false;
                    nwdVar.a();
                    Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
                    intent.setPackage("com.android.vending");
                    List<ResolveInfo> queryIntentServices = this.g.getPackageManager().queryIntentServices(intent, 0);
                    if (queryIntentServices == null || queryIntentServices.isEmpty()) {
                        i = 41;
                    } else {
                        ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
                        i = 40;
                        if (serviceInfo != null) {
                            String str = serviceInfo.packageName;
                            String str2 = serviceInfo.name;
                            if (!Objects.equals(str, "com.android.vending") || str2 == null) {
                                d0e.h("BillingClient", "The device doesn't have valid Play Store.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                intent2.putExtra("playBillingLibraryVersion", this.c);
                                synchronized (this.a) {
                                    if (this.b == 2) {
                                        pj0Var = t();
                                    } else if (this.b != 1) {
                                        d0e.h("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                        pj0Var2 = w2e.h;
                                        j(xw7.p1, pj0Var2);
                                    } else {
                                        bwd bwdVar = this.j;
                                        if (this.g.bindService(intent2, bwdVar, 1)) {
                                            d0e.g("BillingClient", "Service was bonded successfully.");
                                            pj0Var = null;
                                        } else {
                                            d0e.h("BillingClient", "Connection to Billing service is blocked.");
                                            i = 39;
                                        }
                                    }
                                }
                            }
                        } else {
                            d0e.h("BillingClient", "The device doesn't have valid Play Store.");
                        }
                    }
                    k(0);
                    d0e.g("BillingClient", "Billing service unavailable on device.");
                    pj0 pj0Var3 = w2e.a;
                    j(i, pj0Var3);
                    pj0Var = pj0Var3;
                }
                pj0Var = pj0Var2;
            }
        }
        if (pj0Var != null) {
            fj0Var.a(pj0Var);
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
                        d0e.i("BillingClient", "There was an exception while unbinding service!", th);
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
        std stdVar = this.B;
        if (stdVar == null) {
            hed.f("ticker");
            return false;
        }
        long a = stdVar.a();
        long j = 30000;
        int i = 1;
        long j2 = 30000;
        while (i <= 3) {
            try {
            } catch (Exception e) {
                if (e instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                d0e.i("BillingClient", "Error during reconnection attempt: ", e);
            }
            if (Math.max(0L, j2) <= 0) {
                d0e.h("BillingClient", "No time remaining for reconnection attempt.");
                return o();
            }
            d0e.g("BillingClient", "Already connected or not opted into auto reconnection.");
            pj0 pj0Var = w2e.g;
            timeUnit.getClass();
            int i2 = pj0Var.a;
            if (i2 == 0) {
                d0e.g("BillingClient", "Reconnection succeeded with result: " + i2);
                return o();
            }
            d0e.h("BillingClient", "Reconnection failed with result: " + i2);
            j2 = j - (((stdVar.a() - a) + 0) / 1000000);
            long j3 = j;
            long pow = ((long) Math.pow(2.0d, i - 1)) * 1000;
            if (j2 < pow) {
                d0e.h("BillingClient", "Reconnection failed due to timeout limit reached.");
                return o();
            }
            if (i < 3 && pow > 0) {
                try {
                    Thread.sleep(pow);
                    j2 = j3 - (((stdVar.a() - a) + 0) / 1000000);
                } catch (InterruptedException e2) {
                    Thread.currentThread().interrupt();
                    d0e.i("BillingClient", "Error sleeping during reconnection attempt: ", e2);
                }
            }
            i++;
            j = j3;
        }
        d0e.h("BillingClient", "Max retries reached.");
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

    public final kq s(pj0 pj0Var, int i, String str, Exception exc) {
        d0e.i("BillingClient", str, exc);
        z(i, 7, pj0Var, e2e.a(exc));
        return new kq(pj0Var.a, pj0Var.c, new ArrayList(), new ArrayList());
    }

    public final pj0 t() {
        d0e.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        p0f s = h1f.s();
        s.b();
        h1f.r((h1f) s.b, 6);
        x9f r = faf.r();
        r.b();
        faf.q((faf) r.b);
        r.c(false);
        r.d();
        s.b();
        h1f.q((h1f) s.b, (faf) r.a());
        i((h1f) s.a());
        return w2e.g;
    }

    public final pj0 u() {
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i = 0; i < 2; i++) {
                if (this.b == iArr[i]) {
                    return w2e.h;
                }
            }
            return w2e.f;
        }
    }

    public final zob w(pj0 pj0Var, int i, String str, Exception exc) {
        z(i, 9, pj0Var, e2e.a(exc));
        d0e.i("BillingClient", str, exc);
        return new zob(pj0Var, null, (byte) 18);
    }

    public final void x(int i, int i2, pj0 pj0Var) {
        try {
            int i3 = e2e.a;
            h(e2e.b(i, i2, pj0Var, null, f3f.b));
        } catch (Throwable th) {
            d0e.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void y(int i, pj0 pj0Var, long j) {
        try {
            int i2 = e2e.a;
            try {
                this.h.E(e2e.b(i, 2, pj0Var, null, f3f.b), this.l, j);
            } catch (Throwable th) {
                d0e.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            d0e.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void z(int i, int i2, pj0 pj0Var, String str) {
        try {
            int i3 = e2e.a;
            h(e2e.b(i, i2, pj0Var, str, f3f.b));
        } catch (Throwable th) {
            d0e.i("BillingClient", "Unable to log.", th);
        }
    }

    public ej0(gpe gpeVar, Context context, nk nkVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = gud.a;
        this.c = "8.0.0";
        String v = v();
        this.d = v;
        this.g = context.getApplicationContext();
        c4f x = n4f.x();
        x.b();
        n4f.v((n4f) x.b);
        if (v != null) {
            x.b();
            n4f.w((n4f) x.b, v);
        }
        String packageName = this.g.getPackageName();
        x.b();
        n4f.t((n4f) x.b, packageName);
        x.b();
        n4f.q((n4f) x.b, nextLong);
        x.b();
        n4f.u((n4f) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        n4f.n((n4f) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            n4f.o((n4f) x.b, i2);
        } catch (Throwable th) {
            d0e.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new zob(this.g, (n4f) x.a());
        d0e.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new oj0(this.g, null, this.h);
        this.x = gpeVar;
        this.g.getPackageName();
    }
}
