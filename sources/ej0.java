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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class ej0 extends b4e {
    public final Long A;
    public final kqd B;
    public final String c;
    public final String d;
    public volatile pj0 f;
    public final Context g;
    public final ugc h;
    public volatile bod i;
    public volatile ssd j;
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
    public final yle x;
    public final boolean y;
    public ExecutorService z;
    public final Object a = new Object();
    public volatile byte b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int l = 0;

    public ej0(yle yleVar, Context context, mj0 mj0Var, nk nkVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = yqd.a;
        this.c = "8.0.0";
        String w = w();
        this.d = w;
        this.g = context.getApplicationContext();
        u0f x = f1f.x();
        x.b();
        f1f.v((f1f) x.b);
        if (w != null) {
            x.b();
            f1f.w((f1f) x.b, w);
        }
        String packageName = this.g.getPackageName();
        x.b();
        f1f.t((f1f) x.b, packageName);
        x.b();
        f1f.q((f1f) x.b, nextLong);
        x.b();
        f1f.u((f1f) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        f1f.n((f1f) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            f1f.o((f1f) x.b, i2);
        } catch (Throwable th) {
            swd.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new ugc(this.g, (f1f) x.a());
        if (mj0Var == null) {
            swd.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new pj0(this.g, mj0Var, this.h);
        this.x = yleVar;
        this.y = false;
        this.g.getPackageName();
    }

    public static Future f(Callable callable, long j, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future submit = executorService.submit(callable);
            handler.postDelayed(new p1e(submit, runnable, (byte) 14), (long) (j * 0.95d));
            return submit;
        } catch (Exception e) {
            swd.i("BillingClient", "Async task throws exception!", e);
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
                brf brfVar = (brf) pj0Var.f;
                Context context = (Context) pj0Var.a;
                brfVar.a(context, intentFilter2);
                boolean z2 = pj0Var.b;
                brf brfVar2 = (brf) pj0Var.e;
                if (z2) {
                    brfVar2.b(context, intentFilter);
                } else {
                    brfVar2.a(context, intentFilter);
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
            int i3 = uyd.a;
            h(uyd.b(i, i2, qj0Var, str, xze.b));
        } catch (Throwable th) {
            swd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void B(int i, qj0 qj0Var, long j, boolean z) {
        try {
            int i2 = uyd.a;
            try {
                this.h.F(uyd.b(i, 2, qj0Var, null, xze.b), this.l, j, z);
            } catch (Throwable th) {
                swd.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            swd.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void C(int i, qj0 qj0Var, String str, long j, boolean z) {
        try {
            int i2 = uyd.a;
            try {
                this.h.F(uyd.b(i, 2, qj0Var, str, xze.b), this.l, j, z);
            } catch (Throwable th) {
                swd.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            swd.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void D(qj0 qj0Var) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new yw4((Object) this, (Object) qj0Var, (byte) 16));
    }

    public void a(cw2 cw2Var, dw2 dw2Var) {
        if (f(new lkd(this, dw2Var, cw2Var, (byte) 1), 30000L, new yw4(this, dw2Var, cw2Var), r(), e()) == null) {
            qj0 u = u();
            y(25, 4, u);
            dw2Var.d(u);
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
        rx8 rx8Var;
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
            qj0 qj0Var3 = mzd.o;
            z(12, qj0Var3, nextLong);
            return qj0Var3;
        }
        try {
            u2e v = v(1);
            TimeUnit.MILLISECONDS.getClass();
            int i4 = ((qj0) ((j2e) v).a).a;
            if (i4 == 0) {
                swd.g("BillingClient", "Reconnection succeeded with result: " + i4);
            } else {
                swd.h("BillingClient", "Reconnection failed with result: " + i4);
            }
        } catch (Exception e) {
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            swd.i("BillingClient", "Error during reconnection attempt: ", e);
        }
        if (!o()) {
            qj0 qj0Var4 = mzd.h;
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
        avd avdVar = (avd) pj0Var.e;
        Iterator it = arrayList.iterator();
        if ((it.hasNext() ? it.next() : null) != null) {
            rfc.e();
            return null;
        }
        oud oudVar = (oud) avdVar.iterator();
        nj0 nj0Var = (nj0) (oudVar.hasNext() ? oudVar.next() : null);
        ux8 ux8Var = nj0Var.a;
        String str5 = ux8Var.c;
        String str6 = ux8Var.d;
        if (str6.equals("subs") && !this.k) {
            swd.h("BillingClient", "Current client doesn't support subscriptions.");
            qj0 qj0Var5 = mzd.j;
            B(9, qj0Var5, nextLong, z);
            D(qj0Var5);
            return qj0Var5;
        }
        if (((String) pj0Var.a) == null && ((String) pj0Var.c) == null) {
            oj0 oj0Var = (oj0) pj0Var.d;
            oj0Var.getClass();
            if (oj0Var.a == 0 && !pj0Var.b) {
                avd avdVar2 = (avd) pj0Var.e;
                if (avdVar2 != null) {
                    int size = avdVar2.size();
                    r16 = 0;
                    for (int i5 = i; i5 < size; i5++) {
                    }
                } else {
                    r16 = 0;
                }
                if (arrayList.size() <= 1 && !this.q) {
                    swd.h("BillingClient", "Current client doesn't support multi-item purchases.");
                    qj0 qj0Var6 = mzd.k;
                    B(19, qj0Var6, nextLong, z);
                    D(qj0Var6);
                    return qj0Var6;
                }
                if (avdVar.isEmpty() && !this.r) {
                    swd.h("BillingClient", "Current client doesn't support purchases with ProductDetails.");
                    qj0 qj0Var7 = mzd.m;
                    B(20, qj0Var7, nextLong, z);
                    D(qj0Var7);
                    return qj0Var7;
                }
                if (((avd) pj0Var.e).isEmpty()) {
                    nj0 nj0Var2 = (nj0) ((avd) pj0Var.e).get(i);
                    int i6 = 1;
                    while (true) {
                        str = str5;
                        if (i6 < ((avd) pj0Var.e).size()) {
                            nj0 nj0Var3 = (nj0) ((avd) pj0Var.e).get(i6);
                            int i7 = i6;
                            if (!nj0Var3.a.d.equals(nj0Var2.a.d) && !nj0Var3.a.d.equals("play_pass_subs")) {
                                a = mzd.a(5, "All products should have same ProductType.");
                                break;
                            }
                            i6 = i7 + 1;
                            str5 = str;
                        } else {
                            ux8 ux8Var2 = nj0Var2.a;
                            String optString = ux8Var2.b.optString("packageName");
                            HashMap hashMap = new HashMap();
                            HashSet hashSet = new HashSet();
                            j = nextLong;
                            avd avdVar3 = (avd) pj0Var.e;
                            int size2 = avdVar3.size();
                            z2 = z;
                            int i8 = 0;
                            while (true) {
                                if (i8 < size2) {
                                    avd avdVar4 = avdVar3;
                                    nj0 nj0Var4 = (nj0) avdVar3.get(i8);
                                    int i9 = size2;
                                    ux8 ux8Var3 = nj0Var4.a;
                                    int i10 = i8;
                                    ArrayList arrayList2 = ux8Var3.h;
                                    String str7 = ux8Var3.c;
                                    if (arrayList2 != null) {
                                        str2 = str6;
                                        if (nj0Var4.b == null) {
                                            qj0Var = mzd.a(5, "offerToken is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: " + str7);
                                            break;
                                        }
                                    } else {
                                        str2 = str6;
                                    }
                                    if (hashMap.containsKey(str7)) {
                                        qj0Var = mzd.a(5, "ProductId can not be duplicated. Invalid product id: " + ux8Var3.c + ".");
                                        break;
                                    }
                                    hashMap.put(ux8Var3.c, nj0Var4);
                                    if (!ux8Var2.d.equals("play_pass_subs") && !ux8Var3.d.equals("play_pass_subs") && !optString.equals(ux8Var3.b.optString("packageName"))) {
                                        qj0Var = mzd.a(5, "All products must have the same package name.");
                                        break;
                                    }
                                    i8 = i10 + 1;
                                    size2 = i9;
                                    avdVar3 = avdVar4;
                                    str6 = str2;
                                } else {
                                    str2 = str6;
                                    Iterator it2 = hashSet.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            String str8 = (String) it2.next();
                                            if (hashMap.containsKey(str8)) {
                                                qj0Var = mzd.a(5, "OldProductId must not be one of the products to be purchased. Invalid old product id: " + str8 + ".");
                                                break;
                                            }
                                        } else {
                                            ArrayList arrayList3 = ux8Var2.i;
                                            String str9 = nj0Var2.b;
                                            if (str9 != null && arrayList3 != null) {
                                                int size3 = arrayList3.size();
                                                int i11 = 0;
                                                while (true) {
                                                    if (i11 >= size3) {
                                                        rx8Var = r16;
                                                        break;
                                                    }
                                                    Object obj2 = arrayList3.get(i11);
                                                    i11++;
                                                    rx8Var = (rx8) obj2;
                                                    if (str9.equals(rx8Var.d)) {
                                                        break;
                                                    }
                                                }
                                                if (rx8Var != null && rx8Var.g != null) {
                                                    qj0Var = mzd.a(5, "Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay.");
                                                }
                                            }
                                            qj0Var = mzd.g;
                                        }
                                    }
                                }
                            }
                            qj0Var2 = qj0Var;
                        }
                    }
                } else {
                    a = mzd.g;
                    str = str5;
                }
                j = nextLong;
                z2 = z;
                qj0Var2 = a;
                str2 = str6;
                if (qj0Var2 == mzd.g) {
                    B(uv7.s1, qj0Var2, j, z2);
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
                    int i12 = swd.a;
                    z3 = z8;
                    final ?? bundle = new Bundle();
                    swd.b(bundle, str10, str11, longValue);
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
                    oud listIterator = ((avd) pj0Var.e).listIterator(0);
                    while (listIterator.hasNext()) {
                    }
                    if (!arrayList4.isEmpty()) {
                        l5e n = s5e.n();
                        n.b();
                        s5e.o((s5e) n.b, arrayList4);
                        bundle.putByteArray("subscriptionProductReplacementParamsList", ((s5e) n.a()).a());
                    }
                    if (arrayList.isEmpty()) {
                        ArrayList arrayList5 = new ArrayList(avdVar.size() - 1);
                        ArrayList arrayList6 = new ArrayList(avdVar.size() - 1);
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        int i13 = 0;
                        while (i13 < avdVar.size()) {
                            nj0 nj0Var5 = (nj0) avdVar.get(i13);
                            ux8 ux8Var4 = nj0Var5.a;
                            long j6 = j5;
                            if (!ux8Var4.f.isEmpty()) {
                                arrayList7.add(ux8Var4.f);
                            }
                            arrayList8.add(nj0Var5.b);
                            String str12 = ux8Var4.g;
                            ArrayList arrayList11 = ux8Var4.i;
                            if (arrayList11 != null && !arrayList11.isEmpty()) {
                                ArrayList arrayList12 = ux8Var4.i;
                                int size4 = arrayList12.size();
                                int i14 = 0;
                                while (i14 < size4) {
                                    Object obj3 = arrayList12.get(i14);
                                    i14++;
                                    ArrayList arrayList13 = arrayList12;
                                    rx8 rx8Var2 = (rx8) obj3;
                                    String str13 = str12;
                                    if (!TextUtils.isEmpty(rx8Var2.f)) {
                                        str4 = rx8Var2.f;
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
                                arrayList5.add(((nj0) avdVar.get(i13)).a.c);
                                arrayList6.add(((nj0) avdVar.get(i13)).a.d);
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
                            throw g37.l(it3);
                        }
                        if (!arrayList14.isEmpty()) {
                            bundle.putStringArrayList("skuDetailsTokens", arrayList14);
                        }
                        if (arrayList.size() > 1) {
                            ArrayList arrayList15 = new ArrayList(arrayList.size() - 1);
                            ArrayList arrayList16 = new ArrayList(arrayList.size() - 1);
                            if (1 < arrayList.size()) {
                                arrayList.get(1).getClass();
                                rfc.e();
                                return r16;
                            }
                            bundle.putStringArrayList("additionalSkus", arrayList15);
                            bundle.putStringArrayList("additionalSkuTypes", arrayList16);
                        }
                        j2 = j5;
                    }
                    if (bundle.containsKey("SKU_OFFER_ID_TOKEN_LIST") && !this.o) {
                        qj0 qj0Var8 = mzd.l;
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
                        swd.h("BillingClient", "Activity's intent is null.");
                    } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                        String stringExtra = intent.getStringExtra("PROXY_PACKAGE");
                        bundle.putString("proxyPackage", stringExtra);
                        try {
                            bundle.putString("proxyPackageVersion", this.g.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                        } catch (PackageManager.NameNotFoundException unused) {
                            bundle.putString("proxyPackageVersion", "package not found");
                        }
                    }
                    final int i15 = (!this.r || avdVar.isEmpty()) ? (this.p && z7) ? 15 : this.n ? 9 : 6 : 17;
                    final String str14 = str;
                    final ?? r4 = str2;
                    f = f(new Callable(i15, str14, r4, pj0Var, bundle) { // from class: vwf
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
                            bod bodVar;
                            ej0 ej0Var = ej0.this;
                            byte b2 = this.b;
                            String str15 = this.c;
                            String str16 = this.d;
                            Bundle bundle2 = this.e;
                            try {
                                synchronized (ej0Var.a) {
                                    bodVar = ej0Var.i;
                                }
                                if (bodVar == null) {
                                    return swd.c(mzd.h, uv7.r1);
                                }
                                return ((qnd) bodVar).b0(b2, ej0Var.g.getPackageName(), str15, str16, bundle2);
                            } catch (DeadObjectException e2) {
                                qj0 qj0Var9 = mzd.h;
                                String a2 = uyd.a(e2);
                                c = swd.c(qj0Var9, 5);
                                if (a2 != null) {
                                    c.putString("ADDITIONAL_LOG_DETAILS", a2);
                                }
                                return c;
                            } catch (Exception e3) {
                                qj0 qj0Var10 = mzd.f;
                                String a3 = uyd.a(e3);
                                c = swd.c(qj0Var10, 5);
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
                    f = f(new lkd(this, str, r42, (byte) 7), 5000L, null, this.e, e());
                    j3 = r42;
                    z4 = z8;
                }
                try {
                    if (f == null) {
                        try {
                            qj0 qj0Var9 = mzd.b;
                            B(25, qj0Var9, j2, z3);
                            D(qj0Var9);
                            return qj0Var9;
                        } catch (CancellationException e2) {
                            e = e2;
                            j3 = j2;
                            z4 = z3;
                            swd.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                            qj0 qj0Var10 = mzd.i;
                            C(4, qj0Var10, uyd.a(e), j3, z4);
                            D(qj0Var10);
                            return qj0Var10;
                        } catch (TimeoutException e3) {
                            e = e3;
                            j3 = j2;
                            z4 = z3;
                            swd.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                            qj0 qj0Var102 = mzd.i;
                            C(4, qj0Var102, uyd.a(e), j3, z4);
                            D(qj0Var102);
                            return qj0Var102;
                        } catch (Exception e4) {
                            e = e4;
                            j3 = j2;
                            z4 = z3;
                            swd.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                            qj0 qj0Var11 = mzd.h;
                            C(5, qj0Var11, uyd.a(e), j3, z4);
                            D(qj0Var11);
                            return qj0Var11;
                        }
                    }
                    long j7 = j2;
                    boolean z11 = z3;
                    Bundle bundle2 = (Bundle) f.get(5000L, TimeUnit.MILLISECONDS);
                    int a2 = swd.a("BillingClient", bundle2);
                    String f2 = swd.f("BillingClient", bundle2);
                    if (a2 == 0) {
                        Intent intent2 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
                        intent2.putExtra("BUY_INTENT", (PendingIntent) bundle2.getParcelable("BUY_INTENT"));
                        intent2.putExtra("billingClientTransactionId", j7);
                        intent2.putExtra("wasServiceAutoReconnected", z11);
                        activity.startActivity(intent2);
                        return mzd.g;
                    }
                    swd.h("BillingClient", "Unable to buy item, Error response code: " + a2);
                    qj0 a3 = mzd.a(a2, f2);
                    try {
                        if (bundle2 != null) {
                            try {
                                obj = bundle2.get("LOG_REASON");
                            } catch (Throwable th) {
                                swd.h("BillingClient", "Failed to get log reason from bundle: ".concat(String.valueOf(th.getMessage())));
                            }
                            if (obj != null) {
                                if (obj instanceof Integer) {
                                    d = n4c.d(((Integer) obj).intValue());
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
                                            swd.h("BillingClient", "Failed to get additional log details from bundle: ".concat(String.valueOf(th2.getMessage())));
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
                                swd.h("BillingClient", "Unexpected type for bundle log reason: " + obj.getClass().getName());
                            }
                        }
                        C(i3, a3, str3, j4, z5);
                        D(a3);
                        return a3;
                    } catch (CancellationException e5) {
                        e = e5;
                        j3 = j4;
                        z4 = z5;
                        swd.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        qj0 qj0Var1022 = mzd.i;
                        C(4, qj0Var1022, uyd.a(e), j3, z4);
                        D(qj0Var1022);
                        return qj0Var1022;
                    } catch (TimeoutException e6) {
                        e = e6;
                        j3 = j4;
                        z4 = z5;
                        swd.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        qj0 qj0Var10222 = mzd.i;
                        C(4, qj0Var10222, uyd.a(e), j3, z4);
                        D(qj0Var10222);
                        return qj0Var10222;
                    } catch (Exception e7) {
                        e = e7;
                        j3 = j4;
                        z4 = z5;
                        swd.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                        qj0 qj0Var112 = mzd.h;
                        C(5, qj0Var112, uyd.a(e), j3, z4);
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
            swd.h("BillingClient", "Current client doesn't support extra params for buy intent.");
            qj0 qj0Var12 = mzd.e;
            B(18, qj0Var12, nextLong, z);
            D(qj0Var12);
            return qj0Var12;
        }
        if (arrayList.size() <= 1) {
        }
        if (avdVar.isEmpty()) {
        }
        if (((avd) pj0Var.e).isEmpty()) {
        }
        j = nextLong;
        z2 = z;
        qj0Var2 = a;
        str2 = str6;
        if (qj0Var2 == mzd.g) {
        }
    }

    public void c(c09 c09Var, mh0 mh0Var) {
        if (f(new lkd(this, mh0Var, c09Var, (byte) 2), 30000L, new p1e(this, mh0Var, (byte) 15), r(), e()) == null) {
            qj0 u = u();
            y(25, 7, u);
            oud oudVar = avd.b;
            ((lj0) mh0Var.b).b(u, ixd.e);
        }
    }

    public void d(mj0 mj0Var) {
        l(mj0Var, 0);
    }

    public final synchronized ExecutorService e() {
        ExecutorService executorService;
        executorService = this.z;
        if (executorService == null) {
            executorService = Executors.newFixedThreadPool(swd.a, new uy7(this));
            this.z = executorService;
        }
        return executorService;
    }

    public final void g(dw2 dw2Var, String str, qj0 qj0Var, int i, String str2, Exception exc) {
        swd.i("BillingClient", str2, exc);
        A(i, 4, qj0Var, uyd.a(exc));
        dw2Var.d(qj0Var);
    }

    public final void h(zwe zweVar) {
        try {
            ugc ugcVar = this.h;
            int i = this.l;
            ugcVar.getClass();
            try {
                u0f u0fVar = (u0f) ((f1f) ugcVar.b).g();
                u0fVar.b();
                f1f.p((f1f) u0fVar.b, i);
                ugcVar.b = (f1f) u0fVar.a();
                ugcVar.B(zweVar);
            } catch (Throwable th) {
                swd.i("BillingLogger", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            swd.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void i(zxe zxeVar) {
        try {
            ugc ugcVar = this.h;
            int i = this.l;
            ugcVar.getClass();
            try {
                u0f u0fVar = (u0f) ((f1f) ugcVar.b).g();
                u0fVar.b();
                f1f.p((f1f) u0fVar.b, i);
                f1f f1fVar = (f1f) u0fVar.a();
                ugcVar.b = f1fVar;
                try {
                    ugcVar.K(zxeVar, f1fVar);
                } catch (Throwable th) {
                    swd.i("BillingLogger", "Unable to log.", th);
                }
            } catch (Throwable th2) {
                swd.i("BillingLogger", "Unable to log.", th2);
            }
        } catch (Throwable th3) {
            swd.i("BillingClient", "Unable to log.", th3);
        }
    }

    public final void j(int i, int i2, qj0 qj0Var) {
        try {
            int i3 = uyd.a;
            nwe nweVar = (nwe) uyd.b(i, 6, qj0Var, null, xze.b).g();
            p6f r = x6f.r();
            r.c(i2 > 0);
            r.d(i2);
            nweVar.d(r);
            h((zwe) nweVar.a());
        } catch (Throwable th) {
            swd.i("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(int i) {
        synchronized (this.a) {
            if (this.b == 3) {
                return;
            }
            byte b = this.b;
            swd.g("BillingClient", "Setting clientState from " + (b != 0 ? b != 1 ? b != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED") + " to " + (i != 0 ? i != 1 ? i != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED"));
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
                    swd.h("BillingClient", "Client is already in the process of connecting to billing service.");
                    qj0Var2 = mzd.c;
                    j(37, i, qj0Var2);
                } else if (this.b == 3) {
                    swd.h("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                    qj0Var2 = mzd.h;
                    j(38, i, qj0Var2);
                } else {
                    k(1);
                    if (i == 0) {
                        i = 0;
                    }
                    m();
                    swd.g("BillingClient", "Starting in-app billing setup.");
                    this.j = new ssd(this, fj0Var, i);
                    etd etdVar = this.j.b;
                    etdVar.c = 0L;
                    etdVar.b = false;
                    etdVar.a();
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
                                swd.h("BillingClient", "The device doesn't have valid Play Store.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                intent2.putExtra("playBillingLibraryVersion", this.c);
                                synchronized (this.a) {
                                    if (this.b == 2) {
                                        qj0Var = t(i);
                                    } else if (this.b != 1) {
                                        swd.h("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                        qj0Var2 = mzd.h;
                                        j(uv7.p1, i, qj0Var2);
                                    } else {
                                        ssd ssdVar = this.j;
                                        if ((i <= 0 || Build.VERSION.SDK_INT < 29) ? this.g.bindService(intent2, ssdVar, 1) : this.g.bindService(intent2, 1, e(), ssdVar)) {
                                            swd.g("BillingClient", "Service was bonded successfully.");
                                            qj0Var = null;
                                        } else {
                                            swd.h("BillingClient", "Connection to Billing service is blocked.");
                                            i2 = 39;
                                        }
                                    }
                                }
                            }
                        } else {
                            swd.h("BillingClient", "The device doesn't have valid Play Store.");
                        }
                    }
                    k(0);
                    swd.g("BillingClient", "Billing service unavailable on device.");
                    qj0 qj0Var3 = mzd.a;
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
                        swd.i("BillingClient", "There was an exception while unbinding service!", th);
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
        kqd kqdVar = this.B;
        if (kqdVar == null) {
            bbd.f("ticker");
            return false;
        }
        long a = kqdVar.a();
        long j = 30000;
        int i = 1;
        long j2 = 30000;
        while (i <= 3) {
            try {
            } catch (Exception e) {
                if (e instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                swd.i("BillingClient", "Error during reconnection attempt: ", e);
            }
            if (Math.max(0L, j2) <= 0) {
                swd.h("BillingClient", "No time remaining for reconnection attempt.");
                return o();
            }
            j2e j2eVar = (j2e) v(i);
            timeUnit.getClass();
            int i2 = ((qj0) j2eVar.a).a;
            if (i2 == 0) {
                swd.g("BillingClient", "Reconnection succeeded with result: " + i2);
                return o();
            }
            swd.h("BillingClient", "Reconnection failed with result: " + i2);
            j2 = j - (((kqdVar.a() - a) + 0) / 1000000);
            long j3 = j;
            long pow = ((long) Math.pow(2.0d, i - 1)) * 1000;
            if (j2 < pow) {
                swd.h("BillingClient", "Reconnection failed due to timeout limit reached.");
                return o();
            }
            if (i < 3 && pow > 0) {
                try {
                    Thread.sleep(pow);
                    j2 = j3 - (((kqdVar.a() - a) + 0) / 1000000);
                } catch (InterruptedException e2) {
                    Thread.currentThread().interrupt();
                    swd.i("BillingClient", "Error sleeping during reconnection attempt: ", e2);
                }
            }
            i++;
            j = j3;
        }
        swd.h("BillingClient", "Max retries reached.");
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

    public final kq s(qj0 qj0Var, int i, String str, Exception exc) {
        swd.i("BillingClient", str, exc);
        A(i, 7, qj0Var, uyd.a(exc));
        return new kq(qj0Var.a, qj0Var.c, new ArrayList(), new ArrayList());
    }

    public final qj0 t(int i) {
        swd.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        hxe s = zxe.s();
        s.b();
        zxe.r((zxe) s.b, 6);
        p6f r = x6f.r();
        r.b();
        x6f.q((x6f) r.b);
        r.c(i > 0);
        r.d(i);
        s.b();
        zxe.q((zxe) s.b, (x6f) r.a());
        i((zxe) s.a());
        return mzd.g;
    }

    public final qj0 u() {
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i = 0; i < 2; i++) {
                if (this.b == iArr[i]) {
                    return mzd.h;
                }
            }
            return mzd.f;
        }
    }

    public final u2e v(int i) {
        swd.g("BillingClient", "Already connected or not opted into auto reconnection.");
        return new j2e(mzd.g);
    }

    public final ugc x(qj0 qj0Var, int i, String str, Exception exc) {
        A(i, 9, qj0Var, uyd.a(exc));
        swd.i("BillingClient", str, exc);
        return new ugc(qj0Var, null, (byte) 16);
    }

    public final void y(int i, int i2, qj0 qj0Var) {
        try {
            int i3 = uyd.a;
            h(uyd.b(i, i2, qj0Var, null, xze.b));
        } catch (Throwable th) {
            swd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void z(int i, qj0 qj0Var, long j) {
        try {
            int i2 = uyd.a;
            try {
                this.h.C(uyd.b(i, 2, qj0Var, null, xze.b), this.l, j);
            } catch (Throwable th) {
                swd.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            swd.i("BillingClient", "Unable to log.", th2);
        }
    }

    public ej0(yle yleVar, Context context, nk nkVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = yqd.a;
        this.c = "8.0.0";
        String w = w();
        this.d = w;
        this.g = context.getApplicationContext();
        u0f x = f1f.x();
        x.b();
        f1f.v((f1f) x.b);
        if (w != null) {
            x.b();
            f1f.w((f1f) x.b, w);
        }
        String packageName = this.g.getPackageName();
        x.b();
        f1f.t((f1f) x.b, packageName);
        x.b();
        f1f.q((f1f) x.b, nextLong);
        x.b();
        f1f.u((f1f) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        f1f.n((f1f) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            f1f.o((f1f) x.b, i2);
        } catch (Throwable th) {
            swd.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new ugc(this.g, (f1f) x.a());
        swd.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new pj0(this.g, null, this.h);
        this.x = yleVar;
        this.g.getPackageName();
    }
}
