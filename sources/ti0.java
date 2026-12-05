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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class ti0 extends e1e {
    public final Long A;
    public final nnd B;
    public final String c;
    public final String d;
    public volatile ej0 f;
    public final Context g;
    public final dkb h;
    public volatile eld i;
    public volatile wpd j;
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
    public final aje x;
    public final boolean y;
    public ExecutorService z;
    public final Object a = new Object();
    public volatile byte b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int l = 0;

    public ti0(aje ajeVar, Context context, bj0 bj0Var, bk bkVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = bod.a;
        this.c = "8.0.0";
        String w = w();
        this.d = w;
        this.g = context.getApplicationContext();
        yxe x = jye.x();
        x.b();
        jye.v((jye) x.b);
        if (w != null) {
            x.b();
            jye.w((jye) x.b, w);
        }
        String packageName = this.g.getPackageName();
        x.b();
        jye.t((jye) x.b, packageName);
        x.b();
        jye.q((jye) x.b, nextLong);
        x.b();
        jye.u((jye) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        jye.n((jye) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            jye.o((jye) x.b, i2);
        } catch (Throwable th) {
            wtd.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new dkb(this.g, (jye) x.a());
        if (bj0Var == null) {
            wtd.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new ej0(this.g, bj0Var, this.h);
        this.x = ajeVar;
        this.y = false;
        this.g.getPackageName();
    }

    public static Future f(Callable callable, long j, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future submit = executorService.submit(callable);
            handler.postDelayed(new syd(submit, runnable, (byte) 14), (long) (j * 0.95d));
            return submit;
        } catch (Exception e) {
            wtd.i("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    public static void p(ti0 ti0Var, int i) {
        if (i != 0) {
            ti0Var.k(0);
            return;
        }
        synchronized (ti0Var.a) {
            if (ti0Var.b == 3) {
                return;
            }
            ti0Var.k(2);
            ej0 ej0Var = ti0Var.f != null ? ti0Var.f : null;
            if (ej0Var != null) {
                boolean z = ti0Var.u;
                IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                ej0Var.b = z;
                dof dofVar = (dof) ej0Var.f;
                Context context = (Context) ej0Var.a;
                dofVar.a(context, intentFilter2);
                boolean z2 = ej0Var.b;
                dof dofVar2 = (dof) ej0Var.e;
                if (z2) {
                    dofVar2.b(context, intentFilter);
                } else {
                    dofVar2.a(context, intentFilter);
                }
            }
        }
    }

    public static /* bridge */ /* synthetic */ boolean q(ti0 ti0Var) {
        boolean z;
        synchronized (ti0Var.a) {
            z = ti0Var.b == 1;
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

    public final void A(int i, int i2, fj0 fj0Var, String str) {
        try {
            int i3 = xvd.a;
            h(xvd.b(i, i2, fj0Var, str, bxe.b));
        } catch (Throwable th) {
            wtd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void B(int i, fj0 fj0Var, long j, boolean z) {
        try {
            int i2 = xvd.a;
            try {
                this.h.G(xvd.b(i, 2, fj0Var, null, bxe.b), this.l, j, z);
            } catch (Throwable th) {
                wtd.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            wtd.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void C(int i, fj0 fj0Var, String str, long j, boolean z) {
        try {
            int i2 = xvd.a;
            try {
                this.h.G(xvd.b(i, 2, fj0Var, str, bxe.b), this.l, j, z);
            } catch (Throwable th) {
                wtd.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            wtd.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void D(fj0 fj0Var) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new yv4((Object) this, (Object) fj0Var, (byte) 16));
    }

    public void a(iv2 iv2Var, jv2 jv2Var) {
        if (f(new nhd(this, jv2Var, iv2Var, (byte) 1), 30000L, new yv4(this, jv2Var, iv2Var), r(), e()) == null) {
            fj0 u = u();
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
    /* JADX WARN: Type inference failed for: r16v2, types: [fj0] */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r4v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v55, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v26, types: [android.os.BaseBundle, android.os.Bundle] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fj0 b(Activity activity, final ej0 ej0Var) {
        boolean z;
        int i;
        ?? r16;
        String str;
        long j;
        boolean z2;
        String str2;
        fj0 fj0Var;
        kv8 kv8Var;
        fj0 fj0Var2;
        fj0 a;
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
        if (this.f == null || ((bj0) this.f.c) == null) {
            fj0 fj0Var3 = pwd.o;
            z(12, fj0Var3, nextLong);
            return fj0Var3;
        }
        try {
            xzd v = v(1);
            TimeUnit.MILLISECONDS.getClass();
            int i4 = ((fj0) ((mzd) v).a).a;
            if (i4 == 0) {
                wtd.g("BillingClient", "Reconnection succeeded with result: " + i4);
            } else {
                wtd.h("BillingClient", "Reconnection failed with result: " + i4);
            }
        } catch (Exception e) {
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            wtd.i("BillingClient", "Error during reconnection attempt: ", e);
        }
        if (!o()) {
            fj0 fj0Var4 = pwd.h;
            z(2, fj0Var4, nextLong);
            D(fj0Var4);
            return fj0Var4;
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
        arrayList.addAll((ArrayList) ej0Var.f);
        esd esdVar = (esd) ej0Var.e;
        Iterator it = arrayList.iterator();
        if ((it.hasNext() ? it.next() : null) != null) {
            ucc.d();
            return null;
        }
        srd srdVar = (srd) esdVar.iterator();
        cj0 cj0Var = (cj0) (srdVar.hasNext() ? srdVar.next() : null);
        nv8 nv8Var = cj0Var.a;
        String str5 = nv8Var.c;
        String str6 = nv8Var.d;
        if (str6.equals("subs") && !this.k) {
            wtd.h("BillingClient", "Current client doesn't support subscriptions.");
            fj0 fj0Var5 = pwd.j;
            B(9, fj0Var5, nextLong, z);
            D(fj0Var5);
            return fj0Var5;
        }
        if (((String) ej0Var.a) == null && ((String) ej0Var.c) == null) {
            dj0 dj0Var = (dj0) ej0Var.d;
            dj0Var.getClass();
            if (dj0Var.a == 0 && !ej0Var.b) {
                esd esdVar2 = (esd) ej0Var.e;
                if (esdVar2 != null) {
                    int size = esdVar2.size();
                    r16 = 0;
                    for (int i5 = i; i5 < size; i5++) {
                    }
                } else {
                    r16 = 0;
                }
                if (arrayList.size() <= 1 && !this.q) {
                    wtd.h("BillingClient", "Current client doesn't support multi-item purchases.");
                    fj0 fj0Var6 = pwd.k;
                    B(19, fj0Var6, nextLong, z);
                    D(fj0Var6);
                    return fj0Var6;
                }
                if (esdVar.isEmpty() && !this.r) {
                    wtd.h("BillingClient", "Current client doesn't support purchases with ProductDetails.");
                    fj0 fj0Var7 = pwd.m;
                    B(20, fj0Var7, nextLong, z);
                    D(fj0Var7);
                    return fj0Var7;
                }
                if (((esd) ej0Var.e).isEmpty()) {
                    cj0 cj0Var2 = (cj0) ((esd) ej0Var.e).get(i);
                    int i6 = 1;
                    while (true) {
                        str = str5;
                        if (i6 < ((esd) ej0Var.e).size()) {
                            cj0 cj0Var3 = (cj0) ((esd) ej0Var.e).get(i6);
                            int i7 = i6;
                            if (!cj0Var3.a.d.equals(cj0Var2.a.d) && !cj0Var3.a.d.equals("play_pass_subs")) {
                                a = pwd.a(5, "All products should have same ProductType.");
                                break;
                            }
                            i6 = i7 + 1;
                            str5 = str;
                        } else {
                            nv8 nv8Var2 = cj0Var2.a;
                            String optString = nv8Var2.b.optString("packageName");
                            HashMap hashMap = new HashMap();
                            HashSet hashSet = new HashSet();
                            j = nextLong;
                            esd esdVar3 = (esd) ej0Var.e;
                            int size2 = esdVar3.size();
                            z2 = z;
                            int i8 = 0;
                            while (true) {
                                if (i8 < size2) {
                                    esd esdVar4 = esdVar3;
                                    cj0 cj0Var4 = (cj0) esdVar3.get(i8);
                                    int i9 = size2;
                                    nv8 nv8Var3 = cj0Var4.a;
                                    int i10 = i8;
                                    ArrayList arrayList2 = nv8Var3.h;
                                    String str7 = nv8Var3.c;
                                    if (arrayList2 != null) {
                                        str2 = str6;
                                        if (cj0Var4.b == null) {
                                            fj0Var = pwd.a(5, "offerToken is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: " + str7);
                                            break;
                                        }
                                    } else {
                                        str2 = str6;
                                    }
                                    if (hashMap.containsKey(str7)) {
                                        fj0Var = pwd.a(5, "ProductId can not be duplicated. Invalid product id: " + nv8Var3.c + ".");
                                        break;
                                    }
                                    hashMap.put(nv8Var3.c, cj0Var4);
                                    if (!nv8Var2.d.equals("play_pass_subs") && !nv8Var3.d.equals("play_pass_subs") && !optString.equals(nv8Var3.b.optString("packageName"))) {
                                        fj0Var = pwd.a(5, "All products must have the same package name.");
                                        break;
                                    }
                                    i8 = i10 + 1;
                                    size2 = i9;
                                    esdVar3 = esdVar4;
                                    str6 = str2;
                                } else {
                                    str2 = str6;
                                    Iterator it2 = hashSet.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            String str8 = (String) it2.next();
                                            if (hashMap.containsKey(str8)) {
                                                fj0Var = pwd.a(5, "OldProductId must not be one of the products to be purchased. Invalid old product id: " + str8 + ".");
                                                break;
                                            }
                                        } else {
                                            ArrayList arrayList3 = nv8Var2.i;
                                            String str9 = cj0Var2.b;
                                            if (str9 != null && arrayList3 != null) {
                                                int size3 = arrayList3.size();
                                                int i11 = 0;
                                                while (true) {
                                                    if (i11 >= size3) {
                                                        kv8Var = r16;
                                                        break;
                                                    }
                                                    Object obj2 = arrayList3.get(i11);
                                                    i11++;
                                                    kv8Var = (kv8) obj2;
                                                    if (str9.equals(kv8Var.d)) {
                                                        break;
                                                    }
                                                }
                                                if (kv8Var != null && kv8Var.g != null) {
                                                    fj0Var = pwd.a(5, "Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay.");
                                                }
                                            }
                                            fj0Var = pwd.g;
                                        }
                                    }
                                }
                            }
                            fj0Var2 = fj0Var;
                        }
                    }
                } else {
                    a = pwd.g;
                    str = str5;
                }
                j = nextLong;
                z2 = z;
                fj0Var2 = a;
                str2 = str6;
                if (fj0Var2 == pwd.g) {
                    B(rt7.s1, fj0Var2, j, z2);
                    D(fj0Var2);
                    return fj0Var2;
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
                    int i12 = wtd.a;
                    z3 = z8;
                    final ?? bundle = new Bundle();
                    wtd.b(bundle, str10, str11, longValue);
                    bundle.putLong("billingClientTransactionId", j5);
                    byte b = ((dj0) ej0Var.d).a;
                    if (b != 0) {
                        bundle.putInt("prorationMode", b);
                    }
                    if (!TextUtils.isEmpty((String) ej0Var.a)) {
                        bundle.putString("accountId", (String) ej0Var.a);
                    }
                    if (!TextUtils.isEmpty((String) ej0Var.c)) {
                        bundle.putString("obfuscatedProfileId", (String) ej0Var.c);
                    }
                    if (!TextUtils.isEmpty((String) ((dj0) ej0Var.d).b)) {
                        bundle.putString("oldSkuPurchaseToken", (String) ((dj0) ej0Var.d).b);
                    }
                    ((dj0) ej0Var.d).getClass();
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
                    srd listIterator = ((esd) ej0Var.e).listIterator(0);
                    while (listIterator.hasNext()) {
                    }
                    if (!arrayList4.isEmpty()) {
                        o2e n = v2e.n();
                        n.b();
                        v2e.o((v2e) n.b, arrayList4);
                        bundle.putByteArray("subscriptionProductReplacementParamsList", ((v2e) n.a()).a());
                    }
                    if (arrayList.isEmpty()) {
                        ArrayList arrayList5 = new ArrayList(esdVar.size() - 1);
                        ArrayList arrayList6 = new ArrayList(esdVar.size() - 1);
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        int i13 = 0;
                        while (i13 < esdVar.size()) {
                            cj0 cj0Var5 = (cj0) esdVar.get(i13);
                            nv8 nv8Var4 = cj0Var5.a;
                            long j6 = j5;
                            if (!nv8Var4.f.isEmpty()) {
                                arrayList7.add(nv8Var4.f);
                            }
                            arrayList8.add(cj0Var5.b);
                            String str12 = nv8Var4.g;
                            ArrayList arrayList11 = nv8Var4.i;
                            if (arrayList11 != null && !arrayList11.isEmpty()) {
                                ArrayList arrayList12 = nv8Var4.i;
                                int size4 = arrayList12.size();
                                int i14 = 0;
                                while (i14 < size4) {
                                    Object obj3 = arrayList12.get(i14);
                                    i14++;
                                    ArrayList arrayList13 = arrayList12;
                                    kv8 kv8Var2 = (kv8) obj3;
                                    String str13 = str12;
                                    if (!TextUtils.isEmpty(kv8Var2.f)) {
                                        str4 = kv8Var2.f;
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
                                arrayList5.add(((cj0) esdVar.get(i13)).a.c);
                                arrayList6.add(((cj0) esdVar.get(i13)).a.d);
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
                            throw wx6.l(it3);
                        }
                        if (!arrayList14.isEmpty()) {
                            bundle.putStringArrayList("skuDetailsTokens", arrayList14);
                        }
                        if (arrayList.size() > 1) {
                            ArrayList arrayList15 = new ArrayList(arrayList.size() - 1);
                            ArrayList arrayList16 = new ArrayList(arrayList.size() - 1);
                            if (1 < arrayList.size()) {
                                arrayList.get(1).getClass();
                                ucc.d();
                                return r16;
                            }
                            bundle.putStringArrayList("additionalSkus", arrayList15);
                            bundle.putStringArrayList("additionalSkuTypes", arrayList16);
                        }
                        j2 = j5;
                    }
                    if (bundle.containsKey("SKU_OFFER_ID_TOKEN_LIST") && !this.o) {
                        fj0 fj0Var8 = pwd.l;
                        B(21, fj0Var8, j2, z3);
                        D(fj0Var8);
                        return fj0Var8;
                    }
                    if (TextUtils.isEmpty(cj0Var.a.b.optString("packageName"))) {
                        z7 = false;
                    } else {
                        bundle.putString("skuPackageName", cj0Var.a.b.optString("packageName"));
                        z7 = true;
                    }
                    Intent intent = activity.getIntent();
                    if (intent == null) {
                        wtd.h("BillingClient", "Activity's intent is null.");
                    } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                        String stringExtra = intent.getStringExtra("PROXY_PACKAGE");
                        bundle.putString("proxyPackage", stringExtra);
                        try {
                            bundle.putString("proxyPackageVersion", this.g.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                        } catch (PackageManager.NameNotFoundException unused) {
                            bundle.putString("proxyPackageVersion", "package not found");
                        }
                    }
                    final int i15 = (!this.r || esdVar.isEmpty()) ? (this.p && z7) ? 15 : this.n ? 9 : 6 : 17;
                    final String str14 = str;
                    final ?? r4 = str2;
                    f = f(new Callable(i15, str14, r4, ej0Var, bundle) { // from class: xtf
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
                            eld eldVar;
                            ti0 ti0Var = ti0.this;
                            byte b2 = this.b;
                            String str15 = this.c;
                            String str16 = this.d;
                            Bundle bundle2 = this.e;
                            try {
                                synchronized (ti0Var.a) {
                                    eldVar = ti0Var.i;
                                }
                                if (eldVar == null) {
                                    return wtd.c(pwd.h, rt7.r1);
                                }
                                return ((tkd) eldVar).b0(b2, ti0Var.g.getPackageName(), str15, str16, bundle2);
                            } catch (DeadObjectException e2) {
                                fj0 fj0Var9 = pwd.h;
                                String a2 = xvd.a(e2);
                                c = wtd.c(fj0Var9, 5);
                                if (a2 != null) {
                                    c.putString("ADDITIONAL_LOG_DETAILS", a2);
                                }
                                return c;
                            } catch (Exception e3) {
                                fj0 fj0Var10 = pwd.f;
                                String a3 = xvd.a(e3);
                                c = wtd.c(fj0Var10, 5);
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
                    f = f(new nhd(this, str, r42, (byte) 7), 5000L, null, this.e, e());
                    j3 = r42;
                    z4 = z8;
                }
                try {
                    if (f == null) {
                        try {
                            fj0 fj0Var9 = pwd.b;
                            B(25, fj0Var9, j2, z3);
                            D(fj0Var9);
                            return fj0Var9;
                        } catch (CancellationException e2) {
                            e = e2;
                            j3 = j2;
                            z4 = z3;
                            wtd.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                            fj0 fj0Var10 = pwd.i;
                            C(4, fj0Var10, xvd.a(e), j3, z4);
                            D(fj0Var10);
                            return fj0Var10;
                        } catch (TimeoutException e3) {
                            e = e3;
                            j3 = j2;
                            z4 = z3;
                            wtd.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                            fj0 fj0Var102 = pwd.i;
                            C(4, fj0Var102, xvd.a(e), j3, z4);
                            D(fj0Var102);
                            return fj0Var102;
                        } catch (Exception e4) {
                            e = e4;
                            j3 = j2;
                            z4 = z3;
                            wtd.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                            fj0 fj0Var11 = pwd.h;
                            C(5, fj0Var11, xvd.a(e), j3, z4);
                            D(fj0Var11);
                            return fj0Var11;
                        }
                    }
                    long j7 = j2;
                    boolean z11 = z3;
                    Bundle bundle2 = (Bundle) f.get(5000L, TimeUnit.MILLISECONDS);
                    int a2 = wtd.a("BillingClient", bundle2);
                    String f2 = wtd.f("BillingClient", bundle2);
                    if (a2 == 0) {
                        Intent intent2 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
                        intent2.putExtra("BUY_INTENT", (PendingIntent) bundle2.getParcelable("BUY_INTENT"));
                        intent2.putExtra("billingClientTransactionId", j7);
                        intent2.putExtra("wasServiceAutoReconnected", z11);
                        activity.startActivity(intent2);
                        return pwd.g;
                    }
                    wtd.h("BillingClient", "Unable to buy item, Error response code: " + a2);
                    fj0 a3 = pwd.a(a2, f2);
                    try {
                        if (bundle2 != null) {
                            try {
                                obj = bundle2.get("LOG_REASON");
                            } catch (Throwable th) {
                                wtd.h("BillingClient", "Failed to get log reason from bundle: ".concat(String.valueOf(th.getMessage())));
                            }
                            if (obj != null) {
                                if (obj instanceof Integer) {
                                    d = wub.d(((Integer) obj).intValue());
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
                                            wtd.h("BillingClient", "Failed to get additional log details from bundle: ".concat(String.valueOf(th2.getMessage())));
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
                                wtd.h("BillingClient", "Unexpected type for bundle log reason: " + obj.getClass().getName());
                            }
                        }
                        C(i3, a3, str3, j4, z5);
                        D(a3);
                        return a3;
                    } catch (CancellationException e5) {
                        e = e5;
                        j3 = j4;
                        z4 = z5;
                        wtd.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        fj0 fj0Var1022 = pwd.i;
                        C(4, fj0Var1022, xvd.a(e), j3, z4);
                        D(fj0Var1022);
                        return fj0Var1022;
                    } catch (TimeoutException e6) {
                        e = e6;
                        j3 = j4;
                        z4 = z5;
                        wtd.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        fj0 fj0Var10222 = pwd.i;
                        C(4, fj0Var10222, xvd.a(e), j3, z4);
                        D(fj0Var10222);
                        return fj0Var10222;
                    } catch (Exception e7) {
                        e = e7;
                        j3 = j4;
                        z4 = z5;
                        wtd.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                        fj0 fj0Var112 = pwd.h;
                        C(5, fj0Var112, xvd.a(e), j3, z4);
                        D(fj0Var112);
                        return fj0Var112;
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
            wtd.h("BillingClient", "Current client doesn't support extra params for buy intent.");
            fj0 fj0Var12 = pwd.e;
            B(18, fj0Var12, nextLong, z);
            D(fj0Var12);
            return fj0Var12;
        }
        if (arrayList.size() <= 1) {
        }
        if (esdVar.isEmpty()) {
        }
        if (((esd) ej0Var.e).isEmpty()) {
        }
        j = nextLong;
        z2 = z;
        fj0Var2 = a;
        str2 = str6;
        if (fj0Var2 == pwd.g) {
        }
    }

    public void c(ct8 ct8Var, bh0 bh0Var) {
        if (f(new nhd(this, bh0Var, ct8Var, (byte) 2), 30000L, new syd(this, bh0Var, (byte) 15), r(), e()) == null) {
            fj0 u = u();
            y(25, 7, u);
            srd srdVar = esd.b;
            ((aj0) bh0Var.b).b(u, mud.e);
        }
    }

    public void d(bj0 bj0Var) {
        l(bj0Var, 0);
    }

    public final synchronized ExecutorService e() {
        ExecutorService executorService;
        executorService = this.z;
        if (executorService == null) {
            executorService = Executors.newFixedThreadPool(wtd.a, new sw7(this));
            this.z = executorService;
        }
        return executorService;
    }

    public final void g(jv2 jv2Var, String str, fj0 fj0Var, int i, String str2, Exception exc) {
        wtd.i("BillingClient", str2, exc);
        A(i, 4, fj0Var, xvd.a(exc));
        jv2Var.d(fj0Var);
    }

    public final void h(cue cueVar) {
        try {
            dkb dkbVar = this.h;
            int i = this.l;
            dkbVar.getClass();
            try {
                yxe yxeVar = (yxe) ((jye) dkbVar.b).g();
                yxeVar.b();
                jye.p((jye) yxeVar.b, i);
                dkbVar.b = (jye) yxeVar.a();
                dkbVar.D(cueVar);
            } catch (Throwable th) {
                wtd.i("BillingLogger", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            wtd.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void i(cve cveVar) {
        try {
            dkb dkbVar = this.h;
            int i = this.l;
            dkbVar.getClass();
            try {
                yxe yxeVar = (yxe) ((jye) dkbVar.b).g();
                yxeVar.b();
                jye.p((jye) yxeVar.b, i);
                jye jyeVar = (jye) yxeVar.a();
                dkbVar.b = jyeVar;
                try {
                    dkbVar.M(cveVar, jyeVar);
                } catch (Throwable th) {
                    wtd.i("BillingLogger", "Unable to log.", th);
                }
            } catch (Throwable th2) {
                wtd.i("BillingLogger", "Unable to log.", th2);
            }
        } catch (Throwable th3) {
            wtd.i("BillingClient", "Unable to log.", th3);
        }
    }

    public final void j(int i, int i2, fj0 fj0Var) {
        try {
            int i3 = xvd.a;
            qte qteVar = (qte) xvd.b(i, 6, fj0Var, null, bxe.b).g();
            t3f r = b4f.r();
            r.c(i2 > 0);
            r.d(i2);
            qteVar.d(r);
            h((cue) qteVar.a());
        } catch (Throwable th) {
            wtd.i("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(int i) {
        synchronized (this.a) {
            if (this.b == 3) {
                return;
            }
            byte b = this.b;
            wtd.g("BillingClient", "Setting clientState from " + (b != 0 ? b != 1 ? b != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED") + " to " + (i != 0 ? i != 1 ? i != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED"));
            this.b = i;
        }
    }

    public final void l(ui0 ui0Var, int i) {
        int i2;
        fj0 fj0Var;
        fj0 fj0Var2;
        synchronized (this.a) {
            if (o()) {
                fj0Var = t(i);
            } else {
                if (this.b == 1) {
                    wtd.h("BillingClient", "Client is already in the process of connecting to billing service.");
                    fj0Var2 = pwd.c;
                    j(37, i, fj0Var2);
                } else if (this.b == 3) {
                    wtd.h("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                    fj0Var2 = pwd.h;
                    j(38, i, fj0Var2);
                } else {
                    k(1);
                    if (i == 0) {
                        i = 0;
                    }
                    m();
                    wtd.g("BillingClient", "Starting in-app billing setup.");
                    this.j = new wpd(this, ui0Var, i);
                    iqd iqdVar = this.j.b;
                    iqdVar.c = 0L;
                    iqdVar.b = false;
                    iqdVar.a();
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
                                wtd.h("BillingClient", "The device doesn't have valid Play Store.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                intent2.putExtra("playBillingLibraryVersion", this.c);
                                synchronized (this.a) {
                                    if (this.b == 2) {
                                        fj0Var = t(i);
                                    } else if (this.b != 1) {
                                        wtd.h("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                        fj0Var2 = pwd.h;
                                        j(rt7.p1, i, fj0Var2);
                                    } else {
                                        wpd wpdVar = this.j;
                                        if ((i <= 0 || Build.VERSION.SDK_INT < 29) ? this.g.bindService(intent2, wpdVar, 1) : this.g.bindService(intent2, 1, e(), wpdVar)) {
                                            wtd.g("BillingClient", "Service was bonded successfully.");
                                            fj0Var = null;
                                        } else {
                                            wtd.h("BillingClient", "Connection to Billing service is blocked.");
                                            i2 = 39;
                                        }
                                    }
                                }
                            }
                        } else {
                            wtd.h("BillingClient", "The device doesn't have valid Play Store.");
                        }
                    }
                    k(0);
                    wtd.g("BillingClient", "Billing service unavailable on device.");
                    fj0 fj0Var3 = pwd.a;
                    j(i2, i, fj0Var3);
                    fj0Var = fj0Var3;
                }
                fj0Var = fj0Var2;
            }
        }
        if (fj0Var != null) {
            ui0Var.a(fj0Var);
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
                        wtd.i("BillingClient", "There was an exception while unbinding service!", th);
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
        nnd nndVar = this.B;
        if (nndVar == null) {
            b8d.i("ticker");
            return false;
        }
        long a = nndVar.a();
        long j = 30000;
        int i = 1;
        long j2 = 30000;
        while (i <= 3) {
            try {
            } catch (Exception e) {
                if (e instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                wtd.i("BillingClient", "Error during reconnection attempt: ", e);
            }
            if (Math.max(0L, j2) <= 0) {
                wtd.h("BillingClient", "No time remaining for reconnection attempt.");
                return o();
            }
            mzd mzdVar = (mzd) v(i);
            timeUnit.getClass();
            int i2 = ((fj0) mzdVar.a).a;
            if (i2 == 0) {
                wtd.g("BillingClient", "Reconnection succeeded with result: " + i2);
                return o();
            }
            wtd.h("BillingClient", "Reconnection failed with result: " + i2);
            j2 = j - (((nndVar.a() - a) + 0) / 1000000);
            long j3 = j;
            long pow = ((long) Math.pow(2.0d, i - 1)) * 1000;
            if (j2 < pow) {
                wtd.h("BillingClient", "Reconnection failed due to timeout limit reached.");
                return o();
            }
            if (i < 3 && pow > 0) {
                try {
                    Thread.sleep(pow);
                    j2 = j3 - (((nndVar.a() - a) + 0) / 1000000);
                } catch (InterruptedException e2) {
                    Thread.currentThread().interrupt();
                    wtd.i("BillingClient", "Error sleeping during reconnection attempt: ", e2);
                }
            }
            i++;
            j = j3;
        }
        wtd.h("BillingClient", "Max retries reached.");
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

    public final xp s(fj0 fj0Var, int i, String str, Exception exc) {
        wtd.i("BillingClient", str, exc);
        A(i, 7, fj0Var, xvd.a(exc));
        return new xp(fj0Var.a, fj0Var.c, new ArrayList(), new ArrayList());
    }

    public final fj0 t(int i) {
        wtd.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        kue s = cve.s();
        s.b();
        cve.r((cve) s.b, 6);
        t3f r = b4f.r();
        r.b();
        b4f.q((b4f) r.b);
        r.c(i > 0);
        r.d(i);
        s.b();
        cve.q((cve) s.b, (b4f) r.a());
        i((cve) s.a());
        return pwd.g;
    }

    public final fj0 u() {
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i = 0; i < 2; i++) {
                if (this.b == iArr[i]) {
                    return pwd.h;
                }
            }
            return pwd.f;
        }
    }

    public final xzd v(int i) {
        wtd.g("BillingClient", "Already connected or not opted into auto reconnection.");
        return new mzd(pwd.g);
    }

    public final dkb x(fj0 fj0Var, int i, String str, Exception exc) {
        A(i, 9, fj0Var, xvd.a(exc));
        wtd.i("BillingClient", str, exc);
        return new dkb(fj0Var, null, (byte) 18);
    }

    public final void y(int i, int i2, fj0 fj0Var) {
        try {
            int i3 = xvd.a;
            h(xvd.b(i, i2, fj0Var, null, bxe.b));
        } catch (Throwable th) {
            wtd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void z(int i, fj0 fj0Var, long j) {
        try {
            int i2 = xvd.a;
            try {
                this.h.E(xvd.b(i, 2, fj0Var, null, bxe.b), this.l, j);
            } catch (Throwable th) {
                wtd.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            wtd.i("BillingClient", "Unable to log.", th2);
        }
    }

    public ti0(aje ajeVar, Context context, bk bkVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = bod.a;
        this.c = "8.0.0";
        String w = w();
        this.d = w;
        this.g = context.getApplicationContext();
        yxe x = jye.x();
        x.b();
        jye.v((jye) x.b);
        if (w != null) {
            x.b();
            jye.w((jye) x.b, w);
        }
        String packageName = this.g.getPackageName();
        x.b();
        jye.t((jye) x.b, packageName);
        x.b();
        jye.q((jye) x.b, nextLong);
        x.b();
        jye.u((jye) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        jye.n((jye) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            jye.o((jye) x.b, i2);
        } catch (Throwable th) {
            wtd.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new dkb(this.g, (jye) x.a());
        wtd.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new ej0(this.g, null, this.h);
        this.x = ajeVar;
        this.g.getPackageName();
    }
}
