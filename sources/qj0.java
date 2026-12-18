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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class qj0 {
    public final Long A;
    public final s0e B;
    public final String c;
    public final String d;
    public volatile ak0 f;
    public final Context g;
    public final iga h;
    public volatile lyd i;
    public volatile y2e j;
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
    public final bt7 x;
    public final boolean y;
    public ExecutorService z;
    public final Object a = new Object();
    public volatile byte b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int l = 0;

    public qj0(bt7 bt7Var, Context context, yj0 yj0Var, ok okVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = g1e.a;
        this.c = "8.0.0";
        String v = v();
        this.d = v;
        this.g = context.getApplicationContext();
        bbf x = mbf.x();
        x.b();
        mbf.v((mbf) x.b);
        if (v != null) {
            x.b();
            mbf.w((mbf) x.b, v);
        }
        String packageName = this.g.getPackageName();
        x.b();
        mbf.t((mbf) x.b, packageName);
        x.b();
        mbf.q((mbf) x.b, nextLong);
        x.b();
        mbf.u((mbf) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        mbf.n((mbf) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            mbf.o((mbf) x.b, i2);
        } catch (Throwable th) {
            z6e.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new iga(this.g, (mbf) x.a());
        if (yj0Var == null) {
            z6e.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new ak0(this.g, yj0Var, this.h);
        this.x = bt7Var;
        this.y = false;
        this.g.getPackageName();
    }

    public static Future f(Callable callable, long j, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future submit = executorService.submit(callable);
            handler.postDelayed(new a15((Object) submit, (Object) runnable, (byte) 17), (long) (j * 0.95d));
            return submit;
        } catch (Exception e) {
            z6e.i("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    public static void p(qj0 qj0Var, int i) {
        if (i != 0) {
            qj0Var.k(0);
            return;
        }
        synchronized (qj0Var.a) {
            if (qj0Var.b == 3) {
                return;
            }
            qj0Var.k(2);
            ak0 ak0Var = qj0Var.f != null ? qj0Var.f : null;
            if (ak0Var != null) {
                boolean z = qj0Var.u;
                IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                ak0Var.b = z;
                h1g h1gVar = (h1g) ak0Var.f;
                Context context = (Context) ak0Var.a;
                h1gVar.a(context, intentFilter2);
                boolean z2 = ak0Var.b;
                h1g h1gVar2 = (h1g) ak0Var.e;
                if (z2) {
                    h1gVar2.b(context, intentFilter);
                } else {
                    h1gVar2.a(context, intentFilter);
                }
            }
        }
    }

    public static /* bridge */ /* synthetic */ boolean q(qj0 qj0Var) {
        boolean z;
        synchronized (qj0Var.a) {
            z = qj0Var.b == 1;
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

    public final void A(int i, bk0 bk0Var, long j, boolean z) {
        try {
            int i2 = a9e.a;
            try {
                this.h.T(a9e.b(i, 2, bk0Var, null, eaf.b), this.l, j, z);
            } catch (Throwable th) {
                z6e.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            z6e.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void B(int i, bk0 bk0Var, String str, long j, boolean z) {
        try {
            int i2 = a9e.a;
            try {
                this.h.T(a9e.b(i, 2, bk0Var, str, eaf.b), this.l, j, z);
            } catch (Throwable th) {
                z6e.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            z6e.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void C(bk0 bk0Var) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new vbe((Object) this, (Object) bk0Var, (byte) 14));
    }

    public void a(ix2 ix2Var, jx2 jx2Var) {
        if (f(new zud(this, jx2Var, ix2Var, (byte) 1), 30000L, new vbe(this, jx2Var, ix2Var), r(), e()) == null) {
            bk0 u = u();
            x(25, 4, u);
            jx2Var.d(u);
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
    public bk0 b(Activity activity, final ak0 ak0Var) {
        String str;
        long j;
        String str2;
        bk0 bk0Var;
        j49 j49Var;
        bk0 bk0Var2;
        HashSet hashSet;
        bk0 a;
        long j2;
        boolean z;
        Future f;
        long j3;
        Object obj;
        int b;
        int i;
        boolean z2;
        int i2;
        long j4;
        String str3;
        boolean z3;
        String str4;
        boolean z4;
        long nextLong = new Random().nextLong();
        if (this.f == null || ((yj0) this.f.c) == null) {
            bk0 bk0Var3 = s9e.o;
            y(12, bk0Var3, nextLong);
            return bk0Var3;
        }
        try {
            z6e.g("BillingClient", "Already connected or not opted into auto reconnection.");
            bk0 bk0Var4 = s9e.g;
            TimeUnit.MILLISECONDS.getClass();
            int i3 = bk0Var4.a;
            if (i3 == 0) {
                z6e.g("BillingClient", "Reconnection succeeded with result: " + i3);
            } else {
                z6e.h("BillingClient", "Reconnection failed with result: " + i3);
            }
        } catch (Exception e) {
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            z6e.i("BillingClient", "Error during reconnection attempt: ", e);
        }
        if (!o()) {
            bk0 bk0Var5 = s9e.h;
            y(2, bk0Var5, nextLong);
            C(bk0Var5);
            return bk0Var5;
        }
        synchronized (this.a) {
            if (this.j != null) {
                this.j.getClass();
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll((ArrayList) ak0Var.f);
        g5e g5eVar = (g5e) ak0Var.e;
        Iterator it = arrayList.iterator();
        if ((it.hasNext() ? it.next() : null) != null) {
            nhc.g();
            return null;
        }
        u4e u4eVar = (u4e) g5eVar.iterator();
        zj0 zj0Var = (zj0) (u4eVar.hasNext() ? u4eVar.next() : null);
        n49 n49Var = zj0Var.a;
        String str5 = n49Var.c;
        String str6 = n49Var.d;
        if (str6.equals("subs") && !this.k) {
            z6e.h("BillingClient", "Current client doesn't support subscriptions.");
            bk0 bk0Var6 = s9e.j;
            A(9, bk0Var6, nextLong, false);
            C(bk0Var6);
            return bk0Var6;
        }
        if (((String) ak0Var.a) == null && ((String) ak0Var.c) == null) {
            p5e p5eVar = (p5e) ak0Var.d;
            p5eVar.getClass();
            if (p5eVar.a == 0 && !ak0Var.b) {
                g5e g5eVar2 = (g5e) ak0Var.e;
                if (g5eVar2 != null) {
                    int size = g5eVar2.size();
                    for (int i4 = 0; i4 < size; i4++) {
                    }
                }
                if (arrayList.size() <= 1 && !this.q) {
                    z6e.h("BillingClient", "Current client doesn't support multi-item purchases.");
                    bk0 bk0Var7 = s9e.k;
                    A(19, bk0Var7, nextLong, false);
                    C(bk0Var7);
                    return bk0Var7;
                }
                if (g5eVar.isEmpty() && !this.r) {
                    z6e.h("BillingClient", "Current client doesn't support purchases with ProductDetails.");
                    bk0 bk0Var8 = s9e.m;
                    A(20, bk0Var8, nextLong, false);
                    C(bk0Var8);
                    return bk0Var8;
                }
                if (((g5e) ak0Var.e).isEmpty()) {
                    zj0 zj0Var2 = (zj0) ((g5e) ak0Var.e).get(0);
                    int i5 = 1;
                    while (i5 < ((g5e) ak0Var.e).size()) {
                        zj0 zj0Var3 = (zj0) ((g5e) ak0Var.e).get(i5);
                        str = str5;
                        if (zj0Var3.a.d.equals(zj0Var2.a.d) || zj0Var3.a.d.equals("play_pass_subs")) {
                            i5++;
                            str5 = str;
                        } else {
                            a = s9e.a(5, "All products should have same ProductType.");
                        }
                    }
                    str = str5;
                    n49 n49Var2 = zj0Var2.a;
                    String optString = n49Var2.b.optString("packageName");
                    HashMap hashMap = new HashMap();
                    HashSet hashSet2 = new HashSet();
                    j = nextLong;
                    g5e g5eVar3 = (g5e) ak0Var.e;
                    int size2 = g5eVar3.size();
                    str2 = str6;
                    int i6 = 0;
                    while (true) {
                        if (i6 < size2) {
                            g5e g5eVar4 = g5eVar3;
                            zj0 zj0Var4 = (zj0) g5eVar3.get(i6);
                            int i7 = size2;
                            n49 n49Var3 = zj0Var4.a;
                            int i8 = i6;
                            ArrayList arrayList2 = n49Var3.h;
                            String str7 = n49Var3.c;
                            if (arrayList2 != null) {
                                hashSet = hashSet2;
                                if (zj0Var4.b == null) {
                                    bk0Var = s9e.a(5, "offerToken is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: " + str7);
                                    break;
                                }
                            } else {
                                hashSet = hashSet2;
                            }
                            if (hashMap.containsKey(str7)) {
                                bk0Var = s9e.a(5, "ProductId can not be duplicated. Invalid product id: " + n49Var3.c + ".");
                                break;
                            }
                            hashMap.put(n49Var3.c, zj0Var4);
                            if (!n49Var2.d.equals("play_pass_subs") && !n49Var3.d.equals("play_pass_subs") && !optString.equals(n49Var3.b.optString("packageName"))) {
                                bk0Var = s9e.a(5, "All products must have the same package name.");
                                break;
                            }
                            i6 = i8 + 1;
                            size2 = i7;
                            g5eVar3 = g5eVar4;
                            hashSet2 = hashSet;
                        } else {
                            Iterator it2 = hashSet2.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    String str8 = (String) it2.next();
                                    if (hashMap.containsKey(str8)) {
                                        bk0Var = s9e.a(5, "OldProductId must not be one of the products to be purchased. Invalid old product id: " + str8 + ".");
                                        break;
                                    }
                                } else {
                                    ArrayList arrayList3 = n49Var2.i;
                                    String str9 = zj0Var2.b;
                                    if (str9 != null && arrayList3 != null) {
                                        int size3 = arrayList3.size();
                                        int i9 = 0;
                                        while (true) {
                                            if (i9 >= size3) {
                                                j49Var = null;
                                                break;
                                            }
                                            Object obj2 = arrayList3.get(i9);
                                            i9++;
                                            j49Var = (j49) obj2;
                                            if (str9.equals(j49Var.d)) {
                                                break;
                                            }
                                        }
                                        if (j49Var != null && j49Var.g != null) {
                                            bk0Var = s9e.a(5, "Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay.");
                                        }
                                    }
                                    bk0Var = s9e.g;
                                }
                            }
                        }
                    }
                    bk0Var2 = bk0Var;
                    if (bk0Var2 != s9e.g) {
                        A(v18.s1, bk0Var2, j, false);
                        C(bk0Var2);
                        return bk0Var2;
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
                        int i10 = z6e.a;
                        z = false;
                        final ?? bundle = new Bundle();
                        z6e.b(bundle, str10, str11, longValue);
                        bundle.putLong("billingClientTransactionId", j5);
                        byte b2 = ((p5e) ak0Var.d).a;
                        if (b2 != 0) {
                            bundle.putInt("prorationMode", b2);
                        }
                        if (!TextUtils.isEmpty((String) ak0Var.a)) {
                            bundle.putString("accountId", (String) ak0Var.a);
                        }
                        if (!TextUtils.isEmpty((String) ak0Var.c)) {
                            bundle.putString("obfuscatedProfileId", (String) ak0Var.c);
                        }
                        if (!TextUtils.isEmpty((String) ((p5e) ak0Var.d).b)) {
                            bundle.putString("oldSkuPurchaseToken", (String) ((p5e) ak0Var.d).b);
                        }
                        ((p5e) ak0Var.d).getClass();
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
                        u4e listIterator = ((g5e) ak0Var.e).listIterator(0);
                        while (listIterator.hasNext()) {
                        }
                        if (!arrayList4.isEmpty()) {
                            qfe n = xfe.n();
                            n.b();
                            xfe.o((xfe) n.b, arrayList4);
                            bundle.putByteArray("subscriptionProductReplacementParamsList", ((xfe) n.a()).a());
                        }
                        if (arrayList.isEmpty()) {
                            ArrayList arrayList5 = new ArrayList(g5eVar.size() - 1);
                            ArrayList arrayList6 = new ArrayList(g5eVar.size() - 1);
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = new ArrayList();
                            int i11 = 0;
                            while (i11 < g5eVar.size()) {
                                zj0 zj0Var5 = (zj0) g5eVar.get(i11);
                                n49 n49Var4 = zj0Var5.a;
                                long j6 = j5;
                                if (!n49Var4.f.isEmpty()) {
                                    arrayList7.add(n49Var4.f);
                                }
                                arrayList8.add(zj0Var5.b);
                                String str12 = n49Var4.g;
                                ArrayList arrayList11 = n49Var4.i;
                                if (arrayList11 != null && !arrayList11.isEmpty()) {
                                    ArrayList arrayList12 = n49Var4.i;
                                    int size4 = arrayList12.size();
                                    int i12 = 0;
                                    while (i12 < size4) {
                                        Object obj3 = arrayList12.get(i12);
                                        i12++;
                                        ArrayList arrayList13 = arrayList12;
                                        j49 j49Var2 = (j49) obj3;
                                        String str13 = str12;
                                        if (!TextUtils.isEmpty(j49Var2.f)) {
                                            str4 = j49Var2.f;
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
                                    arrayList5.add(((zj0) g5eVar.get(i11)).a.c);
                                    arrayList6.add(((zj0) g5eVar.get(i11)).a.d);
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
                                throw ny6.j(it3);
                            }
                            if (!arrayList14.isEmpty()) {
                                bundle.putStringArrayList("skuDetailsTokens", arrayList14);
                            }
                            if (arrayList.size() > 1) {
                                ArrayList arrayList15 = new ArrayList(arrayList.size() - 1);
                                ArrayList arrayList16 = new ArrayList(arrayList.size() - 1);
                                if (1 < arrayList.size()) {
                                    arrayList.get(1).getClass();
                                    nhc.g();
                                    return null;
                                }
                                bundle.putStringArrayList("additionalSkus", arrayList15);
                                bundle.putStringArrayList("additionalSkuTypes", arrayList16);
                            }
                            j2 = j5;
                        }
                        if (bundle.containsKey("SKU_OFFER_ID_TOKEN_LIST") && !this.o) {
                            bk0 bk0Var9 = s9e.l;
                            A(21, bk0Var9, j2, false);
                            C(bk0Var9);
                            return bk0Var9;
                        }
                        if (TextUtils.isEmpty(zj0Var.a.b.optString("packageName"))) {
                            z4 = false;
                        } else {
                            bundle.putString("skuPackageName", zj0Var.a.b.optString("packageName"));
                            z4 = true;
                        }
                        Intent intent = activity.getIntent();
                        if (intent == null) {
                            z6e.h("BillingClient", "Activity's intent is null.");
                        } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                            String stringExtra = intent.getStringExtra("PROXY_PACKAGE");
                            bundle.putString("proxyPackage", stringExtra);
                            try {
                                bundle.putString("proxyPackageVersion", this.g.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                            } catch (PackageManager.NameNotFoundException unused) {
                                bundle.putString("proxyPackageVersion", "package not found");
                            }
                        }
                        final int i13 = (!this.r || g5eVar.isEmpty()) ? (this.p && z4) ? 15 : this.n ? 9 : 6 : 17;
                        final String str14 = str;
                        final ?? r4 = str2;
                        f = f(new Callable(i13, str14, r4, ak0Var, bundle) { // from class: b7g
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
                                lyd lydVar;
                                qj0 qj0Var = qj0.this;
                                byte b3 = this.b;
                                String str15 = this.c;
                                String str16 = this.d;
                                Bundle bundle2 = this.e;
                                try {
                                    synchronized (qj0Var.a) {
                                        lydVar = qj0Var.i;
                                    }
                                    if (lydVar == null) {
                                        return z6e.c(v18.r1, s9e.h);
                                    }
                                    return ((ayd) lydVar).b0(b3, qj0Var.g.getPackageName(), str15, str16, bundle2);
                                } catch (DeadObjectException e2) {
                                    bk0 bk0Var10 = s9e.h;
                                    String a2 = a9e.a(e2);
                                    c = z6e.c(5, bk0Var10);
                                    if (a2 != null) {
                                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                                    }
                                    return c;
                                } catch (Exception e3) {
                                    bk0 bk0Var11 = s9e.f;
                                    String a3 = a9e.a(e3);
                                    c = z6e.c(5, bk0Var11);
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
                        f = f(new zud(this, str, r42, (byte) 7), 5000L, null, this.e, e());
                        j3 = r42;
                    }
                    try {
                        if (f == null) {
                            try {
                                bk0 bk0Var10 = s9e.b;
                                A(25, bk0Var10, j2, z);
                                C(bk0Var10);
                                return bk0Var10;
                            } catch (CancellationException e2) {
                                e = e2;
                                z5 = z;
                                j3 = j2;
                                z6e.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                                bk0 bk0Var11 = s9e.i;
                                B(4, bk0Var11, a9e.a(e), j3, z5);
                                C(bk0Var11);
                                return bk0Var11;
                            } catch (TimeoutException e3) {
                                e = e3;
                                z5 = z;
                                j3 = j2;
                                z6e.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                                bk0 bk0Var112 = s9e.i;
                                B(4, bk0Var112, a9e.a(e), j3, z5);
                                C(bk0Var112);
                                return bk0Var112;
                            } catch (Exception e4) {
                                e = e4;
                                z5 = z;
                                j3 = j2;
                                z6e.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                                bk0 bk0Var12 = s9e.h;
                                B(5, bk0Var12, a9e.a(e), j3, z5);
                                C(bk0Var12);
                                return bk0Var12;
                            }
                        }
                        z5 = z;
                        j3 = j2;
                        Bundle bundle2 = (Bundle) f.get(5000L, TimeUnit.MILLISECONDS);
                        int a2 = z6e.a("BillingClient", bundle2);
                        String f2 = z6e.f("BillingClient", bundle2);
                        if (a2 == 0) {
                            Intent intent2 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
                            intent2.putExtra("BUY_INTENT", (PendingIntent) bundle2.getParcelable("BUY_INTENT"));
                            intent2.putExtra("billingClientTransactionId", j3);
                            intent2.putExtra("wasServiceAutoReconnected", z5);
                            activity.startActivity(intent2);
                            return s9e.g;
                        }
                        z6e.h("BillingClient", "Unable to buy item, Error response code: " + a2);
                        bk0 a3 = s9e.a(a2, f2);
                        try {
                            if (bundle2 != null) {
                                try {
                                    obj = bundle2.get("LOG_REASON");
                                } catch (Throwable th) {
                                    z6e.h("BillingClient", "Failed to get log reason from bundle: ".concat(String.valueOf(th.getMessage())));
                                }
                                if (obj != null) {
                                    if (obj instanceof Integer) {
                                        b = mke.b(((Integer) obj).intValue());
                                        i = 1;
                                        if (b == i) {
                                            b = 23;
                                        }
                                        if (bundle2 != null) {
                                            try {
                                                String string = bundle2.getString("ADDITIONAL_LOG_DETAILS");
                                                z2 = z5 ? 1 : 0;
                                                i2 = b;
                                                j4 = j3;
                                                str3 = string;
                                            } catch (Throwable th2) {
                                                z6e.h("BillingClient", "Failed to get additional log details from bundle: ".concat(String.valueOf(th2.getMessage())));
                                            }
                                            B(i2, a3, str3, j4, z2);
                                            C(a3);
                                            return a3;
                                        }
                                        z2 = z5 ? 1 : 0;
                                        i2 = b;
                                        j4 = j3;
                                        str3 = null;
                                        B(i2, a3, str3, j4, z2);
                                        C(a3);
                                        return a3;
                                    }
                                    z6e.h("BillingClient", "Unexpected type for bundle log reason: " + obj.getClass().getName());
                                }
                            }
                            B(i2, a3, str3, j4, z2);
                            C(a3);
                            return a3;
                        } catch (CancellationException e5) {
                            e = e5;
                            j3 = j4;
                            z5 = z2;
                            z6e.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                            bk0 bk0Var1122 = s9e.i;
                            B(4, bk0Var1122, a9e.a(e), j3, z5);
                            C(bk0Var1122);
                            return bk0Var1122;
                        } catch (TimeoutException e6) {
                            e = e6;
                            j3 = j4;
                            z5 = z2;
                            z6e.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                            bk0 bk0Var11222 = s9e.i;
                            B(4, bk0Var11222, a9e.a(e), j3, z5);
                            C(bk0Var11222);
                            return bk0Var11222;
                        } catch (Exception e7) {
                            e = e7;
                            j3 = j4;
                            z5 = z2;
                            z6e.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                            bk0 bk0Var122 = s9e.h;
                            B(5, bk0Var122, a9e.a(e), j3, z5);
                            C(bk0Var122);
                            return bk0Var122;
                        }
                        i = 1;
                        b = 1;
                        if (b == i) {
                        }
                        if (bundle2 != null) {
                        }
                        z2 = z5 ? 1 : 0;
                        i2 = b;
                        j4 = j3;
                        str3 = null;
                    } catch (CancellationException e8) {
                        e = e8;
                        z6e.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        bk0 bk0Var112222 = s9e.i;
                        B(4, bk0Var112222, a9e.a(e), j3, z5);
                        C(bk0Var112222);
                        return bk0Var112222;
                    } catch (TimeoutException e9) {
                        e = e9;
                        z6e.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        bk0 bk0Var1122222 = s9e.i;
                        B(4, bk0Var1122222, a9e.a(e), j3, z5);
                        C(bk0Var1122222);
                        return bk0Var1122222;
                    } catch (Exception e10) {
                        e = e10;
                        z6e.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                        bk0 bk0Var1222 = s9e.h;
                        B(5, bk0Var1222, a9e.a(e), j3, z5);
                        C(bk0Var1222);
                        return bk0Var1222;
                    }
                } else {
                    a = s9e.g;
                    str = str5;
                }
                j = nextLong;
                bk0Var2 = a;
                str2 = str6;
                if (bk0Var2 != s9e.g) {
                }
            }
        }
        if (!this.m) {
            z6e.h("BillingClient", "Current client doesn't support extra params for buy intent.");
            bk0 bk0Var13 = s9e.e;
            A(18, bk0Var13, nextLong, false);
            C(bk0Var13);
            return bk0Var13;
        }
        if (arrayList.size() <= 1) {
        }
        if (g5eVar.isEmpty()) {
        }
        if (((g5e) ak0Var.e).isEmpty()) {
        }
        j = nextLong;
        bk0Var2 = a;
        str2 = str6;
        if (bk0Var2 != s9e.g) {
        }
    }

    public void c(d99 d99Var, xh0 xh0Var) {
        if (f(new zud(this, xh0Var, d99Var, (byte) 2), 30000L, new a15((Object) this, (Object) xh0Var, (byte) 18), r(), e()) == null) {
            bk0 u = u();
            x(25, 7, u);
            u4e u4eVar = g5e.b;
            ((xj0) xh0Var.b).b(u, p7e.e);
        }
    }

    public void d(yj0 yj0Var) {
        l(yj0Var);
    }

    public final synchronized ExecutorService e() {
        ExecutorService executorService;
        executorService = this.z;
        if (executorService == null) {
            executorService = Executors.newFixedThreadPool(z6e.a, new v48(this));
            this.z = executorService;
        }
        return executorService;
    }

    public final void g(jx2 jx2Var, String str, bk0 bk0Var, int i, String str2, Exception exc) {
        z6e.i("BillingClient", str2, exc);
        z(i, 4, bk0Var, a9e.a(exc));
        jx2Var.d(bk0Var);
    }

    public final void h(g7f g7fVar) {
        try {
            iga igaVar = this.h;
            int i = this.l;
            igaVar.getClass();
            try {
                bbf bbfVar = (bbf) ((mbf) igaVar.b).g();
                bbfVar.b();
                mbf.p((mbf) bbfVar.b, i);
                igaVar.b = (mbf) bbfVar.a();
                igaVar.Q(g7fVar);
            } catch (Throwable th) {
                z6e.i("BillingLogger", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            z6e.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void i(g8f g8fVar) {
        try {
            iga igaVar = this.h;
            int i = this.l;
            igaVar.getClass();
            try {
                bbf bbfVar = (bbf) ((mbf) igaVar.b).g();
                bbfVar.b();
                mbf.p((mbf) bbfVar.b, i);
                mbf mbfVar = (mbf) bbfVar.a();
                igaVar.b = mbfVar;
                try {
                    igaVar.Y(g8fVar, mbfVar);
                } catch (Throwable th) {
                    z6e.i("BillingLogger", "Unable to log.", th);
                }
            } catch (Throwable th2) {
                z6e.i("BillingLogger", "Unable to log.", th2);
            }
        } catch (Throwable th3) {
            z6e.i("BillingClient", "Unable to log.", th3);
        }
    }

    public final void j(int i, bk0 bk0Var) {
        try {
            int i2 = a9e.a;
            u6f u6fVar = (u6f) a9e.b(i, 6, bk0Var, null, eaf.b).g();
            wgf r = ehf.r();
            r.c(false);
            r.d();
            u6fVar.d(r);
            h((g7f) u6fVar.a());
        } catch (Throwable th) {
            z6e.i("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(int i) {
        synchronized (this.a) {
            if (this.b == 3) {
                return;
            }
            byte b = this.b;
            z6e.g("BillingClient", "Setting clientState from " + (b != 0 ? b != 1 ? b != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED") + " to " + (i != 0 ? i != 1 ? i != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED"));
            this.b = i;
        }
    }

    public final void l(rj0 rj0Var) {
        int i;
        bk0 bk0Var;
        bk0 bk0Var2;
        synchronized (this.a) {
            if (o()) {
                bk0Var = t();
            } else {
                if (this.b == 1) {
                    z6e.h("BillingClient", "Client is already in the process of connecting to billing service.");
                    bk0Var2 = s9e.c;
                    j(37, bk0Var2);
                } else if (this.b == 3) {
                    z6e.h("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                    bk0Var2 = s9e.h;
                    j(38, bk0Var2);
                } else {
                    k(1);
                    m();
                    z6e.g("BillingClient", "Starting in-app billing setup.");
                    this.j = new y2e(this, rj0Var);
                    k3e k3eVar = this.j.b;
                    k3eVar.c = 0L;
                    k3eVar.b = false;
                    k3eVar.a();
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
                                z6e.h("BillingClient", "The device doesn't have valid Play Store.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                intent2.putExtra("playBillingLibraryVersion", this.c);
                                synchronized (this.a) {
                                    if (this.b == 2) {
                                        bk0Var = t();
                                    } else if (this.b != 1) {
                                        z6e.h("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                        bk0Var2 = s9e.h;
                                        j(v18.p1, bk0Var2);
                                    } else {
                                        y2e y2eVar = this.j;
                                        if (this.g.bindService(intent2, y2eVar, 1)) {
                                            z6e.g("BillingClient", "Service was bonded successfully.");
                                            bk0Var = null;
                                        } else {
                                            z6e.h("BillingClient", "Connection to Billing service is blocked.");
                                            i = 39;
                                        }
                                    }
                                }
                            }
                        } else {
                            z6e.h("BillingClient", "The device doesn't have valid Play Store.");
                        }
                    }
                    k(0);
                    z6e.g("BillingClient", "Billing service unavailable on device.");
                    bk0 bk0Var3 = s9e.a;
                    j(i, bk0Var3);
                    bk0Var = bk0Var3;
                }
                bk0Var = bk0Var2;
            }
        }
        if (bk0Var != null) {
            rj0Var.a(bk0Var);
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
                        z6e.i("BillingClient", "There was an exception while unbinding service!", th);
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
        s0e s0eVar = this.B;
        if (s0eVar == null) {
            ild.c("ticker");
            return false;
        }
        long a = s0eVar.a();
        long j = 30000;
        int i = 1;
        long j2 = 30000;
        while (i <= 3) {
            try {
            } catch (Exception e) {
                if (e instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                z6e.i("BillingClient", "Error during reconnection attempt: ", e);
            }
            if (Math.max(0L, j2) <= 0) {
                z6e.h("BillingClient", "No time remaining for reconnection attempt.");
                return o();
            }
            z6e.g("BillingClient", "Already connected or not opted into auto reconnection.");
            bk0 bk0Var = s9e.g;
            timeUnit.getClass();
            int i2 = bk0Var.a;
            if (i2 == 0) {
                z6e.g("BillingClient", "Reconnection succeeded with result: " + i2);
                return o();
            }
            z6e.h("BillingClient", "Reconnection failed with result: " + i2);
            j2 = j - (((s0eVar.a() - a) + 0) / 1000000);
            long j3 = j;
            long pow = ((long) Math.pow(2.0d, i - 1)) * 1000;
            if (j2 < pow) {
                z6e.h("BillingClient", "Reconnection failed due to timeout limit reached.");
                return o();
            }
            if (i < 3 && pow > 0) {
                try {
                    Thread.sleep(pow);
                    j2 = j3 - (((s0eVar.a() - a) + 0) / 1000000);
                } catch (InterruptedException e2) {
                    Thread.currentThread().interrupt();
                    z6e.i("BillingClient", "Error sleeping during reconnection attempt: ", e2);
                }
            }
            i++;
            j = j3;
        }
        z6e.h("BillingClient", "Max retries reached.");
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

    public final lq s(bk0 bk0Var, int i, String str, Exception exc) {
        z6e.i("BillingClient", str, exc);
        z(i, 7, bk0Var, a9e.a(exc));
        return new lq(bk0Var.a, bk0Var.c, new ArrayList(), new ArrayList());
    }

    public final bk0 t() {
        z6e.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        o7f s = g8f.s();
        s.b();
        g8f.r((g8f) s.b, 6);
        wgf r = ehf.r();
        r.b();
        ehf.q((ehf) r.b);
        r.c(false);
        r.d();
        s.b();
        g8f.q((g8f) s.b, (ehf) r.a());
        i((g8f) s.a());
        return s9e.g;
    }

    public final bk0 u() {
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i = 0; i < 2; i++) {
                if (this.b == iArr[i]) {
                    return s9e.h;
                }
            }
            return s9e.f;
        }
    }

    public final iga w(bk0 bk0Var, int i, String str, Exception exc) {
        z(i, 9, bk0Var, a9e.a(exc));
        z6e.i("BillingClient", str, exc);
        return new iga(bk0Var, null, false, (byte) 24);
    }

    public final void x(int i, int i2, bk0 bk0Var) {
        try {
            int i3 = a9e.a;
            h(a9e.b(i, i2, bk0Var, null, eaf.b));
        } catch (Throwable th) {
            z6e.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void y(int i, bk0 bk0Var, long j) {
        try {
            int i2 = a9e.a;
            try {
                this.h.R(a9e.b(i, 2, bk0Var, null, eaf.b), this.l, j);
            } catch (Throwable th) {
                z6e.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            z6e.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void z(int i, int i2, bk0 bk0Var, String str) {
        try {
            int i3 = a9e.a;
            h(a9e.b(i, i2, bk0Var, str, eaf.b));
        } catch (Throwable th) {
            z6e.i("BillingClient", "Unable to log.", th);
        }
    }

    public qj0(bt7 bt7Var, Context context, ok okVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = g1e.a;
        this.c = "8.0.0";
        String v = v();
        this.d = v;
        this.g = context.getApplicationContext();
        bbf x = mbf.x();
        x.b();
        mbf.v((mbf) x.b);
        if (v != null) {
            x.b();
            mbf.w((mbf) x.b, v);
        }
        String packageName = this.g.getPackageName();
        x.b();
        mbf.t((mbf) x.b, packageName);
        x.b();
        mbf.q((mbf) x.b, nextLong);
        x.b();
        mbf.u((mbf) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        mbf.n((mbf) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            mbf.o((mbf) x.b, i2);
        } catch (Throwable th) {
            z6e.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new iga(this.g, (mbf) x.a());
        z6e.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new ak0(this.g, null, this.h);
        this.x = bt7Var;
        this.g.getPackageName();
    }
}
