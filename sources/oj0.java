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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class oj0 {
    public final Long A;
    public final eog B;
    public final String c;
    public final String d;
    public volatile yj0 f;
    public final Context g;
    public final rpg h;
    public volatile wlg i;
    public volatile kqg j;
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
    public final wii x;
    public final boolean y;
    public ExecutorService z;
    public final Object a = new Object();
    public volatile byte b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int l = 0;

    public oj0(wii wiiVar, Context context, wj0 wj0Var, bl blVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = sog.a;
        this.c = "8.0.0";
        String v = v();
        this.d = v;
        this.g = context.getApplicationContext();
        jyh x = uyh.x();
        x.b();
        uyh.v((uyh) x.b);
        if (v != null) {
            x.b();
            uyh.w((uyh) x.b, v);
        }
        String packageName = this.g.getPackageName();
        x.b();
        uyh.t((uyh) x.b, packageName);
        x.b();
        uyh.q((uyh) x.b, nextLong);
        x.b();
        uyh.u((uyh) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        uyh.n((uyh) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            uyh.o((uyh) x.b, i2);
        } catch (Throwable th) {
            mug.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new rpg(this.g, (uyh) x.a());
        if (wj0Var == null) {
            mug.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new yj0(this.g, wj0Var, this.h);
        this.x = wiiVar;
        this.y = false;
        this.g.getPackageName();
    }

    public static Future f(Callable callable, long j, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future submit = executorService.submit(callable);
            handler.postDelayed(new kv4((Object) submit, (Object) runnable, (byte) 17), (long) (j * 0.95d));
            return submit;
        } catch (Exception e) {
            mug.i("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    public static void p(oj0 oj0Var, int i) {
        if (i != 0) {
            oj0Var.k(0);
            return;
        }
        synchronized (oj0Var.a) {
            if (oj0Var.b == 3) {
                return;
            }
            oj0Var.k(2);
            yj0 yj0Var = oj0Var.f != null ? oj0Var.f : null;
            if (yj0Var != null) {
                boolean z = oj0Var.u;
                IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                yj0Var.b = z;
                moi moiVar = (moi) yj0Var.f;
                Context context = (Context) yj0Var.a;
                moiVar.a(context, intentFilter2);
                boolean z2 = yj0Var.b;
                moi moiVar2 = (moi) yj0Var.e;
                if (z2) {
                    moiVar2.b(context, intentFilter);
                } else {
                    moiVar2.a(context, intentFilter);
                }
            }
        }
    }

    public static /* bridge */ /* synthetic */ boolean q(oj0 oj0Var) {
        boolean z;
        synchronized (oj0Var.a) {
            z = oj0Var.b == 1;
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

    public final void A(int i, zj0 zj0Var, long j, boolean z) {
        try {
            int i2 = nwg.a;
            try {
                this.h.e(nwg.b(i, 2, zj0Var, null, mxh.b), this.l, j, z);
            } catch (Throwable th) {
                mug.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            mug.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void B(int i, zj0 zj0Var, String str, long j, boolean z) {
        try {
            int i2 = nwg.a;
            try {
                this.h.e(nwg.b(i, 2, zj0Var, str, mxh.b), this.l, j, z);
            } catch (Throwable th) {
                mug.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            mug.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void C(zj0 zj0Var) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new hzg((Object) this, (Object) zj0Var, (byte) 14));
    }

    public void a(xt2 xt2Var, yt2 yt2Var) {
        if (f(new lig(this, yt2Var, xt2Var, (byte) 1), 30000L, new hzg(this, yt2Var, xt2Var), r(), e()) == null) {
            zj0 u = u();
            x(25, 4, u);
            yt2Var.b(u);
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
    public zj0 b(Activity activity, final yj0 yj0Var) {
        String str;
        long j;
        String str2;
        zj0 zj0Var;
        wt8 wt8Var;
        zj0 zj0Var2;
        HashSet hashSet;
        zj0 a;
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
        if (this.f == null || ((wj0) this.f.c) == null) {
            zj0 zj0Var3 = exg.o;
            y(12, zj0Var3, nextLong);
            return zj0Var3;
        }
        try {
            mug.g("BillingClient", "Already connected or not opted into auto reconnection.");
            zj0 zj0Var4 = exg.g;
            TimeUnit.MILLISECONDS.getClass();
            int i3 = zj0Var4.a;
            if (i3 == 0) {
                mug.g("BillingClient", "Reconnection succeeded with result: " + i3);
            } else {
                mug.h("BillingClient", "Reconnection failed with result: " + i3);
            }
        } catch (Exception e) {
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            mug.i("BillingClient", "Error during reconnection attempt: ", e);
        }
        if (!o()) {
            zj0 zj0Var5 = exg.h;
            y(2, zj0Var5, nextLong);
            C(zj0Var5);
            return zj0Var5;
        }
        synchronized (this.a) {
            if (this.j != null) {
                this.j.getClass();
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll((ArrayList) yj0Var.f);
        tsg tsgVar = (tsg) yj0Var.e;
        Iterator it = arrayList.iterator();
        if ((it.hasNext() ? it.next() : null) != null) {
            v8f.e();
            return null;
        }
        hsg hsgVar = (hsg) tsgVar.iterator();
        xj0 xj0Var = (xj0) (hsgVar.hasNext() ? hsgVar.next() : null);
        zt8 zt8Var = xj0Var.a;
        String str5 = zt8Var.c;
        String str6 = zt8Var.d;
        if (str6.equals("subs") && !this.k) {
            mug.h("BillingClient", "Current client doesn't support subscriptions.");
            zj0 zj0Var6 = exg.j;
            A(9, zj0Var6, nextLong, false);
            C(zj0Var6);
            return zj0Var6;
        }
        if (((String) yj0Var.a) == null && ((String) yj0Var.c) == null) {
            ctg ctgVar = (ctg) yj0Var.d;
            ctgVar.getClass();
            if (ctgVar.a == 0 && !yj0Var.b) {
                tsg tsgVar2 = (tsg) yj0Var.e;
                if (tsgVar2 != null) {
                    int size = tsgVar2.size();
                    for (int i4 = 0; i4 < size; i4++) {
                    }
                }
                if (arrayList.size() <= 1 && !this.q) {
                    mug.h("BillingClient", "Current client doesn't support multi-item purchases.");
                    zj0 zj0Var7 = exg.k;
                    A(19, zj0Var7, nextLong, false);
                    C(zj0Var7);
                    return zj0Var7;
                }
                if (tsgVar.isEmpty() && !this.r) {
                    mug.h("BillingClient", "Current client doesn't support purchases with ProductDetails.");
                    zj0 zj0Var8 = exg.m;
                    A(20, zj0Var8, nextLong, false);
                    C(zj0Var8);
                    return zj0Var8;
                }
                if (((tsg) yj0Var.e).isEmpty()) {
                    xj0 xj0Var2 = (xj0) ((tsg) yj0Var.e).get(0);
                    int i5 = 1;
                    while (i5 < ((tsg) yj0Var.e).size()) {
                        xj0 xj0Var3 = (xj0) ((tsg) yj0Var.e).get(i5);
                        str = str5;
                        if (xj0Var3.a.d.equals(xj0Var2.a.d) || xj0Var3.a.d.equals("play_pass_subs")) {
                            i5++;
                            str5 = str;
                        } else {
                            a = exg.a(5, "All products should have same ProductType.");
                        }
                    }
                    str = str5;
                    zt8 zt8Var2 = xj0Var2.a;
                    String optString = zt8Var2.b.optString("packageName");
                    HashMap hashMap = new HashMap();
                    HashSet hashSet2 = new HashSet();
                    j = nextLong;
                    tsg tsgVar3 = (tsg) yj0Var.e;
                    int size2 = tsgVar3.size();
                    str2 = str6;
                    int i6 = 0;
                    while (true) {
                        if (i6 < size2) {
                            tsg tsgVar4 = tsgVar3;
                            xj0 xj0Var4 = (xj0) tsgVar3.get(i6);
                            int i7 = size2;
                            zt8 zt8Var3 = xj0Var4.a;
                            int i8 = i6;
                            ArrayList arrayList2 = zt8Var3.h;
                            String str7 = zt8Var3.c;
                            if (arrayList2 != null) {
                                hashSet = hashSet2;
                                if (xj0Var4.b == null) {
                                    zj0Var = exg.a(5, "offerToken is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: " + str7);
                                    break;
                                }
                            } else {
                                hashSet = hashSet2;
                            }
                            if (hashMap.containsKey(str7)) {
                                zj0Var = exg.a(5, "ProductId can not be duplicated. Invalid product id: " + zt8Var3.c + ".");
                                break;
                            }
                            hashMap.put(zt8Var3.c, xj0Var4);
                            if (!zt8Var2.d.equals("play_pass_subs") && !zt8Var3.d.equals("play_pass_subs") && !optString.equals(zt8Var3.b.optString("packageName"))) {
                                zj0Var = exg.a(5, "All products must have the same package name.");
                                break;
                            }
                            i6 = i8 + 1;
                            size2 = i7;
                            tsgVar3 = tsgVar4;
                            hashSet2 = hashSet;
                        } else {
                            Iterator it2 = hashSet2.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    String str8 = (String) it2.next();
                                    if (hashMap.containsKey(str8)) {
                                        zj0Var = exg.a(5, "OldProductId must not be one of the products to be purchased. Invalid old product id: " + str8 + ".");
                                        break;
                                    }
                                } else {
                                    ArrayList arrayList3 = zt8Var2.i;
                                    String str9 = xj0Var2.b;
                                    if (str9 != null && arrayList3 != null) {
                                        int size3 = arrayList3.size();
                                        int i9 = 0;
                                        while (true) {
                                            if (i9 >= size3) {
                                                wt8Var = null;
                                                break;
                                            }
                                            Object obj2 = arrayList3.get(i9);
                                            i9++;
                                            wt8Var = (wt8) obj2;
                                            if (str9.equals(wt8Var.d)) {
                                                break;
                                            }
                                        }
                                        if (wt8Var != null && wt8Var.g != null) {
                                            zj0Var = exg.a(5, "Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay.");
                                        }
                                    }
                                    zj0Var = exg.g;
                                }
                            }
                        }
                    }
                    zj0Var2 = zj0Var;
                    if (zj0Var2 != exg.g) {
                        A(ws7.s1, zj0Var2, j, false);
                        C(zj0Var2);
                        return zj0Var2;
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
                        int i10 = mug.a;
                        z = false;
                        final ?? bundle = new Bundle();
                        mug.b(bundle, str10, str11, longValue);
                        bundle.putLong("billingClientTransactionId", j5);
                        byte b2 = ((ctg) yj0Var.d).a;
                        if (b2 != 0) {
                            bundle.putInt("prorationMode", b2);
                        }
                        if (!TextUtils.isEmpty((String) yj0Var.a)) {
                            bundle.putString("accountId", (String) yj0Var.a);
                        }
                        if (!TextUtils.isEmpty((String) yj0Var.c)) {
                            bundle.putString("obfuscatedProfileId", (String) yj0Var.c);
                        }
                        if (!TextUtils.isEmpty((String) ((ctg) yj0Var.d).b)) {
                            bundle.putString("oldSkuPurchaseToken", (String) ((ctg) yj0Var.d).b);
                        }
                        ((ctg) yj0Var.d).getClass();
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
                        hsg listIterator = ((tsg) yj0Var.e).listIterator(0);
                        while (listIterator.hasNext()) {
                        }
                        if (!arrayList4.isEmpty()) {
                            c3h n = j3h.n();
                            n.b();
                            j3h.o((j3h) n.b, arrayList4);
                            bundle.putByteArray("subscriptionProductReplacementParamsList", ((j3h) n.a()).a());
                        }
                        if (arrayList.isEmpty()) {
                            ArrayList arrayList5 = new ArrayList(tsgVar.size() - 1);
                            ArrayList arrayList6 = new ArrayList(tsgVar.size() - 1);
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = new ArrayList();
                            int i11 = 0;
                            while (i11 < tsgVar.size()) {
                                xj0 xj0Var5 = (xj0) tsgVar.get(i11);
                                zt8 zt8Var4 = xj0Var5.a;
                                long j6 = j5;
                                if (!zt8Var4.f.isEmpty()) {
                                    arrayList7.add(zt8Var4.f);
                                }
                                arrayList8.add(xj0Var5.b);
                                String str12 = zt8Var4.g;
                                ArrayList arrayList11 = zt8Var4.i;
                                if (arrayList11 != null && !arrayList11.isEmpty()) {
                                    ArrayList arrayList12 = zt8Var4.i;
                                    int size4 = arrayList12.size();
                                    int i12 = 0;
                                    while (i12 < size4) {
                                        Object obj3 = arrayList12.get(i12);
                                        i12++;
                                        ArrayList arrayList13 = arrayList12;
                                        wt8 wt8Var2 = (wt8) obj3;
                                        String str13 = str12;
                                        if (!TextUtils.isEmpty(wt8Var2.f)) {
                                            str4 = wt8Var2.f;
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
                                    arrayList5.add(((xj0) tsgVar.get(i11)).a.c);
                                    arrayList6.add(((xj0) tsgVar.get(i11)).a.d);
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
                                throw zo6.l(it3);
                            }
                            if (!arrayList14.isEmpty()) {
                                bundle.putStringArrayList("skuDetailsTokens", arrayList14);
                            }
                            if (arrayList.size() > 1) {
                                ArrayList arrayList15 = new ArrayList(arrayList.size() - 1);
                                ArrayList arrayList16 = new ArrayList(arrayList.size() - 1);
                                if (1 < arrayList.size()) {
                                    arrayList.get(1).getClass();
                                    v8f.e();
                                    return null;
                                }
                                bundle.putStringArrayList("additionalSkus", arrayList15);
                                bundle.putStringArrayList("additionalSkuTypes", arrayList16);
                            }
                            j2 = j5;
                        }
                        if (bundle.containsKey("SKU_OFFER_ID_TOKEN_LIST") && !this.o) {
                            zj0 zj0Var9 = exg.l;
                            A(21, zj0Var9, j2, false);
                            C(zj0Var9);
                            return zj0Var9;
                        }
                        if (TextUtils.isEmpty(xj0Var.a.b.optString("packageName"))) {
                            z4 = false;
                        } else {
                            bundle.putString("skuPackageName", xj0Var.a.b.optString("packageName"));
                            z4 = true;
                        }
                        Intent intent = activity.getIntent();
                        if (intent == null) {
                            mug.h("BillingClient", "Activity's intent is null.");
                        } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                            String stringExtra = intent.getStringExtra("PROXY_PACKAGE");
                            bundle.putString("proxyPackage", stringExtra);
                            try {
                                bundle.putString("proxyPackageVersion", this.g.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                            } catch (PackageManager.NameNotFoundException unused) {
                                bundle.putString("proxyPackageVersion", "package not found");
                            }
                        }
                        final int i13 = (!this.r || tsgVar.isEmpty()) ? (this.p && z4) ? 15 : this.n ? 9 : 6 : 17;
                        final String str14 = str;
                        final ?? r4 = str2;
                        f = f(new Callable(i13, str14, r4, yj0Var, bundle) { // from class: gui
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
                                wlg wlgVar;
                                oj0 oj0Var = oj0.this;
                                byte b3 = this.b;
                                String str15 = this.c;
                                String str16 = this.d;
                                Bundle bundle2 = this.e;
                                try {
                                    synchronized (oj0Var.a) {
                                        wlgVar = oj0Var.i;
                                    }
                                    if (wlgVar == null) {
                                        return mug.c(ws7.r1, exg.h);
                                    }
                                    return ((llg) wlgVar).b0(b3, oj0Var.g.getPackageName(), str15, str16, bundle2);
                                } catch (DeadObjectException e2) {
                                    zj0 zj0Var10 = exg.h;
                                    String a2 = nwg.a(e2);
                                    c = mug.c(5, zj0Var10);
                                    if (a2 != null) {
                                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                                    }
                                    return c;
                                } catch (Exception e3) {
                                    zj0 zj0Var11 = exg.f;
                                    String a3 = nwg.a(e3);
                                    c = mug.c(5, zj0Var11);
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
                        f = f(new lig(this, str, r42, (byte) 7), 5000L, null, this.e, e());
                        j3 = r42;
                    }
                    try {
                        if (f == null) {
                            try {
                                zj0 zj0Var10 = exg.b;
                                A(25, zj0Var10, j2, z);
                                C(zj0Var10);
                                return zj0Var10;
                            } catch (CancellationException e2) {
                                e = e2;
                                z5 = z;
                                j3 = j2;
                                mug.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                                zj0 zj0Var11 = exg.i;
                                B(4, zj0Var11, nwg.a(e), j3, z5);
                                C(zj0Var11);
                                return zj0Var11;
                            } catch (TimeoutException e3) {
                                e = e3;
                                z5 = z;
                                j3 = j2;
                                mug.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                                zj0 zj0Var112 = exg.i;
                                B(4, zj0Var112, nwg.a(e), j3, z5);
                                C(zj0Var112);
                                return zj0Var112;
                            } catch (Exception e4) {
                                e = e4;
                                z5 = z;
                                j3 = j2;
                                mug.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                                zj0 zj0Var12 = exg.h;
                                B(5, zj0Var12, nwg.a(e), j3, z5);
                                C(zj0Var12);
                                return zj0Var12;
                            }
                        }
                        z5 = z;
                        j3 = j2;
                        Bundle bundle2 = (Bundle) f.get(5000L, TimeUnit.MILLISECONDS);
                        int a2 = mug.a("BillingClient", bundle2);
                        String f2 = mug.f("BillingClient", bundle2);
                        if (a2 == 0) {
                            Intent intent2 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
                            intent2.putExtra("BUY_INTENT", (PendingIntent) bundle2.getParcelable("BUY_INTENT"));
                            intent2.putExtra("billingClientTransactionId", j3);
                            intent2.putExtra("wasServiceAutoReconnected", z5);
                            activity.startActivity(intent2);
                            return exg.g;
                        }
                        mug.h("BillingClient", "Unable to buy item, Error response code: " + a2);
                        zj0 a3 = exg.a(a2, f2);
                        try {
                            if (bundle2 != null) {
                                try {
                                    obj = bundle2.get("LOG_REASON");
                                } catch (Throwable th) {
                                    mug.h("BillingClient", "Failed to get log reason from bundle: ".concat(String.valueOf(th.getMessage())));
                                }
                                if (obj != null) {
                                    if (obj instanceof Integer) {
                                        b = emg.b(((Integer) obj).intValue());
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
                                                mug.h("BillingClient", "Failed to get additional log details from bundle: ".concat(String.valueOf(th2.getMessage())));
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
                                    mug.h("BillingClient", "Unexpected type for bundle log reason: " + obj.getClass().getName());
                                }
                            }
                            B(i2, a3, str3, j4, z2);
                            C(a3);
                            return a3;
                        } catch (CancellationException e5) {
                            e = e5;
                            j3 = j4;
                            z5 = z2;
                            mug.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                            zj0 zj0Var1122 = exg.i;
                            B(4, zj0Var1122, nwg.a(e), j3, z5);
                            C(zj0Var1122);
                            return zj0Var1122;
                        } catch (TimeoutException e6) {
                            e = e6;
                            j3 = j4;
                            z5 = z2;
                            mug.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                            zj0 zj0Var11222 = exg.i;
                            B(4, zj0Var11222, nwg.a(e), j3, z5);
                            C(zj0Var11222);
                            return zj0Var11222;
                        } catch (Exception e7) {
                            e = e7;
                            j3 = j4;
                            z5 = z2;
                            mug.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                            zj0 zj0Var122 = exg.h;
                            B(5, zj0Var122, nwg.a(e), j3, z5);
                            C(zj0Var122);
                            return zj0Var122;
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
                        mug.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        zj0 zj0Var112222 = exg.i;
                        B(4, zj0Var112222, nwg.a(e), j3, z5);
                        C(zj0Var112222);
                        return zj0Var112222;
                    } catch (TimeoutException e9) {
                        e = e9;
                        mug.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        zj0 zj0Var1122222 = exg.i;
                        B(4, zj0Var1122222, nwg.a(e), j3, z5);
                        C(zj0Var1122222);
                        return zj0Var1122222;
                    } catch (Exception e10) {
                        e = e10;
                        mug.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                        zj0 zj0Var1222 = exg.h;
                        B(5, zj0Var1222, nwg.a(e), j3, z5);
                        C(zj0Var1222);
                        return zj0Var1222;
                    }
                } else {
                    a = exg.g;
                    str = str5;
                }
                j = nextLong;
                zj0Var2 = a;
                str2 = str6;
                if (zj0Var2 != exg.g) {
                }
            }
        }
        if (!this.m) {
            mug.h("BillingClient", "Current client doesn't support extra params for buy intent.");
            zj0 zj0Var13 = exg.e;
            A(18, zj0Var13, nextLong, false);
            C(zj0Var13);
            return zj0Var13;
        }
        if (arrayList.size() <= 1) {
        }
        if (tsgVar.isEmpty()) {
        }
        if (((tsg) yj0Var.e).isEmpty()) {
        }
        j = nextLong;
        zj0Var2 = a;
        str2 = str6;
        if (zj0Var2 != exg.g) {
        }
    }

    public void c(m59 m59Var, uf0 uf0Var) {
        if (f(new lig(this, uf0Var, m59Var, (byte) 2), 30000L, new kv4((Object) this, (Object) uf0Var, (byte) 18), r(), e()) == null) {
            zj0 u = u();
            x(25, 7, u);
            hsg hsgVar = tsg.b;
            ((vj0) uf0Var.b).d(u, cvg.e);
        }
    }

    public void d(wj0 wj0Var) {
        l(wj0Var);
    }

    public final synchronized ExecutorService e() {
        ExecutorService executorService;
        executorService = this.z;
        if (executorService == null) {
            executorService = Executors.newFixedThreadPool(mug.a, new yv7(this));
            this.z = executorService;
        }
        return executorService;
    }

    public final void g(yt2 yt2Var, String str, zj0 zj0Var, int i, String str2, Exception exc) {
        mug.i("BillingClient", str2, exc);
        z(i, 4, zj0Var, nwg.a(exc));
        yt2Var.b(zj0Var);
    }

    public final void h(ouh ouhVar) {
        try {
            rpg rpgVar = this.h;
            int i = this.l;
            rpgVar.getClass();
            try {
                jyh jyhVar = (jyh) ((uyh) rpgVar.b).g();
                jyhVar.b();
                uyh.p((uyh) jyhVar.b, i);
                rpgVar.b = (uyh) jyhVar.a();
                rpgVar.b(ouhVar);
            } catch (Throwable th) {
                mug.i("BillingLogger", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            mug.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void i(ovh ovhVar) {
        try {
            rpg rpgVar = this.h;
            int i = this.l;
            rpgVar.getClass();
            try {
                jyh jyhVar = (jyh) ((uyh) rpgVar.b).g();
                jyhVar.b();
                uyh.p((uyh) jyhVar.b, i);
                uyh uyhVar = (uyh) jyhVar.a();
                rpgVar.b = uyhVar;
                try {
                    rpgVar.j(ovhVar, uyhVar);
                } catch (Throwable th) {
                    mug.i("BillingLogger", "Unable to log.", th);
                }
            } catch (Throwable th2) {
                mug.i("BillingLogger", "Unable to log.", th2);
            }
        } catch (Throwable th3) {
            mug.i("BillingClient", "Unable to log.", th3);
        }
    }

    public final void j(int i, zj0 zj0Var) {
        try {
            int i2 = nwg.a;
            cuh cuhVar = (cuh) nwg.b(i, 6, zj0Var, null, mxh.b).g();
            e4i r = m4i.r();
            r.c(false);
            r.d();
            cuhVar.d(r);
            h((ouh) cuhVar.a());
        } catch (Throwable th) {
            mug.i("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(int i) {
        synchronized (this.a) {
            if (this.b == 3) {
                return;
            }
            byte b = this.b;
            mug.g("BillingClient", "Setting clientState from " + (b != 0 ? b != 1 ? b != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED") + " to " + (i != 0 ? i != 1 ? i != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED"));
            this.b = i;
        }
    }

    public final void l(pj0 pj0Var) {
        int i;
        zj0 zj0Var;
        zj0 zj0Var2;
        synchronized (this.a) {
            if (o()) {
                zj0Var = t();
            } else {
                if (this.b == 1) {
                    mug.h("BillingClient", "Client is already in the process of connecting to billing service.");
                    zj0Var2 = exg.c;
                    j(37, zj0Var2);
                } else if (this.b == 3) {
                    mug.h("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                    zj0Var2 = exg.h;
                    j(38, zj0Var2);
                } else {
                    k(1);
                    m();
                    mug.g("BillingClient", "Starting in-app billing setup.");
                    this.j = new kqg(this, pj0Var);
                    xqg xqgVar = this.j.b;
                    xqgVar.c = 0L;
                    xqgVar.b = false;
                    xqgVar.a();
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
                                mug.h("BillingClient", "The device doesn't have valid Play Store.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                intent2.putExtra("playBillingLibraryVersion", this.c);
                                synchronized (this.a) {
                                    if (this.b == 2) {
                                        zj0Var = t();
                                    } else if (this.b != 1) {
                                        mug.h("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                        zj0Var2 = exg.h;
                                        j(ws7.p1, zj0Var2);
                                    } else {
                                        kqg kqgVar = this.j;
                                        if (this.g.bindService(intent2, kqgVar, 1)) {
                                            mug.g("BillingClient", "Service was bonded successfully.");
                                            zj0Var = null;
                                        } else {
                                            mug.h("BillingClient", "Connection to Billing service is blocked.");
                                            i = 39;
                                        }
                                    }
                                }
                            }
                        } else {
                            mug.h("BillingClient", "The device doesn't have valid Play Store.");
                        }
                    }
                    k(0);
                    mug.g("BillingClient", "Billing service unavailable on device.");
                    zj0 zj0Var3 = exg.a;
                    j(i, zj0Var3);
                    zj0Var = zj0Var3;
                }
                zj0Var = zj0Var2;
            }
        }
        if (zj0Var != null) {
            pj0Var.a(zj0Var);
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
                        mug.i("BillingClient", "There was an exception while unbinding service!", th);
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
        eog eogVar = this.B;
        if (eogVar == null) {
            scg.i("ticker");
            return false;
        }
        long a = eogVar.a();
        long j = 30000;
        int i = 1;
        long j2 = 30000;
        while (i <= 3) {
            try {
            } catch (Exception e) {
                if (e instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                mug.i("BillingClient", "Error during reconnection attempt: ", e);
            }
            if (Math.max(0L, j2) <= 0) {
                mug.h("BillingClient", "No time remaining for reconnection attempt.");
                return o();
            }
            mug.g("BillingClient", "Already connected or not opted into auto reconnection.");
            zj0 zj0Var = exg.g;
            timeUnit.getClass();
            int i2 = zj0Var.a;
            if (i2 == 0) {
                mug.g("BillingClient", "Reconnection succeeded with result: " + i2);
                return o();
            }
            mug.h("BillingClient", "Reconnection failed with result: " + i2);
            j2 = j - (((eogVar.a() - a) + 0) / 1000000);
            long j3 = j;
            long pow = ((long) Math.pow(2.0d, i - 1)) * 1000;
            if (j2 < pow) {
                mug.h("BillingClient", "Reconnection failed due to timeout limit reached.");
                return o();
            }
            if (i < 3 && pow > 0) {
                try {
                    Thread.sleep(pow);
                    j2 = j3 - (((eogVar.a() - a) + 0) / 1000000);
                } catch (InterruptedException e2) {
                    Thread.currentThread().interrupt();
                    mug.i("BillingClient", "Error sleeping during reconnection attempt: ", e2);
                }
            }
            i++;
            j = j3;
        }
        mug.h("BillingClient", "Max retries reached.");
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

    public final yq s(zj0 zj0Var, int i, String str, Exception exc) {
        mug.i("BillingClient", str, exc);
        z(i, 7, zj0Var, nwg.a(exc));
        return new yq(zj0Var.a, zj0Var.c, new ArrayList(), new ArrayList());
    }

    public final zj0 t() {
        mug.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        wuh s = ovh.s();
        s.b();
        ovh.r((ovh) s.b, 6);
        e4i r = m4i.r();
        r.b();
        m4i.q((m4i) r.b);
        r.c(false);
        r.d();
        s.b();
        ovh.q((ovh) s.b, (m4i) r.a());
        i((ovh) s.a());
        return exg.g;
    }

    public final zj0 u() {
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i = 0; i < 2; i++) {
                if (this.b == iArr[i]) {
                    return exg.h;
                }
            }
            return exg.f;
        }
    }

    public final rpg w(zj0 zj0Var, int i, String str, Exception exc) {
        z(i, 9, zj0Var, nwg.a(exc));
        mug.i("BillingClient", str, exc);
        return new rpg(zj0Var, (ArrayList) null);
    }

    public final void x(int i, int i2, zj0 zj0Var) {
        try {
            int i3 = nwg.a;
            h(nwg.b(i, i2, zj0Var, null, mxh.b));
        } catch (Throwable th) {
            mug.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void y(int i, zj0 zj0Var, long j) {
        try {
            int i2 = nwg.a;
            try {
                this.h.c(nwg.b(i, 2, zj0Var, null, mxh.b), this.l, j);
            } catch (Throwable th) {
                mug.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            mug.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void z(int i, int i2, zj0 zj0Var, String str) {
        try {
            int i3 = nwg.a;
            h(nwg.b(i, i2, zj0Var, str, mxh.b));
        } catch (Throwable th) {
            mug.i("BillingClient", "Unable to log.", th);
        }
    }

    public oj0(wii wiiVar, Context context, bl blVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = sog.a;
        this.c = "8.0.0";
        String v = v();
        this.d = v;
        this.g = context.getApplicationContext();
        jyh x = uyh.x();
        x.b();
        uyh.v((uyh) x.b);
        if (v != null) {
            x.b();
            uyh.w((uyh) x.b, v);
        }
        String packageName = this.g.getPackageName();
        x.b();
        uyh.t((uyh) x.b, packageName);
        x.b();
        uyh.q((uyh) x.b, nextLong);
        x.b();
        uyh.u((uyh) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        uyh.n((uyh) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            uyh.o((uyh) x.b, i2);
        } catch (Throwable th) {
            mug.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new rpg(this.g, (uyh) x.a());
        mug.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new yj0(this.g, null, this.h);
        this.x = wiiVar;
        this.g.getPackageName();
    }
}
