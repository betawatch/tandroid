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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class qk0 {
    public final Long A;
    public final x1e B;
    public final String c;
    public final String d;
    public volatile al0 f;
    public final Context g;
    public final t7b h;
    public volatile qzd i;
    public volatile e4e j;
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
    public final zt7 x;
    public final boolean y;
    public ExecutorService z;
    public final Object a = new Object();
    public volatile byte b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int l = 0;

    public qk0(zt7 zt7Var, Context context, yk0 yk0Var, ol olVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = l2e.a;
        this.c = "8.0.0";
        String v = v();
        this.d = v;
        this.g = context.getApplicationContext();
        fcf x = qcf.x();
        x.b();
        qcf.v((qcf) x.b);
        if (v != null) {
            x.b();
            qcf.w((qcf) x.b, v);
        }
        String packageName = this.g.getPackageName();
        x.b();
        qcf.t((qcf) x.b, packageName);
        x.b();
        qcf.q((qcf) x.b, nextLong);
        x.b();
        qcf.u((qcf) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        qcf.n((qcf) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            qcf.o((qcf) x.b, i2);
        } catch (Throwable th) {
            f8e.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new t7b(this.g, (qcf) x.a());
        if (yk0Var == null) {
            f8e.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new al0(this.g, yk0Var, this.h);
        this.x = zt7Var;
        this.y = false;
        this.g.getPackageName();
    }

    public static Future f(Callable callable, long j, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future submit = executorService.submit(callable);
            handler.postDelayed(new d25((Object) submit, (Object) runnable, (byte) 17), (long) (j * 0.95d));
            return submit;
        } catch (Exception e) {
            f8e.i("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    public static void p(qk0 qk0Var, int i) {
        if (i != 0) {
            qk0Var.k(0);
            return;
        }
        synchronized (qk0Var.a) {
            if (qk0Var.b == 3) {
                return;
            }
            qk0Var.k(2);
            al0 al0Var = qk0Var.f != null ? qk0Var.f : null;
            if (al0Var != null) {
                boolean z = qk0Var.u;
                IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                al0Var.b = z;
                k2g k2gVar = (k2g) al0Var.f;
                Context context = (Context) al0Var.a;
                k2gVar.a(context, intentFilter2);
                boolean z2 = al0Var.b;
                k2g k2gVar2 = (k2g) al0Var.e;
                if (z2) {
                    k2gVar2.b(context, intentFilter);
                } else {
                    k2gVar2.a(context, intentFilter);
                }
            }
        }
    }

    public static /* bridge */ /* synthetic */ boolean q(qk0 qk0Var) {
        boolean z;
        synchronized (qk0Var.a) {
            z = qk0Var.b == 1;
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

    public final void A(int i, bl0 bl0Var, long j, boolean z) {
        try {
            int i2 = hae.a;
            try {
                this.h.M(hae.b(i, 2, bl0Var, null, ibf.b), this.l, j, z);
            } catch (Throwable th) {
                f8e.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            f8e.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void B(int i, bl0 bl0Var, String str, long j, boolean z) {
        try {
            int i2 = hae.a;
            try {
                this.h.M(hae.b(i, 2, bl0Var, str, ibf.b), this.l, j, z);
            } catch (Throwable th) {
                f8e.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            f8e.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void C(bl0 bl0Var) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new dde((Object) this, (Object) bl0Var, (byte) 14));
    }

    public void a(jy2 jy2Var, ky2 ky2Var) {
        if (f(new ewd(this, ky2Var, jy2Var, (byte) 1), 30000L, new dde(this, ky2Var, jy2Var), r(), e()) == null) {
            bl0 u = u();
            x(25, 4, u);
            ky2Var.d(u);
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
    public bl0 b(Activity activity, final al0 al0Var) {
        String str;
        long j;
        String str2;
        bl0 bl0Var;
        z49 z49Var;
        bl0 bl0Var2;
        HashSet hashSet;
        bl0 a;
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
        if (this.f == null || ((yk0) this.f.c) == null) {
            bl0 bl0Var3 = zae.o;
            y(12, bl0Var3, nextLong);
            return bl0Var3;
        }
        try {
            f8e.g("BillingClient", "Already connected or not opted into auto reconnection.");
            bl0 bl0Var4 = zae.g;
            TimeUnit.MILLISECONDS.getClass();
            int i3 = bl0Var4.a;
            if (i3 == 0) {
                f8e.g("BillingClient", "Reconnection succeeded with result: " + i3);
            } else {
                f8e.h("BillingClient", "Reconnection failed with result: " + i3);
            }
        } catch (Exception e) {
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            f8e.i("BillingClient", "Error during reconnection attempt: ", e);
        }
        if (!o()) {
            bl0 bl0Var5 = zae.h;
            y(2, bl0Var5, nextLong);
            C(bl0Var5);
            return bl0Var5;
        }
        synchronized (this.a) {
            if (this.j != null) {
                this.j.getClass();
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll((ArrayList) al0Var.f);
        m6e m6eVar = (m6e) al0Var.e;
        Iterator it = arrayList.iterator();
        if ((it.hasNext() ? it.next() : null) != null) {
            qac.n();
            return null;
        }
        a6e a6eVar = (a6e) m6eVar.iterator();
        zk0 zk0Var = (zk0) (a6eVar.hasNext() ? a6eVar.next() : null);
        c59 c59Var = zk0Var.a;
        String str5 = c59Var.c;
        String str6 = c59Var.d;
        if (str6.equals("subs") && !this.k) {
            f8e.h("BillingClient", "Current client doesn't support subscriptions.");
            bl0 bl0Var6 = zae.j;
            A(9, bl0Var6, nextLong, false);
            C(bl0Var6);
            return bl0Var6;
        }
        if (((String) al0Var.a) == null && ((String) al0Var.c) == null) {
            v6e v6eVar = (v6e) al0Var.d;
            v6eVar.getClass();
            if (v6eVar.a == 0 && !al0Var.b) {
                m6e m6eVar2 = (m6e) al0Var.e;
                if (m6eVar2 != null) {
                    int size = m6eVar2.size();
                    for (int i4 = 0; i4 < size; i4++) {
                    }
                }
                if (arrayList.size() <= 1 && !this.q) {
                    f8e.h("BillingClient", "Current client doesn't support multi-item purchases.");
                    bl0 bl0Var7 = zae.k;
                    A(19, bl0Var7, nextLong, false);
                    C(bl0Var7);
                    return bl0Var7;
                }
                if (m6eVar.isEmpty() && !this.r) {
                    f8e.h("BillingClient", "Current client doesn't support purchases with ProductDetails.");
                    bl0 bl0Var8 = zae.m;
                    A(20, bl0Var8, nextLong, false);
                    C(bl0Var8);
                    return bl0Var8;
                }
                if (((m6e) al0Var.e).isEmpty()) {
                    zk0 zk0Var2 = (zk0) ((m6e) al0Var.e).get(0);
                    int i5 = 1;
                    while (i5 < ((m6e) al0Var.e).size()) {
                        zk0 zk0Var3 = (zk0) ((m6e) al0Var.e).get(i5);
                        str = str5;
                        if (zk0Var3.a.d.equals(zk0Var2.a.d) || zk0Var3.a.d.equals("play_pass_subs")) {
                            i5++;
                            str5 = str;
                        } else {
                            a = zae.a(5, "All products should have same ProductType.");
                        }
                    }
                    str = str5;
                    c59 c59Var2 = zk0Var2.a;
                    String optString = c59Var2.b.optString("packageName");
                    HashMap hashMap = new HashMap();
                    HashSet hashSet2 = new HashSet();
                    j = nextLong;
                    m6e m6eVar3 = (m6e) al0Var.e;
                    int size2 = m6eVar3.size();
                    str2 = str6;
                    int i6 = 0;
                    while (true) {
                        if (i6 < size2) {
                            m6e m6eVar4 = m6eVar3;
                            zk0 zk0Var4 = (zk0) m6eVar3.get(i6);
                            int i7 = size2;
                            c59 c59Var3 = zk0Var4.a;
                            int i8 = i6;
                            ArrayList arrayList2 = c59Var3.h;
                            String str7 = c59Var3.c;
                            if (arrayList2 != null) {
                                hashSet = hashSet2;
                                if (zk0Var4.b == null) {
                                    bl0Var = zae.a(5, "offerToken is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: " + str7);
                                    break;
                                }
                            } else {
                                hashSet = hashSet2;
                            }
                            if (hashMap.containsKey(str7)) {
                                bl0Var = zae.a(5, "ProductId can not be duplicated. Invalid product id: " + c59Var3.c + ".");
                                break;
                            }
                            hashMap.put(c59Var3.c, zk0Var4);
                            if (!c59Var2.d.equals("play_pass_subs") && !c59Var3.d.equals("play_pass_subs") && !optString.equals(c59Var3.b.optString("packageName"))) {
                                bl0Var = zae.a(5, "All products must have the same package name.");
                                break;
                            }
                            i6 = i8 + 1;
                            size2 = i7;
                            m6eVar3 = m6eVar4;
                            hashSet2 = hashSet;
                        } else {
                            Iterator it2 = hashSet2.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    String str8 = (String) it2.next();
                                    if (hashMap.containsKey(str8)) {
                                        bl0Var = zae.a(5, "OldProductId must not be one of the products to be purchased. Invalid old product id: " + str8 + ".");
                                        break;
                                    }
                                } else {
                                    ArrayList arrayList3 = c59Var2.i;
                                    String str9 = zk0Var2.b;
                                    if (str9 != null && arrayList3 != null) {
                                        int size3 = arrayList3.size();
                                        int i9 = 0;
                                        while (true) {
                                            if (i9 >= size3) {
                                                z49Var = null;
                                                break;
                                            }
                                            Object obj2 = arrayList3.get(i9);
                                            i9++;
                                            z49Var = (z49) obj2;
                                            if (str9.equals(z49Var.d)) {
                                                break;
                                            }
                                        }
                                        if (z49Var != null && z49Var.g != null) {
                                            bl0Var = zae.a(5, "Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay.");
                                        }
                                    }
                                    bl0Var = zae.g;
                                }
                            }
                        }
                    }
                    bl0Var2 = bl0Var;
                    if (bl0Var2 != zae.g) {
                        A(v28.s1, bl0Var2, j, false);
                        C(bl0Var2);
                        return bl0Var2;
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
                        int i10 = f8e.a;
                        z = false;
                        final ?? bundle = new Bundle();
                        f8e.b(bundle, str10, str11, longValue);
                        bundle.putLong("billingClientTransactionId", j5);
                        byte b2 = ((v6e) al0Var.d).a;
                        if (b2 != 0) {
                            bundle.putInt("prorationMode", b2);
                        }
                        if (!TextUtils.isEmpty((String) al0Var.a)) {
                            bundle.putString("accountId", (String) al0Var.a);
                        }
                        if (!TextUtils.isEmpty((String) al0Var.c)) {
                            bundle.putString("obfuscatedProfileId", (String) al0Var.c);
                        }
                        if (!TextUtils.isEmpty((String) ((v6e) al0Var.d).b)) {
                            bundle.putString("oldSkuPurchaseToken", (String) ((v6e) al0Var.d).b);
                        }
                        ((v6e) al0Var.d).getClass();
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
                        a6e listIterator = ((m6e) al0Var.e).listIterator(0);
                        while (listIterator.hasNext()) {
                        }
                        if (!arrayList4.isEmpty()) {
                            xge n = ehe.n();
                            n.b();
                            ehe.o((ehe) n.b, arrayList4);
                            bundle.putByteArray("subscriptionProductReplacementParamsList", ((ehe) n.a()).a());
                        }
                        if (arrayList.isEmpty()) {
                            ArrayList arrayList5 = new ArrayList(m6eVar.size() - 1);
                            ArrayList arrayList6 = new ArrayList(m6eVar.size() - 1);
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = new ArrayList();
                            int i11 = 0;
                            while (i11 < m6eVar.size()) {
                                zk0 zk0Var5 = (zk0) m6eVar.get(i11);
                                c59 c59Var4 = zk0Var5.a;
                                long j6 = j5;
                                if (!c59Var4.f.isEmpty()) {
                                    arrayList7.add(c59Var4.f);
                                }
                                arrayList8.add(zk0Var5.b);
                                String str12 = c59Var4.g;
                                ArrayList arrayList11 = c59Var4.i;
                                if (arrayList11 != null && !arrayList11.isEmpty()) {
                                    ArrayList arrayList12 = c59Var4.i;
                                    int size4 = arrayList12.size();
                                    int i12 = 0;
                                    while (i12 < size4) {
                                        Object obj3 = arrayList12.get(i12);
                                        i12++;
                                        ArrayList arrayList13 = arrayList12;
                                        z49 z49Var2 = (z49) obj3;
                                        String str13 = str12;
                                        if (!TextUtils.isEmpty(z49Var2.f)) {
                                            str4 = z49Var2.f;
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
                                    arrayList5.add(((zk0) m6eVar.get(i11)).a.c);
                                    arrayList6.add(((zk0) m6eVar.get(i11)).a.d);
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
                                throw jz6.k(it3);
                            }
                            if (!arrayList14.isEmpty()) {
                                bundle.putStringArrayList("skuDetailsTokens", arrayList14);
                            }
                            if (arrayList.size() > 1) {
                                ArrayList arrayList15 = new ArrayList(arrayList.size() - 1);
                                ArrayList arrayList16 = new ArrayList(arrayList.size() - 1);
                                if (1 < arrayList.size()) {
                                    arrayList.get(1).getClass();
                                    qac.n();
                                    return null;
                                }
                                bundle.putStringArrayList("additionalSkus", arrayList15);
                                bundle.putStringArrayList("additionalSkuTypes", arrayList16);
                            }
                            j2 = j5;
                        }
                        if (bundle.containsKey("SKU_OFFER_ID_TOKEN_LIST") && !this.o) {
                            bl0 bl0Var9 = zae.l;
                            A(21, bl0Var9, j2, false);
                            C(bl0Var9);
                            return bl0Var9;
                        }
                        if (TextUtils.isEmpty(zk0Var.a.b.optString("packageName"))) {
                            z4 = false;
                        } else {
                            bundle.putString("skuPackageName", zk0Var.a.b.optString("packageName"));
                            z4 = true;
                        }
                        Intent intent = activity.getIntent();
                        if (intent == null) {
                            f8e.h("BillingClient", "Activity's intent is null.");
                        } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                            String stringExtra = intent.getStringExtra("PROXY_PACKAGE");
                            bundle.putString("proxyPackage", stringExtra);
                            try {
                                bundle.putString("proxyPackageVersion", this.g.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                            } catch (PackageManager.NameNotFoundException unused) {
                                bundle.putString("proxyPackageVersion", "package not found");
                            }
                        }
                        final int i13 = (!this.r || m6eVar.isEmpty()) ? (this.p && z4) ? 15 : this.n ? 9 : 6 : 17;
                        final String str14 = str;
                        final ?? r4 = str2;
                        f = f(new Callable(i13, str14, r4, al0Var, bundle) { // from class: e8g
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
                                qzd qzdVar;
                                qk0 qk0Var = qk0.this;
                                byte b3 = this.b;
                                String str15 = this.c;
                                String str16 = this.d;
                                Bundle bundle2 = this.e;
                                try {
                                    synchronized (qk0Var.a) {
                                        qzdVar = qk0Var.i;
                                    }
                                    if (qzdVar == null) {
                                        return f8e.c(v28.r1, zae.h);
                                    }
                                    return ((fzd) qzdVar).b0(b3, qk0Var.g.getPackageName(), str15, str16, bundle2);
                                } catch (DeadObjectException e2) {
                                    bl0 bl0Var10 = zae.h;
                                    String a2 = hae.a(e2);
                                    c = f8e.c(5, bl0Var10);
                                    if (a2 != null) {
                                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                                    }
                                    return c;
                                } catch (Exception e3) {
                                    bl0 bl0Var11 = zae.f;
                                    String a3 = hae.a(e3);
                                    c = f8e.c(5, bl0Var11);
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
                        f = f(new ewd(this, str, r42, (byte) 7), 5000L, null, this.e, e());
                        j3 = r42;
                    }
                    try {
                        if (f == null) {
                            try {
                                bl0 bl0Var10 = zae.b;
                                A(25, bl0Var10, j2, z);
                                C(bl0Var10);
                                return bl0Var10;
                            } catch (CancellationException e2) {
                                e = e2;
                                z5 = z;
                                j3 = j2;
                                f8e.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                                bl0 bl0Var11 = zae.i;
                                B(4, bl0Var11, hae.a(e), j3, z5);
                                C(bl0Var11);
                                return bl0Var11;
                            } catch (TimeoutException e3) {
                                e = e3;
                                z5 = z;
                                j3 = j2;
                                f8e.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                                bl0 bl0Var112 = zae.i;
                                B(4, bl0Var112, hae.a(e), j3, z5);
                                C(bl0Var112);
                                return bl0Var112;
                            } catch (Exception e4) {
                                e = e4;
                                z5 = z;
                                j3 = j2;
                                f8e.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                                bl0 bl0Var12 = zae.h;
                                B(5, bl0Var12, hae.a(e), j3, z5);
                                C(bl0Var12);
                                return bl0Var12;
                            }
                        }
                        z5 = z;
                        j3 = j2;
                        Bundle bundle2 = (Bundle) f.get(5000L, TimeUnit.MILLISECONDS);
                        int a2 = f8e.a("BillingClient", bundle2);
                        String f2 = f8e.f("BillingClient", bundle2);
                        if (a2 == 0) {
                            Intent intent2 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
                            intent2.putExtra("BUY_INTENT", (PendingIntent) bundle2.getParcelable("BUY_INTENT"));
                            intent2.putExtra("billingClientTransactionId", j3);
                            intent2.putExtra("wasServiceAutoReconnected", z5);
                            activity.startActivity(intent2);
                            return zae.g;
                        }
                        f8e.h("BillingClient", "Unable to buy item, Error response code: " + a2);
                        bl0 a3 = zae.a(a2, f2);
                        try {
                            if (bundle2 != null) {
                                try {
                                    obj = bundle2.get("LOG_REASON");
                                } catch (Throwable th) {
                                    f8e.h("BillingClient", "Failed to get log reason from bundle: ".concat(String.valueOf(th.getMessage())));
                                }
                                if (obj != null) {
                                    if (obj instanceof Integer) {
                                        b = u9e.b(((Integer) obj).intValue());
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
                                                f8e.h("BillingClient", "Failed to get additional log details from bundle: ".concat(String.valueOf(th2.getMessage())));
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
                                    f8e.h("BillingClient", "Unexpected type for bundle log reason: " + obj.getClass().getName());
                                }
                            }
                            B(i2, a3, str3, j4, z2);
                            C(a3);
                            return a3;
                        } catch (CancellationException e5) {
                            e = e5;
                            j3 = j4;
                            z5 = z2;
                            f8e.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                            bl0 bl0Var1122 = zae.i;
                            B(4, bl0Var1122, hae.a(e), j3, z5);
                            C(bl0Var1122);
                            return bl0Var1122;
                        } catch (TimeoutException e6) {
                            e = e6;
                            j3 = j4;
                            z5 = z2;
                            f8e.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                            bl0 bl0Var11222 = zae.i;
                            B(4, bl0Var11222, hae.a(e), j3, z5);
                            C(bl0Var11222);
                            return bl0Var11222;
                        } catch (Exception e7) {
                            e = e7;
                            j3 = j4;
                            z5 = z2;
                            f8e.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                            bl0 bl0Var122 = zae.h;
                            B(5, bl0Var122, hae.a(e), j3, z5);
                            C(bl0Var122);
                            return bl0Var122;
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
                        f8e.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        bl0 bl0Var112222 = zae.i;
                        B(4, bl0Var112222, hae.a(e), j3, z5);
                        C(bl0Var112222);
                        return bl0Var112222;
                    } catch (TimeoutException e9) {
                        e = e9;
                        f8e.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        bl0 bl0Var1122222 = zae.i;
                        B(4, bl0Var1122222, hae.a(e), j3, z5);
                        C(bl0Var1122222);
                        return bl0Var1122222;
                    } catch (Exception e10) {
                        e = e10;
                        f8e.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                        bl0 bl0Var1222 = zae.h;
                        B(5, bl0Var1222, hae.a(e), j3, z5);
                        C(bl0Var1222);
                        return bl0Var1222;
                    }
                } else {
                    a = zae.g;
                    str = str5;
                }
                j = nextLong;
                bl0Var2 = a;
                str2 = str6;
                if (bl0Var2 != zae.g) {
                }
            }
        }
        if (!this.m) {
            f8e.h("BillingClient", "Current client doesn't support extra params for buy intent.");
            bl0 bl0Var13 = zae.e;
            A(18, bl0Var13, nextLong, false);
            C(bl0Var13);
            return bl0Var13;
        }
        if (arrayList.size() <= 1) {
        }
        if (m6eVar.isEmpty()) {
        }
        if (((m6e) al0Var.e).isEmpty()) {
        }
        j = nextLong;
        bl0Var2 = a;
        str2 = str6;
        if (bl0Var2 != zae.g) {
        }
    }

    public void c(r29 r29Var, wg0 wg0Var) {
        if (f(new ewd(this, wg0Var, r29Var, (byte) 2), 30000L, new d25((Object) this, (Object) wg0Var, (byte) 18), r(), e()) == null) {
            bl0 u = u();
            x(25, 7, u);
            a6e a6eVar = m6e.b;
            ((xk0) wg0Var.b).b(u, v8e.e);
        }
    }

    public void d(yk0 yk0Var) {
        l(yk0Var);
    }

    public final synchronized ExecutorService e() {
        ExecutorService executorService;
        executorService = this.z;
        if (executorService == null) {
            executorService = Executors.newFixedThreadPool(f8e.a, new w58(this));
            this.z = executorService;
        }
        return executorService;
    }

    public final void g(ky2 ky2Var, String str, bl0 bl0Var, int i, String str2, Exception exc) {
        f8e.i("BillingClient", str2, exc);
        z(i, 4, bl0Var, hae.a(exc));
        ky2Var.d(bl0Var);
    }

    public final void h(k8f k8fVar) {
        try {
            t7b t7bVar = this.h;
            int i = this.l;
            t7bVar.getClass();
            try {
                fcf fcfVar = (fcf) ((qcf) t7bVar.b).g();
                fcfVar.b();
                qcf.p((qcf) fcfVar.b, i);
                t7bVar.b = (qcf) fcfVar.a();
                t7bVar.J(k8fVar);
            } catch (Throwable th) {
                f8e.i("BillingLogger", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            f8e.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void i(k9f k9fVar) {
        try {
            t7b t7bVar = this.h;
            int i = this.l;
            t7bVar.getClass();
            try {
                fcf fcfVar = (fcf) ((qcf) t7bVar.b).g();
                fcfVar.b();
                qcf.p((qcf) fcfVar.b, i);
                qcf qcfVar = (qcf) fcfVar.a();
                t7bVar.b = qcfVar;
                try {
                    t7bVar.R(k9fVar, qcfVar);
                } catch (Throwable th) {
                    f8e.i("BillingLogger", "Unable to log.", th);
                }
            } catch (Throwable th2) {
                f8e.i("BillingLogger", "Unable to log.", th2);
            }
        } catch (Throwable th3) {
            f8e.i("BillingClient", "Unable to log.", th3);
        }
    }

    public final void j(int i, bl0 bl0Var) {
        try {
            int i2 = hae.a;
            y7f y7fVar = (y7f) hae.b(i, 6, bl0Var, null, ibf.b).g();
            aif r = iif.r();
            r.c(false);
            r.d();
            y7fVar.d(r);
            h((k8f) y7fVar.a());
        } catch (Throwable th) {
            f8e.i("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(int i) {
        synchronized (this.a) {
            if (this.b == 3) {
                return;
            }
            byte b = this.b;
            f8e.g("BillingClient", "Setting clientState from " + (b != 0 ? b != 1 ? b != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED") + " to " + (i != 0 ? i != 1 ? i != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED"));
            this.b = i;
        }
    }

    public final void l(rk0 rk0Var) {
        int i;
        bl0 bl0Var;
        bl0 bl0Var2;
        synchronized (this.a) {
            if (o()) {
                bl0Var = t();
            } else {
                if (this.b == 1) {
                    f8e.h("BillingClient", "Client is already in the process of connecting to billing service.");
                    bl0Var2 = zae.c;
                    j(37, bl0Var2);
                } else if (this.b == 3) {
                    f8e.h("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                    bl0Var2 = zae.h;
                    j(38, bl0Var2);
                } else {
                    k(1);
                    m();
                    f8e.g("BillingClient", "Starting in-app billing setup.");
                    this.j = new e4e(this, rk0Var);
                    q4e q4eVar = this.j.b;
                    q4eVar.c = 0L;
                    q4eVar.b = false;
                    q4eVar.a();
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
                                f8e.h("BillingClient", "The device doesn't have valid Play Store.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                intent2.putExtra("playBillingLibraryVersion", this.c);
                                synchronized (this.a) {
                                    if (this.b == 2) {
                                        bl0Var = t();
                                    } else if (this.b != 1) {
                                        f8e.h("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                        bl0Var2 = zae.h;
                                        j(v28.p1, bl0Var2);
                                    } else {
                                        e4e e4eVar = this.j;
                                        if (this.g.bindService(intent2, e4eVar, 1)) {
                                            f8e.g("BillingClient", "Service was bonded successfully.");
                                            bl0Var = null;
                                        } else {
                                            f8e.h("BillingClient", "Connection to Billing service is blocked.");
                                            i = 39;
                                        }
                                    }
                                }
                            }
                        } else {
                            f8e.h("BillingClient", "The device doesn't have valid Play Store.");
                        }
                    }
                    k(0);
                    f8e.g("BillingClient", "Billing service unavailable on device.");
                    bl0 bl0Var3 = zae.a;
                    j(i, bl0Var3);
                    bl0Var = bl0Var3;
                }
                bl0Var = bl0Var2;
            }
        }
        if (bl0Var != null) {
            rk0Var.a(bl0Var);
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
                        f8e.i("BillingClient", "There was an exception while unbinding service!", th);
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
        x1e x1eVar = this.B;
        if (x1eVar == null) {
            pod.j("ticker");
            return false;
        }
        long a = x1eVar.a();
        long j = 30000;
        int i = 1;
        long j2 = 30000;
        while (i <= 3) {
            try {
            } catch (Exception e) {
                if (e instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                f8e.i("BillingClient", "Error during reconnection attempt: ", e);
            }
            if (Math.max(0L, j2) <= 0) {
                f8e.h("BillingClient", "No time remaining for reconnection attempt.");
                return o();
            }
            f8e.g("BillingClient", "Already connected or not opted into auto reconnection.");
            bl0 bl0Var = zae.g;
            timeUnit.getClass();
            int i2 = bl0Var.a;
            if (i2 == 0) {
                f8e.g("BillingClient", "Reconnection succeeded with result: " + i2);
                return o();
            }
            f8e.h("BillingClient", "Reconnection failed with result: " + i2);
            j2 = j - (((x1eVar.a() - a) + 0) / 1000000);
            long j3 = j;
            long pow = ((long) Math.pow(2.0d, i - 1)) * 1000;
            if (j2 < pow) {
                f8e.h("BillingClient", "Reconnection failed due to timeout limit reached.");
                return o();
            }
            if (i < 3 && pow > 0) {
                try {
                    Thread.sleep(pow);
                    j2 = j3 - (((x1eVar.a() - a) + 0) / 1000000);
                } catch (InterruptedException e2) {
                    Thread.currentThread().interrupt();
                    f8e.i("BillingClient", "Error sleeping during reconnection attempt: ", e2);
                }
            }
            i++;
            j = j3;
        }
        f8e.h("BillingClient", "Max retries reached.");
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

    public final lr s(bl0 bl0Var, int i, String str, Exception exc) {
        f8e.i("BillingClient", str, exc);
        z(i, 7, bl0Var, hae.a(exc));
        return new lr(bl0Var.a, bl0Var.c, new ArrayList(), new ArrayList());
    }

    public final bl0 t() {
        f8e.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        s8f s = k9f.s();
        s.b();
        k9f.r((k9f) s.b, 6);
        aif r = iif.r();
        r.b();
        iif.q((iif) r.b);
        r.c(false);
        r.d();
        s.b();
        k9f.q((k9f) s.b, (iif) r.a());
        i((k9f) s.a());
        return zae.g;
    }

    public final bl0 u() {
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i = 0; i < 2; i++) {
                if (this.b == iArr[i]) {
                    return zae.h;
                }
            }
            return zae.f;
        }
    }

    public final t7b w(bl0 bl0Var, int i, String str, Exception exc) {
        z(i, 9, bl0Var, hae.a(exc));
        f8e.i("BillingClient", str, exc);
        return new t7b(bl0Var, null, false, (byte) 21);
    }

    public final void x(int i, int i2, bl0 bl0Var) {
        try {
            int i3 = hae.a;
            h(hae.b(i, i2, bl0Var, null, ibf.b));
        } catch (Throwable th) {
            f8e.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void y(int i, bl0 bl0Var, long j) {
        try {
            int i2 = hae.a;
            try {
                this.h.K(hae.b(i, 2, bl0Var, null, ibf.b), this.l, j);
            } catch (Throwable th) {
                f8e.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            f8e.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void z(int i, int i2, bl0 bl0Var, String str) {
        try {
            int i3 = hae.a;
            h(hae.b(i, i2, bl0Var, str, ibf.b));
        } catch (Throwable th) {
            f8e.i("BillingClient", "Unable to log.", th);
        }
    }

    public qk0(zt7 zt7Var, Context context, ol olVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = l2e.a;
        this.c = "8.0.0";
        String v = v();
        this.d = v;
        this.g = context.getApplicationContext();
        fcf x = qcf.x();
        x.b();
        qcf.v((qcf) x.b);
        if (v != null) {
            x.b();
            qcf.w((qcf) x.b, v);
        }
        String packageName = this.g.getPackageName();
        x.b();
        qcf.t((qcf) x.b, packageName);
        x.b();
        qcf.q((qcf) x.b, nextLong);
        x.b();
        qcf.u((qcf) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        qcf.n((qcf) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            qcf.o((qcf) x.b, i2);
        } catch (Throwable th) {
            f8e.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new t7b(this.g, (qcf) x.a());
        f8e.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new al0(this.g, null, this.h);
        this.x = zt7Var;
        this.g.getPackageName();
    }
}
