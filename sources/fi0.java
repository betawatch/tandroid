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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class fi0 extends oyd {
    public final Long A;
    public final xkd B;
    public final String c;
    public final String d;
    public volatile qi0 f;
    public final Context g;
    public final pob h;
    public volatile pid i;
    public volatile gnd j;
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
    public final mge x;
    public final boolean y;
    public ExecutorService z;
    public final Object a = new Object();
    public volatile byte b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int l = 0;

    public fi0(mge mgeVar, Context context, ni0 ni0Var, sj sjVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = lld.a;
        this.c = "8.0.0";
        String w = w();
        this.d = w;
        this.g = context.getApplicationContext();
        jve x = uve.x();
        x.b();
        uve.v((uve) x.b);
        if (w != null) {
            x.b();
            uve.w((uve) x.b, w);
        }
        String packageName = this.g.getPackageName();
        x.b();
        uve.t((uve) x.b, packageName);
        x.b();
        uve.q((uve) x.b, nextLong);
        x.b();
        uve.u((uve) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        uve.n((uve) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            uve.o((uve) x.b, i2);
        } catch (Throwable th) {
            grd.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new pob(this.g, (uve) x.a());
        if (ni0Var == null) {
            grd.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new qi0(this.g, ni0Var, this.h);
        this.x = mgeVar;
        this.y = false;
        this.g.getPackageName();
    }

    public static Future f(Callable callable, long j, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future submit = executorService.submit(callable);
            handler.postDelayed(new dwd(submit, runnable, (byte) 14), (long) (j * 0.95d));
            return submit;
        } catch (Exception e) {
            grd.i("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    public static void p(fi0 fi0Var, int i) {
        if (i != 0) {
            fi0Var.k(0);
            return;
        }
        synchronized (fi0Var.a) {
            if (fi0Var.b == 3) {
                return;
            }
            fi0Var.k(2);
            qi0 qi0Var = fi0Var.f != null ? fi0Var.f : null;
            if (qi0Var != null) {
                boolean z = fi0Var.u;
                IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                qi0Var.b = z;
                olf olfVar = (olf) qi0Var.f;
                Context context = (Context) qi0Var.a;
                olfVar.a(context, intentFilter2);
                boolean z2 = qi0Var.b;
                olf olfVar2 = (olf) qi0Var.e;
                if (z2) {
                    olfVar2.b(context, intentFilter);
                } else {
                    olfVar2.a(context, intentFilter);
                }
            }
        }
    }

    public static /* bridge */ /* synthetic */ boolean q(fi0 fi0Var) {
        boolean z;
        synchronized (fi0Var.a) {
            z = fi0Var.b == 1;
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

    public final void A(int i, int i2, ri0 ri0Var, String str) {
        try {
            int i3 = itd.a;
            h(itd.b(i, i2, ri0Var, str, mue.b));
        } catch (Throwable th) {
            grd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void B(int i, ri0 ri0Var, long j, boolean z) {
        try {
            int i2 = itd.a;
            try {
                this.h.x(itd.b(i, 2, ri0Var, null, mue.b), this.l, j, z);
            } catch (Throwable th) {
                grd.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            grd.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void C(int i, ri0 ri0Var, String str, long j, boolean z) {
        try {
            int i2 = itd.a;
            try {
                this.h.x(itd.b(i, 2, ri0Var, str, mue.b), this.l, j, z);
            } catch (Throwable th) {
                grd.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            grd.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void D(ri0 ri0Var) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new wu4((Object) this, (Object) ri0Var, (byte) 16));
    }

    public void a(pu2 pu2Var, qu2 qu2Var) {
        if (f(new zed(this, qu2Var, pu2Var, (byte) 1), 30000L, new wu4(this, qu2Var, pu2Var), r(), e()) == null) {
            ri0 u = u();
            y(25, 4, u);
            qu2Var.d(u);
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
    /* JADX WARN: Type inference failed for: r16v2, types: [ri0] */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r4v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v55, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v26, types: [android.os.BaseBundle, android.os.Bundle] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ri0 b(Activity activity, final qi0 qi0Var) {
        boolean z;
        int i;
        ?? r16;
        String str;
        long j;
        boolean z2;
        String str2;
        ri0 ri0Var;
        lt8 lt8Var;
        ri0 ri0Var2;
        ri0 a;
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
        if (this.f == null || ((ni0) this.f.c) == null) {
            ri0 ri0Var3 = aud.o;
            z(12, ri0Var3, nextLong);
            return ri0Var3;
        }
        try {
            hxd v = v(1);
            TimeUnit.MILLISECONDS.getClass();
            int i4 = ((ri0) ((wwd) v).a).a;
            if (i4 == 0) {
                grd.g("BillingClient", "Reconnection succeeded with result: " + i4);
            } else {
                grd.h("BillingClient", "Reconnection failed with result: " + i4);
            }
        } catch (Exception e) {
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            grd.i("BillingClient", "Error during reconnection attempt: ", e);
        }
        if (!o()) {
            ri0 ri0Var4 = aud.h;
            z(2, ri0Var4, nextLong);
            D(ri0Var4);
            return ri0Var4;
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
        arrayList.addAll((ArrayList) qi0Var.f);
        opd opdVar = (opd) qi0Var.e;
        Iterator it = arrayList.iterator();
        if ((it.hasNext() ? it.next() : null) != null) {
            kic.d();
            return null;
        }
        cpd cpdVar = (cpd) opdVar.iterator();
        oi0 oi0Var = (oi0) (cpdVar.hasNext() ? cpdVar.next() : null);
        ot8 ot8Var = oi0Var.a;
        String str5 = ot8Var.c;
        String str6 = ot8Var.d;
        if (str6.equals("subs") && !this.k) {
            grd.h("BillingClient", "Current client doesn't support subscriptions.");
            ri0 ri0Var5 = aud.j;
            B(9, ri0Var5, nextLong, z);
            D(ri0Var5);
            return ri0Var5;
        }
        if (((String) qi0Var.a) == null && ((String) qi0Var.c) == null) {
            pi0 pi0Var = (pi0) qi0Var.d;
            pi0Var.getClass();
            if (pi0Var.a == 0 && !qi0Var.b) {
                opd opdVar2 = (opd) qi0Var.e;
                if (opdVar2 != null) {
                    int size = opdVar2.size();
                    r16 = 0;
                    for (int i5 = i; i5 < size; i5++) {
                    }
                } else {
                    r16 = 0;
                }
                if (arrayList.size() <= 1 && !this.q) {
                    grd.h("BillingClient", "Current client doesn't support multi-item purchases.");
                    ri0 ri0Var6 = aud.k;
                    B(19, ri0Var6, nextLong, z);
                    D(ri0Var6);
                    return ri0Var6;
                }
                if (opdVar.isEmpty() && !this.r) {
                    grd.h("BillingClient", "Current client doesn't support purchases with ProductDetails.");
                    ri0 ri0Var7 = aud.m;
                    B(20, ri0Var7, nextLong, z);
                    D(ri0Var7);
                    return ri0Var7;
                }
                if (((opd) qi0Var.e).isEmpty()) {
                    oi0 oi0Var2 = (oi0) ((opd) qi0Var.e).get(i);
                    int i6 = 1;
                    while (true) {
                        str = str5;
                        if (i6 < ((opd) qi0Var.e).size()) {
                            oi0 oi0Var3 = (oi0) ((opd) qi0Var.e).get(i6);
                            int i7 = i6;
                            if (!oi0Var3.a.d.equals(oi0Var2.a.d) && !oi0Var3.a.d.equals("play_pass_subs")) {
                                a = aud.a(5, "All products should have same ProductType.");
                                break;
                            }
                            i6 = i7 + 1;
                            str5 = str;
                        } else {
                            ot8 ot8Var2 = oi0Var2.a;
                            String optString = ot8Var2.b.optString("packageName");
                            HashMap hashMap = new HashMap();
                            HashSet hashSet = new HashSet();
                            j = nextLong;
                            opd opdVar3 = (opd) qi0Var.e;
                            int size2 = opdVar3.size();
                            z2 = z;
                            int i8 = 0;
                            while (true) {
                                if (i8 < size2) {
                                    opd opdVar4 = opdVar3;
                                    oi0 oi0Var4 = (oi0) opdVar3.get(i8);
                                    int i9 = size2;
                                    ot8 ot8Var3 = oi0Var4.a;
                                    int i10 = i8;
                                    ArrayList arrayList2 = ot8Var3.h;
                                    String str7 = ot8Var3.c;
                                    if (arrayList2 != null) {
                                        str2 = str6;
                                        if (oi0Var4.b == null) {
                                            ri0Var = aud.a(5, "offerToken is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: " + str7);
                                            break;
                                        }
                                    } else {
                                        str2 = str6;
                                    }
                                    if (hashMap.containsKey(str7)) {
                                        ri0Var = aud.a(5, "ProductId can not be duplicated. Invalid product id: " + ot8Var3.c + ".");
                                        break;
                                    }
                                    hashMap.put(ot8Var3.c, oi0Var4);
                                    if (!ot8Var2.d.equals("play_pass_subs") && !ot8Var3.d.equals("play_pass_subs") && !optString.equals(ot8Var3.b.optString("packageName"))) {
                                        ri0Var = aud.a(5, "All products must have the same package name.");
                                        break;
                                    }
                                    i8 = i10 + 1;
                                    size2 = i9;
                                    opdVar3 = opdVar4;
                                    str6 = str2;
                                } else {
                                    str2 = str6;
                                    Iterator it2 = hashSet.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            String str8 = (String) it2.next();
                                            if (hashMap.containsKey(str8)) {
                                                ri0Var = aud.a(5, "OldProductId must not be one of the products to be purchased. Invalid old product id: " + str8 + ".");
                                                break;
                                            }
                                        } else {
                                            ArrayList arrayList3 = ot8Var2.i;
                                            String str9 = oi0Var2.b;
                                            if (str9 != null && arrayList3 != null) {
                                                int size3 = arrayList3.size();
                                                int i11 = 0;
                                                while (true) {
                                                    if (i11 >= size3) {
                                                        lt8Var = r16;
                                                        break;
                                                    }
                                                    Object obj2 = arrayList3.get(i11);
                                                    i11++;
                                                    lt8Var = (lt8) obj2;
                                                    if (str9.equals(lt8Var.d)) {
                                                        break;
                                                    }
                                                }
                                                if (lt8Var != null && lt8Var.g != null) {
                                                    ri0Var = aud.a(5, "Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay.");
                                                }
                                            }
                                            ri0Var = aud.g;
                                        }
                                    }
                                }
                            }
                            ri0Var2 = ri0Var;
                        }
                    }
                } else {
                    a = aud.g;
                    str = str5;
                }
                j = nextLong;
                z2 = z;
                ri0Var2 = a;
                str2 = str6;
                if (ri0Var2 == aud.g) {
                    B(nr7.s1, ri0Var2, j, z2);
                    D(ri0Var2);
                    return ri0Var2;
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
                    int i12 = grd.a;
                    z3 = z8;
                    final ?? bundle = new Bundle();
                    grd.b(bundle, str10, str11, longValue);
                    bundle.putLong("billingClientTransactionId", j5);
                    byte b = ((pi0) qi0Var.d).a;
                    if (b != 0) {
                        bundle.putInt("prorationMode", b);
                    }
                    if (!TextUtils.isEmpty((String) qi0Var.a)) {
                        bundle.putString("accountId", (String) qi0Var.a);
                    }
                    if (!TextUtils.isEmpty((String) qi0Var.c)) {
                        bundle.putString("obfuscatedProfileId", (String) qi0Var.c);
                    }
                    if (!TextUtils.isEmpty((String) ((pi0) qi0Var.d).b)) {
                        bundle.putString("oldSkuPurchaseToken", (String) ((pi0) qi0Var.d).b);
                    }
                    ((pi0) qi0Var.d).getClass();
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
                    cpd listIterator = ((opd) qi0Var.e).listIterator(0);
                    while (listIterator.hasNext()) {
                    }
                    if (!arrayList4.isEmpty()) {
                        yzd n = f0e.n();
                        n.b();
                        f0e.o((f0e) n.b, arrayList4);
                        bundle.putByteArray("subscriptionProductReplacementParamsList", ((f0e) n.a()).a());
                    }
                    if (arrayList.isEmpty()) {
                        ArrayList arrayList5 = new ArrayList(opdVar.size() - 1);
                        ArrayList arrayList6 = new ArrayList(opdVar.size() - 1);
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        int i13 = 0;
                        while (i13 < opdVar.size()) {
                            oi0 oi0Var5 = (oi0) opdVar.get(i13);
                            ot8 ot8Var4 = oi0Var5.a;
                            long j6 = j5;
                            if (!ot8Var4.f.isEmpty()) {
                                arrayList7.add(ot8Var4.f);
                            }
                            arrayList8.add(oi0Var5.b);
                            String str12 = ot8Var4.g;
                            ArrayList arrayList11 = ot8Var4.i;
                            if (arrayList11 != null && !arrayList11.isEmpty()) {
                                ArrayList arrayList12 = ot8Var4.i;
                                int size4 = arrayList12.size();
                                int i14 = 0;
                                while (i14 < size4) {
                                    Object obj3 = arrayList12.get(i14);
                                    i14++;
                                    ArrayList arrayList13 = arrayList12;
                                    lt8 lt8Var2 = (lt8) obj3;
                                    String str13 = str12;
                                    if (!TextUtils.isEmpty(lt8Var2.f)) {
                                        str4 = lt8Var2.f;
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
                                arrayList5.add(((oi0) opdVar.get(i13)).a.c);
                                arrayList6.add(((oi0) opdVar.get(i13)).a.d);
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
                            throw sw6.l(it3);
                        }
                        if (!arrayList14.isEmpty()) {
                            bundle.putStringArrayList("skuDetailsTokens", arrayList14);
                        }
                        if (arrayList.size() > 1) {
                            ArrayList arrayList15 = new ArrayList(arrayList.size() - 1);
                            ArrayList arrayList16 = new ArrayList(arrayList.size() - 1);
                            if (1 < arrayList.size()) {
                                arrayList.get(1).getClass();
                                kic.d();
                                return r16;
                            }
                            bundle.putStringArrayList("additionalSkus", arrayList15);
                            bundle.putStringArrayList("additionalSkuTypes", arrayList16);
                        }
                        j2 = j5;
                    }
                    if (bundle.containsKey("SKU_OFFER_ID_TOKEN_LIST") && !this.o) {
                        ri0 ri0Var8 = aud.l;
                        B(21, ri0Var8, j2, z3);
                        D(ri0Var8);
                        return ri0Var8;
                    }
                    if (TextUtils.isEmpty(oi0Var.a.b.optString("packageName"))) {
                        z7 = false;
                    } else {
                        bundle.putString("skuPackageName", oi0Var.a.b.optString("packageName"));
                        z7 = true;
                    }
                    Intent intent = activity.getIntent();
                    if (intent == null) {
                        grd.h("BillingClient", "Activity's intent is null.");
                    } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                        String stringExtra = intent.getStringExtra("PROXY_PACKAGE");
                        bundle.putString("proxyPackage", stringExtra);
                        try {
                            bundle.putString("proxyPackageVersion", this.g.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                        } catch (PackageManager.NameNotFoundException unused) {
                            bundle.putString("proxyPackageVersion", "package not found");
                        }
                    }
                    final int i15 = (!this.r || opdVar.isEmpty()) ? (this.p && z7) ? 15 : this.n ? 9 : 6 : 17;
                    final String str14 = str;
                    final ?? r4 = str2;
                    f = f(new Callable(i15, str14, r4, qi0Var, bundle) { // from class: irf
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
                            pid pidVar;
                            fi0 fi0Var = fi0.this;
                            byte b2 = this.b;
                            String str15 = this.c;
                            String str16 = this.d;
                            Bundle bundle2 = this.e;
                            try {
                                synchronized (fi0Var.a) {
                                    pidVar = fi0Var.i;
                                }
                                if (pidVar == null) {
                                    return grd.c(aud.h, nr7.r1);
                                }
                                return ((eid) pidVar).b0(b2, fi0Var.g.getPackageName(), str15, str16, bundle2);
                            } catch (DeadObjectException e2) {
                                ri0 ri0Var9 = aud.h;
                                String a2 = itd.a(e2);
                                c = grd.c(ri0Var9, 5);
                                if (a2 != null) {
                                    c.putString("ADDITIONAL_LOG_DETAILS", a2);
                                }
                                return c;
                            } catch (Exception e3) {
                                ri0 ri0Var10 = aud.f;
                                String a3 = itd.a(e3);
                                c = grd.c(ri0Var10, 5);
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
                    f = f(new zed(this, str, r42, (byte) 7), 5000L, null, this.e, e());
                    j3 = r42;
                    z4 = z8;
                }
                try {
                    if (f == null) {
                        try {
                            ri0 ri0Var9 = aud.b;
                            B(25, ri0Var9, j2, z3);
                            D(ri0Var9);
                            return ri0Var9;
                        } catch (CancellationException e2) {
                            e = e2;
                            j3 = j2;
                            z4 = z3;
                            grd.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                            ri0 ri0Var10 = aud.i;
                            C(4, ri0Var10, itd.a(e), j3, z4);
                            D(ri0Var10);
                            return ri0Var10;
                        } catch (TimeoutException e3) {
                            e = e3;
                            j3 = j2;
                            z4 = z3;
                            grd.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                            ri0 ri0Var102 = aud.i;
                            C(4, ri0Var102, itd.a(e), j3, z4);
                            D(ri0Var102);
                            return ri0Var102;
                        } catch (Exception e4) {
                            e = e4;
                            j3 = j2;
                            z4 = z3;
                            grd.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                            ri0 ri0Var11 = aud.h;
                            C(5, ri0Var11, itd.a(e), j3, z4);
                            D(ri0Var11);
                            return ri0Var11;
                        }
                    }
                    long j7 = j2;
                    boolean z11 = z3;
                    Bundle bundle2 = (Bundle) f.get(5000L, TimeUnit.MILLISECONDS);
                    int a2 = grd.a("BillingClient", bundle2);
                    String f2 = grd.f("BillingClient", bundle2);
                    if (a2 == 0) {
                        Intent intent2 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
                        intent2.putExtra("BUY_INTENT", (PendingIntent) bundle2.getParcelable("BUY_INTENT"));
                        intent2.putExtra("billingClientTransactionId", j7);
                        intent2.putExtra("wasServiceAutoReconnected", z11);
                        activity.startActivity(intent2);
                        return aud.g;
                    }
                    grd.h("BillingClient", "Unable to buy item, Error response code: " + a2);
                    ri0 a3 = aud.a(a2, f2);
                    try {
                        if (bundle2 != null) {
                            try {
                                obj = bundle2.get("LOG_REASON");
                            } catch (Throwable th) {
                                grd.h("BillingClient", "Failed to get log reason from bundle: ".concat(String.valueOf(th.getMessage())));
                            }
                            if (obj != null) {
                                if (obj instanceof Integer) {
                                    d = nsb.d(((Integer) obj).intValue());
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
                                            grd.h("BillingClient", "Failed to get additional log details from bundle: ".concat(String.valueOf(th2.getMessage())));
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
                                grd.h("BillingClient", "Unexpected type for bundle log reason: " + obj.getClass().getName());
                            }
                        }
                        C(i3, a3, str3, j4, z5);
                        D(a3);
                        return a3;
                    } catch (CancellationException e5) {
                        e = e5;
                        j3 = j4;
                        z4 = z5;
                        grd.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        ri0 ri0Var1022 = aud.i;
                        C(4, ri0Var1022, itd.a(e), j3, z4);
                        D(ri0Var1022);
                        return ri0Var1022;
                    } catch (TimeoutException e6) {
                        e = e6;
                        j3 = j4;
                        z4 = z5;
                        grd.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        ri0 ri0Var10222 = aud.i;
                        C(4, ri0Var10222, itd.a(e), j3, z4);
                        D(ri0Var10222);
                        return ri0Var10222;
                    } catch (Exception e7) {
                        e = e7;
                        j3 = j4;
                        z4 = z5;
                        grd.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                        ri0 ri0Var112 = aud.h;
                        C(5, ri0Var112, itd.a(e), j3, z4);
                        D(ri0Var112);
                        return ri0Var112;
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
            grd.h("BillingClient", "Current client doesn't support extra params for buy intent.");
            ri0 ri0Var12 = aud.e;
            B(18, ri0Var12, nextLong, z);
            D(ri0Var12);
            return ri0Var12;
        }
        if (arrayList.size() <= 1) {
        }
        if (opdVar.isEmpty()) {
        }
        if (((opd) qi0Var.e).isEmpty()) {
        }
        j = nextLong;
        z2 = z;
        ri0Var2 = a;
        str2 = str6;
        if (ri0Var2 == aud.g) {
        }
    }

    public void c(qu8 qu8Var, ng0 ng0Var) {
        if (f(new zed(this, ng0Var, qu8Var, (byte) 2), 30000L, new dwd(this, ng0Var, (byte) 15), r(), e()) == null) {
            ri0 u = u();
            y(25, 7, u);
            cpd cpdVar = opd.b;
            ((mi0) ng0Var.b).b(u, wrd.e);
        }
    }

    public void d(ni0 ni0Var) {
        l(ni0Var, 0);
    }

    public final synchronized ExecutorService e() {
        ExecutorService executorService;
        executorService = this.z;
        if (executorService == null) {
            executorService = Executors.newFixedThreadPool(grd.a, new ru7(this));
            this.z = executorService;
        }
        return executorService;
    }

    public final void g(qu2 qu2Var, String str, ri0 ri0Var, int i, String str2, Exception exc) {
        grd.i("BillingClient", str2, exc);
        A(i, 4, ri0Var, itd.a(exc));
        qu2Var.d(ri0Var);
    }

    public final void h(nre nreVar) {
        try {
            pob pobVar = this.h;
            int i = this.l;
            pobVar.getClass();
            try {
                jve jveVar = (jve) ((uve) pobVar.b).g();
                jveVar.b();
                uve.p((uve) jveVar.b, i);
                pobVar.b = (uve) jveVar.a();
                pobVar.p(nreVar);
            } catch (Throwable th) {
                grd.i("BillingLogger", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            grd.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void i(nse nseVar) {
        try {
            pob pobVar = this.h;
            int i = this.l;
            pobVar.getClass();
            try {
                jve jveVar = (jve) ((uve) pobVar.b).g();
                jveVar.b();
                uve.p((uve) jveVar.b, i);
                uve uveVar = (uve) jveVar.a();
                pobVar.b = uveVar;
                try {
                    pobVar.V(nseVar, uveVar);
                } catch (Throwable th) {
                    grd.i("BillingLogger", "Unable to log.", th);
                }
            } catch (Throwable th2) {
                grd.i("BillingLogger", "Unable to log.", th2);
            }
        } catch (Throwable th3) {
            grd.i("BillingClient", "Unable to log.", th3);
        }
    }

    public final void j(int i, int i2, ri0 ri0Var) {
        try {
            int i3 = itd.a;
            bre breVar = (bre) itd.b(i, 6, ri0Var, null, mue.b).g();
            e1f r = m1f.r();
            r.c(i2 > 0);
            r.d(i2);
            breVar.d(r);
            h((nre) breVar.a());
        } catch (Throwable th) {
            grd.i("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(int i) {
        synchronized (this.a) {
            if (this.b == 3) {
                return;
            }
            byte b = this.b;
            grd.g("BillingClient", "Setting clientState from " + (b != 0 ? b != 1 ? b != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED") + " to " + (i != 0 ? i != 1 ? i != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED"));
            this.b = i;
        }
    }

    public final void l(gi0 gi0Var, int i) {
        int i2;
        ri0 ri0Var;
        ri0 ri0Var2;
        synchronized (this.a) {
            if (o()) {
                ri0Var = t(i);
            } else {
                if (this.b == 1) {
                    grd.h("BillingClient", "Client is already in the process of connecting to billing service.");
                    ri0Var2 = aud.c;
                    j(37, i, ri0Var2);
                } else if (this.b == 3) {
                    grd.h("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                    ri0Var2 = aud.h;
                    j(38, i, ri0Var2);
                } else {
                    k(1);
                    if (i == 0) {
                        i = 0;
                    }
                    m();
                    grd.g("BillingClient", "Starting in-app billing setup.");
                    this.j = new gnd(this, gi0Var, i);
                    snd sndVar = this.j.b;
                    sndVar.c = 0L;
                    sndVar.b = false;
                    sndVar.a();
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
                                grd.h("BillingClient", "The device doesn't have valid Play Store.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                intent2.putExtra("playBillingLibraryVersion", this.c);
                                synchronized (this.a) {
                                    if (this.b == 2) {
                                        ri0Var = t(i);
                                    } else if (this.b != 1) {
                                        grd.h("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                        ri0Var2 = aud.h;
                                        j(nr7.p1, i, ri0Var2);
                                    } else {
                                        gnd gndVar = this.j;
                                        if ((i <= 0 || Build.VERSION.SDK_INT < 29) ? this.g.bindService(intent2, gndVar, 1) : this.g.bindService(intent2, 1, e(), gndVar)) {
                                            grd.g("BillingClient", "Service was bonded successfully.");
                                            ri0Var = null;
                                        } else {
                                            grd.h("BillingClient", "Connection to Billing service is blocked.");
                                            i2 = 39;
                                        }
                                    }
                                }
                            }
                        } else {
                            grd.h("BillingClient", "The device doesn't have valid Play Store.");
                        }
                    }
                    k(0);
                    grd.g("BillingClient", "Billing service unavailable on device.");
                    ri0 ri0Var3 = aud.a;
                    j(i2, i, ri0Var3);
                    ri0Var = ri0Var3;
                }
                ri0Var = ri0Var2;
            }
        }
        if (ri0Var != null) {
            gi0Var.a(ri0Var);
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
                        grd.i("BillingClient", "There was an exception while unbinding service!", th);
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
        xkd xkdVar = this.B;
        if (xkdVar == null) {
            s5d.j("ticker");
            return false;
        }
        long a = xkdVar.a();
        long j = 30000;
        int i = 1;
        long j2 = 30000;
        while (i <= 3) {
            try {
            } catch (Exception e) {
                if (e instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                grd.i("BillingClient", "Error during reconnection attempt: ", e);
            }
            if (Math.max(0L, j2) <= 0) {
                grd.h("BillingClient", "No time remaining for reconnection attempt.");
                return o();
            }
            wwd wwdVar = (wwd) v(i);
            timeUnit.getClass();
            int i2 = ((ri0) wwdVar.a).a;
            if (i2 == 0) {
                grd.g("BillingClient", "Reconnection succeeded with result: " + i2);
                return o();
            }
            grd.h("BillingClient", "Reconnection failed with result: " + i2);
            j2 = j - (((xkdVar.a() - a) + 0) / 1000000);
            long j3 = j;
            long pow = ((long) Math.pow(2.0d, i - 1)) * 1000;
            if (j2 < pow) {
                grd.h("BillingClient", "Reconnection failed due to timeout limit reached.");
                return o();
            }
            if (i < 3 && pow > 0) {
                try {
                    Thread.sleep(pow);
                    j2 = j3 - (((xkdVar.a() - a) + 0) / 1000000);
                } catch (InterruptedException e2) {
                    Thread.currentThread().interrupt();
                    grd.i("BillingClient", "Error sleeping during reconnection attempt: ", e2);
                }
            }
            i++;
            j = j3;
        }
        grd.h("BillingClient", "Max retries reached.");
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

    public final jp s(ri0 ri0Var, int i, String str, Exception exc) {
        grd.i("BillingClient", str, exc);
        A(i, 7, ri0Var, itd.a(exc));
        return new jp(ri0Var.a, ri0Var.c, new ArrayList(), new ArrayList());
    }

    public final ri0 t(int i) {
        grd.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        vre s = nse.s();
        s.b();
        nse.r((nse) s.b, 6);
        e1f r = m1f.r();
        r.b();
        m1f.q((m1f) r.b);
        r.c(i > 0);
        r.d(i);
        s.b();
        nse.q((nse) s.b, (m1f) r.a());
        i((nse) s.a());
        return aud.g;
    }

    public final ri0 u() {
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i = 0; i < 2; i++) {
                if (this.b == iArr[i]) {
                    return aud.h;
                }
            }
            return aud.f;
        }
    }

    public final hxd v(int i) {
        grd.g("BillingClient", "Already connected or not opted into auto reconnection.");
        return new wwd(aud.g);
    }

    public final pob x(ri0 ri0Var, int i, String str, Exception exc) {
        A(i, 9, ri0Var, itd.a(exc));
        grd.i("BillingClient", str, exc);
        return new pob(ri0Var, null, (byte) 16);
    }

    public final void y(int i, int i2, ri0 ri0Var) {
        try {
            int i3 = itd.a;
            h(itd.b(i, i2, ri0Var, null, mue.b));
        } catch (Throwable th) {
            grd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void z(int i, ri0 ri0Var, long j) {
        try {
            int i2 = itd.a;
            try {
                this.h.r(itd.b(i, 2, ri0Var, null, mue.b), this.l, j);
            } catch (Throwable th) {
                grd.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            grd.i("BillingClient", "Unable to log.", th2);
        }
    }

    public fi0(mge mgeVar, Context context, sj sjVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = lld.a;
        this.c = "8.0.0";
        String w = w();
        this.d = w;
        this.g = context.getApplicationContext();
        jve x = uve.x();
        x.b();
        uve.v((uve) x.b);
        if (w != null) {
            x.b();
            uve.w((uve) x.b, w);
        }
        String packageName = this.g.getPackageName();
        x.b();
        uve.t((uve) x.b, packageName);
        x.b();
        uve.q((uve) x.b, nextLong);
        x.b();
        uve.u((uve) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        uve.n((uve) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            uve.o((uve) x.b, i2);
        } catch (Throwable th) {
            grd.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new pob(this.g, (uve) x.a());
        grd.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new qi0(this.g, null, this.h);
        this.x = mgeVar;
        this.g.getPackageName();
    }
}
