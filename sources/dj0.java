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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class dj0 extends c2e {
    public final Long A;
    public final lod B;
    public final String c;
    public final String d;
    public volatile oj0 f;
    public final Context g;
    public final vec h;
    public volatile cmd i;
    public volatile tqd j;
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
    public final yje x;
    public final boolean y;
    public ExecutorService z;
    public final Object a = new Object();
    public volatile byte b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int l = 0;

    public dj0(yje yjeVar, Context context, lj0 lj0Var, nk nkVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = zod.a;
        this.c = "8.0.0";
        String w = w();
        this.d = w;
        this.g = context.getApplicationContext();
        wye x = hze.x();
        x.b();
        hze.v((hze) x.b);
        if (w != null) {
            x.b();
            hze.w((hze) x.b, w);
        }
        String packageName = this.g.getPackageName();
        x.b();
        hze.t((hze) x.b, packageName);
        x.b();
        hze.q((hze) x.b, nextLong);
        x.b();
        hze.u((hze) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        hze.n((hze) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            hze.o((hze) x.b, i2);
        } catch (Throwable th) {
            tud.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new vec(this.g, (hze) x.a());
        if (lj0Var == null) {
            tud.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new oj0(this.g, lj0Var, this.h);
        this.x = yjeVar;
        this.y = false;
        this.g.getPackageName();
    }

    public static Future f(Callable callable, long j, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future submit = executorService.submit(callable);
            handler.postDelayed(new qzd(submit, runnable, (byte) 14), (long) (j * 0.95d));
            return submit;
        } catch (Exception e) {
            tud.i("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    public static void p(dj0 dj0Var, int i) {
        if (i != 0) {
            dj0Var.k(0);
            return;
        }
        synchronized (dj0Var.a) {
            if (dj0Var.b == 3) {
                return;
            }
            dj0Var.k(2);
            oj0 oj0Var = dj0Var.f != null ? dj0Var.f : null;
            if (oj0Var != null) {
                boolean z = dj0Var.u;
                IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                oj0Var.b = z;
                cpf cpfVar = (cpf) oj0Var.f;
                Context context = (Context) oj0Var.a;
                cpfVar.a(context, intentFilter2);
                boolean z2 = oj0Var.b;
                cpf cpfVar2 = (cpf) oj0Var.e;
                if (z2) {
                    cpfVar2.b(context, intentFilter);
                } else {
                    cpfVar2.a(context, intentFilter);
                }
            }
        }
    }

    public static /* bridge */ /* synthetic */ boolean q(dj0 dj0Var) {
        boolean z;
        synchronized (dj0Var.a) {
            z = dj0Var.b == 1;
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

    public final void A(int i, int i2, pj0 pj0Var, String str) {
        try {
            int i3 = vwd.a;
            h(vwd.b(i, i2, pj0Var, str, yxe.b));
        } catch (Throwable th) {
            tud.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void B(int i, pj0 pj0Var, long j, boolean z) {
        try {
            int i2 = vwd.a;
            try {
                this.h.C(vwd.b(i, 2, pj0Var, null, yxe.b), this.l, j, z);
            } catch (Throwable th) {
                tud.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            tud.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void C(int i, pj0 pj0Var, String str, long j, boolean z) {
        try {
            int i2 = vwd.a;
            try {
                this.h.C(vwd.b(i, 2, pj0Var, str, yxe.b), this.l, j, z);
            } catch (Throwable th) {
                tud.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            tud.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void D(pj0 pj0Var) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new iw4((Object) this, (Object) pj0Var, (byte) 16));
    }

    public void a(sv2 sv2Var, tv2 tv2Var) {
        if (f(new mid(this, tv2Var, sv2Var, (byte) 1), 30000L, new iw4(this, tv2Var, sv2Var), r(), e()) == null) {
            pj0 u = u();
            y(25, 4, u);
            tv2Var.e(u);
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
    /* JADX WARN: Type inference failed for: r16v2, types: [pj0] */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r4v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v55, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v26, types: [android.os.BaseBundle, android.os.Bundle] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public pj0 b(Activity activity, final oj0 oj0Var) {
        boolean z;
        int i;
        ?? r16;
        String str;
        long j;
        boolean z2;
        String str2;
        pj0 pj0Var;
        uw8 uw8Var;
        pj0 pj0Var2;
        pj0 a;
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
        if (this.f == null || ((lj0) this.f.c) == null) {
            pj0 pj0Var3 = nxd.o;
            z(12, pj0Var3, nextLong);
            return pj0Var3;
        }
        try {
            u0e v = v(1);
            TimeUnit.MILLISECONDS.getClass();
            int i4 = ((pj0) ((j0e) v).a).a;
            if (i4 == 0) {
                tud.g("BillingClient", "Reconnection succeeded with result: " + i4);
            } else {
                tud.h("BillingClient", "Reconnection failed with result: " + i4);
            }
        } catch (Exception e) {
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            tud.i("BillingClient", "Error during reconnection attempt: ", e);
        }
        if (!o()) {
            pj0 pj0Var4 = nxd.h;
            z(2, pj0Var4, nextLong);
            D(pj0Var4);
            return pj0Var4;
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
        arrayList.addAll((ArrayList) oj0Var.f);
        btd btdVar = (btd) oj0Var.e;
        Iterator it = arrayList.iterator();
        if ((it.hasNext() ? it.next() : null) != null) {
            ffc.d();
            return null;
        }
        psd psdVar = (psd) btdVar.iterator();
        mj0 mj0Var = (mj0) (psdVar.hasNext() ? psdVar.next() : null);
        xw8 xw8Var = mj0Var.a;
        String str5 = xw8Var.c;
        String str6 = xw8Var.d;
        if (str6.equals("subs") && !this.k) {
            tud.h("BillingClient", "Current client doesn't support subscriptions.");
            pj0 pj0Var5 = nxd.j;
            B(9, pj0Var5, nextLong, z);
            D(pj0Var5);
            return pj0Var5;
        }
        if (((String) oj0Var.a) == null && ((String) oj0Var.c) == null) {
            nj0 nj0Var = (nj0) oj0Var.d;
            nj0Var.getClass();
            if (nj0Var.a == 0 && !oj0Var.b) {
                btd btdVar2 = (btd) oj0Var.e;
                if (btdVar2 != null) {
                    int size = btdVar2.size();
                    r16 = 0;
                    for (int i5 = i; i5 < size; i5++) {
                    }
                } else {
                    r16 = 0;
                }
                if (arrayList.size() <= 1 && !this.q) {
                    tud.h("BillingClient", "Current client doesn't support multi-item purchases.");
                    pj0 pj0Var6 = nxd.k;
                    B(19, pj0Var6, nextLong, z);
                    D(pj0Var6);
                    return pj0Var6;
                }
                if (btdVar.isEmpty() && !this.r) {
                    tud.h("BillingClient", "Current client doesn't support purchases with ProductDetails.");
                    pj0 pj0Var7 = nxd.m;
                    B(20, pj0Var7, nextLong, z);
                    D(pj0Var7);
                    return pj0Var7;
                }
                if (((btd) oj0Var.e).isEmpty()) {
                    mj0 mj0Var2 = (mj0) ((btd) oj0Var.e).get(i);
                    int i6 = 1;
                    while (true) {
                        str = str5;
                        if (i6 < ((btd) oj0Var.e).size()) {
                            mj0 mj0Var3 = (mj0) ((btd) oj0Var.e).get(i6);
                            int i7 = i6;
                            if (!mj0Var3.a.d.equals(mj0Var2.a.d) && !mj0Var3.a.d.equals("play_pass_subs")) {
                                a = nxd.a(5, "All products should have same ProductType.");
                                break;
                            }
                            i6 = i7 + 1;
                            str5 = str;
                        } else {
                            xw8 xw8Var2 = mj0Var2.a;
                            String optString = xw8Var2.b.optString("packageName");
                            HashMap hashMap = new HashMap();
                            HashSet hashSet = new HashSet();
                            j = nextLong;
                            btd btdVar3 = (btd) oj0Var.e;
                            int size2 = btdVar3.size();
                            z2 = z;
                            int i8 = 0;
                            while (true) {
                                if (i8 < size2) {
                                    btd btdVar4 = btdVar3;
                                    mj0 mj0Var4 = (mj0) btdVar3.get(i8);
                                    int i9 = size2;
                                    xw8 xw8Var3 = mj0Var4.a;
                                    int i10 = i8;
                                    ArrayList arrayList2 = xw8Var3.h;
                                    String str7 = xw8Var3.c;
                                    if (arrayList2 != null) {
                                        str2 = str6;
                                        if (mj0Var4.b == null) {
                                            pj0Var = nxd.a(5, "offerToken is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: " + str7);
                                            break;
                                        }
                                    } else {
                                        str2 = str6;
                                    }
                                    if (hashMap.containsKey(str7)) {
                                        pj0Var = nxd.a(5, "ProductId can not be duplicated. Invalid product id: " + xw8Var3.c + ".");
                                        break;
                                    }
                                    hashMap.put(xw8Var3.c, mj0Var4);
                                    if (!xw8Var2.d.equals("play_pass_subs") && !xw8Var3.d.equals("play_pass_subs") && !optString.equals(xw8Var3.b.optString("packageName"))) {
                                        pj0Var = nxd.a(5, "All products must have the same package name.");
                                        break;
                                    }
                                    i8 = i10 + 1;
                                    size2 = i9;
                                    btdVar3 = btdVar4;
                                    str6 = str2;
                                } else {
                                    str2 = str6;
                                    Iterator it2 = hashSet.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            String str8 = (String) it2.next();
                                            if (hashMap.containsKey(str8)) {
                                                pj0Var = nxd.a(5, "OldProductId must not be one of the products to be purchased. Invalid old product id: " + str8 + ".");
                                                break;
                                            }
                                        } else {
                                            ArrayList arrayList3 = xw8Var2.i;
                                            String str9 = mj0Var2.b;
                                            if (str9 != null && arrayList3 != null) {
                                                int size3 = arrayList3.size();
                                                int i11 = 0;
                                                while (true) {
                                                    if (i11 >= size3) {
                                                        uw8Var = r16;
                                                        break;
                                                    }
                                                    Object obj2 = arrayList3.get(i11);
                                                    i11++;
                                                    uw8Var = (uw8) obj2;
                                                    if (str9.equals(uw8Var.d)) {
                                                        break;
                                                    }
                                                }
                                                if (uw8Var != null && uw8Var.g != null) {
                                                    pj0Var = nxd.a(5, "Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay.");
                                                }
                                            }
                                            pj0Var = nxd.g;
                                        }
                                    }
                                }
                            }
                            pj0Var2 = pj0Var;
                        }
                    }
                } else {
                    a = nxd.g;
                    str = str5;
                }
                j = nextLong;
                z2 = z;
                pj0Var2 = a;
                str2 = str6;
                if (pj0Var2 == nxd.g) {
                    B(dv7.s1, pj0Var2, j, z2);
                    D(pj0Var2);
                    return pj0Var2;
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
                    int i12 = tud.a;
                    z3 = z8;
                    final ?? bundle = new Bundle();
                    tud.b(bundle, str10, str11, longValue);
                    bundle.putLong("billingClientTransactionId", j5);
                    byte b = ((nj0) oj0Var.d).a;
                    if (b != 0) {
                        bundle.putInt("prorationMode", b);
                    }
                    if (!TextUtils.isEmpty((String) oj0Var.a)) {
                        bundle.putString("accountId", (String) oj0Var.a);
                    }
                    if (!TextUtils.isEmpty((String) oj0Var.c)) {
                        bundle.putString("obfuscatedProfileId", (String) oj0Var.c);
                    }
                    if (!TextUtils.isEmpty((String) ((nj0) oj0Var.d).b)) {
                        bundle.putString("oldSkuPurchaseToken", (String) ((nj0) oj0Var.d).b);
                    }
                    ((nj0) oj0Var.d).getClass();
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
                    psd listIterator = ((btd) oj0Var.e).listIterator(0);
                    while (listIterator.hasNext()) {
                    }
                    if (!arrayList4.isEmpty()) {
                        m3e n = t3e.n();
                        n.b();
                        t3e.o((t3e) n.b, arrayList4);
                        bundle.putByteArray("subscriptionProductReplacementParamsList", ((t3e) n.a()).a());
                    }
                    if (arrayList.isEmpty()) {
                        ArrayList arrayList5 = new ArrayList(btdVar.size() - 1);
                        ArrayList arrayList6 = new ArrayList(btdVar.size() - 1);
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        int i13 = 0;
                        while (i13 < btdVar.size()) {
                            mj0 mj0Var5 = (mj0) btdVar.get(i13);
                            xw8 xw8Var4 = mj0Var5.a;
                            long j6 = j5;
                            if (!xw8Var4.f.isEmpty()) {
                                arrayList7.add(xw8Var4.f);
                            }
                            arrayList8.add(mj0Var5.b);
                            String str12 = xw8Var4.g;
                            ArrayList arrayList11 = xw8Var4.i;
                            if (arrayList11 != null && !arrayList11.isEmpty()) {
                                ArrayList arrayList12 = xw8Var4.i;
                                int size4 = arrayList12.size();
                                int i14 = 0;
                                while (i14 < size4) {
                                    Object obj3 = arrayList12.get(i14);
                                    i14++;
                                    ArrayList arrayList13 = arrayList12;
                                    uw8 uw8Var2 = (uw8) obj3;
                                    String str13 = str12;
                                    if (!TextUtils.isEmpty(uw8Var2.f)) {
                                        str4 = uw8Var2.f;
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
                                arrayList5.add(((mj0) btdVar.get(i13)).a.c);
                                arrayList6.add(((mj0) btdVar.get(i13)).a.d);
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
                            throw j07.l(it3);
                        }
                        if (!arrayList14.isEmpty()) {
                            bundle.putStringArrayList("skuDetailsTokens", arrayList14);
                        }
                        if (arrayList.size() > 1) {
                            ArrayList arrayList15 = new ArrayList(arrayList.size() - 1);
                            ArrayList arrayList16 = new ArrayList(arrayList.size() - 1);
                            if (1 < arrayList.size()) {
                                arrayList.get(1).getClass();
                                ffc.d();
                                return r16;
                            }
                            bundle.putStringArrayList("additionalSkus", arrayList15);
                            bundle.putStringArrayList("additionalSkuTypes", arrayList16);
                        }
                        j2 = j5;
                    }
                    if (bundle.containsKey("SKU_OFFER_ID_TOKEN_LIST") && !this.o) {
                        pj0 pj0Var8 = nxd.l;
                        B(21, pj0Var8, j2, z3);
                        D(pj0Var8);
                        return pj0Var8;
                    }
                    if (TextUtils.isEmpty(mj0Var.a.b.optString("packageName"))) {
                        z7 = false;
                    } else {
                        bundle.putString("skuPackageName", mj0Var.a.b.optString("packageName"));
                        z7 = true;
                    }
                    Intent intent = activity.getIntent();
                    if (intent == null) {
                        tud.h("BillingClient", "Activity's intent is null.");
                    } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                        String stringExtra = intent.getStringExtra("PROXY_PACKAGE");
                        bundle.putString("proxyPackage", stringExtra);
                        try {
                            bundle.putString("proxyPackageVersion", this.g.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                        } catch (PackageManager.NameNotFoundException unused) {
                            bundle.putString("proxyPackageVersion", "package not found");
                        }
                    }
                    final int i15 = (!this.r || btdVar.isEmpty()) ? (this.p && z7) ? 15 : this.n ? 9 : 6 : 17;
                    final String str14 = str;
                    final ?? r4 = str2;
                    f = f(new Callable(i15, str14, r4, oj0Var, bundle) { // from class: wuf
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
                            cmd cmdVar;
                            dj0 dj0Var = dj0.this;
                            byte b2 = this.b;
                            String str15 = this.c;
                            String str16 = this.d;
                            Bundle bundle2 = this.e;
                            try {
                                synchronized (dj0Var.a) {
                                    cmdVar = dj0Var.i;
                                }
                                if (cmdVar == null) {
                                    return tud.c(nxd.h, dv7.r1);
                                }
                                return ((rld) cmdVar).b0(b2, dj0Var.g.getPackageName(), str15, str16, bundle2);
                            } catch (DeadObjectException e2) {
                                pj0 pj0Var9 = nxd.h;
                                String a2 = vwd.a(e2);
                                c = tud.c(pj0Var9, 5);
                                if (a2 != null) {
                                    c.putString("ADDITIONAL_LOG_DETAILS", a2);
                                }
                                return c;
                            } catch (Exception e3) {
                                pj0 pj0Var10 = nxd.f;
                                String a3 = vwd.a(e3);
                                c = tud.c(pj0Var10, 5);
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
                    f = f(new mid(this, str, r42, (byte) 7), 5000L, null, this.e, e());
                    j3 = r42;
                    z4 = z8;
                }
                try {
                    if (f == null) {
                        try {
                            pj0 pj0Var9 = nxd.b;
                            B(25, pj0Var9, j2, z3);
                            D(pj0Var9);
                            return pj0Var9;
                        } catch (CancellationException e2) {
                            e = e2;
                            j3 = j2;
                            z4 = z3;
                            tud.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                            pj0 pj0Var10 = nxd.i;
                            C(4, pj0Var10, vwd.a(e), j3, z4);
                            D(pj0Var10);
                            return pj0Var10;
                        } catch (TimeoutException e3) {
                            e = e3;
                            j3 = j2;
                            z4 = z3;
                            tud.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                            pj0 pj0Var102 = nxd.i;
                            C(4, pj0Var102, vwd.a(e), j3, z4);
                            D(pj0Var102);
                            return pj0Var102;
                        } catch (Exception e4) {
                            e = e4;
                            j3 = j2;
                            z4 = z3;
                            tud.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                            pj0 pj0Var11 = nxd.h;
                            C(5, pj0Var11, vwd.a(e), j3, z4);
                            D(pj0Var11);
                            return pj0Var11;
                        }
                    }
                    long j7 = j2;
                    boolean z11 = z3;
                    Bundle bundle2 = (Bundle) f.get(5000L, TimeUnit.MILLISECONDS);
                    int a2 = tud.a("BillingClient", bundle2);
                    String f2 = tud.f("BillingClient", bundle2);
                    if (a2 == 0) {
                        Intent intent2 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
                        intent2.putExtra("BUY_INTENT", (PendingIntent) bundle2.getParcelable("BUY_INTENT"));
                        intent2.putExtra("billingClientTransactionId", j7);
                        intent2.putExtra("wasServiceAutoReconnected", z11);
                        activity.startActivity(intent2);
                        return nxd.g;
                    }
                    tud.h("BillingClient", "Unable to buy item, Error response code: " + a2);
                    pj0 a3 = nxd.a(a2, f2);
                    try {
                        if (bundle2 != null) {
                            try {
                                obj = bundle2.get("LOG_REASON");
                            } catch (Throwable th) {
                                tud.h("BillingClient", "Failed to get log reason from bundle: ".concat(String.valueOf(th.getMessage())));
                            }
                            if (obj != null) {
                                if (obj instanceof Integer) {
                                    d = kwb.d(((Integer) obj).intValue());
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
                                            tud.h("BillingClient", "Failed to get additional log details from bundle: ".concat(String.valueOf(th2.getMessage())));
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
                                tud.h("BillingClient", "Unexpected type for bundle log reason: " + obj.getClass().getName());
                            }
                        }
                        C(i3, a3, str3, j4, z5);
                        D(a3);
                        return a3;
                    } catch (CancellationException e5) {
                        e = e5;
                        j3 = j4;
                        z4 = z5;
                        tud.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        pj0 pj0Var1022 = nxd.i;
                        C(4, pj0Var1022, vwd.a(e), j3, z4);
                        D(pj0Var1022);
                        return pj0Var1022;
                    } catch (TimeoutException e6) {
                        e = e6;
                        j3 = j4;
                        z4 = z5;
                        tud.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        pj0 pj0Var10222 = nxd.i;
                        C(4, pj0Var10222, vwd.a(e), j3, z4);
                        D(pj0Var10222);
                        return pj0Var10222;
                    } catch (Exception e7) {
                        e = e7;
                        j3 = j4;
                        z4 = z5;
                        tud.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                        pj0 pj0Var112 = nxd.h;
                        C(5, pj0Var112, vwd.a(e), j3, z4);
                        D(pj0Var112);
                        return pj0Var112;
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
            tud.h("BillingClient", "Current client doesn't support extra params for buy intent.");
            pj0 pj0Var12 = nxd.e;
            B(18, pj0Var12, nextLong, z);
            D(pj0Var12);
            return pj0Var12;
        }
        if (arrayList.size() <= 1) {
        }
        if (btdVar.isEmpty()) {
        }
        if (((btd) oj0Var.e).isEmpty()) {
        }
        j = nextLong;
        z2 = z;
        pj0Var2 = a;
        str2 = str6;
        if (pj0Var2 == nxd.g) {
        }
    }

    public void c(n19 n19Var, lh0 lh0Var) {
        if (f(new mid(this, lh0Var, n19Var, (byte) 2), 30000L, new qzd(this, lh0Var, (byte) 15), r(), e()) == null) {
            pj0 u = u();
            y(25, 7, u);
            psd psdVar = btd.b;
            ((kj0) lh0Var.b).b(u, jvd.e);
        }
    }

    public void d(lj0 lj0Var) {
        l(lj0Var, 0);
    }

    public final synchronized ExecutorService e() {
        ExecutorService executorService;
        executorService = this.z;
        if (executorService == null) {
            executorService = Executors.newFixedThreadPool(tud.a, new ey7(this));
            this.z = executorService;
        }
        return executorService;
    }

    public final void g(tv2 tv2Var, String str, pj0 pj0Var, int i, String str2, Exception exc) {
        tud.i("BillingClient", str2, exc);
        A(i, 4, pj0Var, vwd.a(exc));
        tv2Var.e(pj0Var);
    }

    public final void h(ave aveVar) {
        try {
            vec vecVar = this.h;
            int i = this.l;
            vecVar.getClass();
            try {
                wye wyeVar = (wye) ((hze) vecVar.b).g();
                wyeVar.b();
                hze.p((hze) wyeVar.b, i);
                vecVar.b = (hze) wyeVar.a();
                vecVar.z(aveVar);
            } catch (Throwable th) {
                tud.i("BillingLogger", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            tud.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void i(awe aweVar) {
        try {
            vec vecVar = this.h;
            int i = this.l;
            vecVar.getClass();
            try {
                wye wyeVar = (wye) ((hze) vecVar.b).g();
                wyeVar.b();
                hze.p((hze) wyeVar.b, i);
                hze hzeVar = (hze) wyeVar.a();
                vecVar.b = hzeVar;
                try {
                    vecVar.I(aweVar, hzeVar);
                } catch (Throwable th) {
                    tud.i("BillingLogger", "Unable to log.", th);
                }
            } catch (Throwable th2) {
                tud.i("BillingLogger", "Unable to log.", th2);
            }
        } catch (Throwable th3) {
            tud.i("BillingClient", "Unable to log.", th3);
        }
    }

    public final void j(int i, int i2, pj0 pj0Var) {
        try {
            int i3 = vwd.a;
            oue oueVar = (oue) vwd.b(i, 6, pj0Var, null, yxe.b).g();
            r4f r = z4f.r();
            r.c(i2 > 0);
            r.d(i2);
            oueVar.d(r);
            h((ave) oueVar.a());
        } catch (Throwable th) {
            tud.i("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(int i) {
        synchronized (this.a) {
            if (this.b == 3) {
                return;
            }
            byte b = this.b;
            tud.g("BillingClient", "Setting clientState from " + (b != 0 ? b != 1 ? b != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED") + " to " + (i != 0 ? i != 1 ? i != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED"));
            this.b = i;
        }
    }

    public final void l(ej0 ej0Var, int i) {
        int i2;
        pj0 pj0Var;
        pj0 pj0Var2;
        synchronized (this.a) {
            if (o()) {
                pj0Var = t(i);
            } else {
                if (this.b == 1) {
                    tud.h("BillingClient", "Client is already in the process of connecting to billing service.");
                    pj0Var2 = nxd.c;
                    j(37, i, pj0Var2);
                } else if (this.b == 3) {
                    tud.h("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                    pj0Var2 = nxd.h;
                    j(38, i, pj0Var2);
                } else {
                    k(1);
                    if (i == 0) {
                        i = 0;
                    }
                    m();
                    tud.g("BillingClient", "Starting in-app billing setup.");
                    this.j = new tqd(this, ej0Var, i);
                    frd frdVar = this.j.b;
                    frdVar.c = 0L;
                    frdVar.b = false;
                    frdVar.a();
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
                                tud.h("BillingClient", "The device doesn't have valid Play Store.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                intent2.putExtra("playBillingLibraryVersion", this.c);
                                synchronized (this.a) {
                                    if (this.b == 2) {
                                        pj0Var = t(i);
                                    } else if (this.b != 1) {
                                        tud.h("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                        pj0Var2 = nxd.h;
                                        j(dv7.p1, i, pj0Var2);
                                    } else {
                                        tqd tqdVar = this.j;
                                        if ((i <= 0 || Build.VERSION.SDK_INT < 29) ? this.g.bindService(intent2, tqdVar, 1) : this.g.bindService(intent2, 1, e(), tqdVar)) {
                                            tud.g("BillingClient", "Service was bonded successfully.");
                                            pj0Var = null;
                                        } else {
                                            tud.h("BillingClient", "Connection to Billing service is blocked.");
                                            i2 = 39;
                                        }
                                    }
                                }
                            }
                        } else {
                            tud.h("BillingClient", "The device doesn't have valid Play Store.");
                        }
                    }
                    k(0);
                    tud.g("BillingClient", "Billing service unavailable on device.");
                    pj0 pj0Var3 = nxd.a;
                    j(i2, i, pj0Var3);
                    pj0Var = pj0Var3;
                }
                pj0Var = pj0Var2;
            }
        }
        if (pj0Var != null) {
            ej0Var.a(pj0Var);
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
                        tud.i("BillingClient", "There was an exception while unbinding service!", th);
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
        lod lodVar = this.B;
        if (lodVar == null) {
            c9d.i("ticker");
            return false;
        }
        long a = lodVar.a();
        long j = 30000;
        int i = 1;
        long j2 = 30000;
        while (i <= 3) {
            try {
            } catch (Exception e) {
                if (e instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                tud.i("BillingClient", "Error during reconnection attempt: ", e);
            }
            if (Math.max(0L, j2) <= 0) {
                tud.h("BillingClient", "No time remaining for reconnection attempt.");
                return o();
            }
            j0e j0eVar = (j0e) v(i);
            timeUnit.getClass();
            int i2 = ((pj0) j0eVar.a).a;
            if (i2 == 0) {
                tud.g("BillingClient", "Reconnection succeeded with result: " + i2);
                return o();
            }
            tud.h("BillingClient", "Reconnection failed with result: " + i2);
            j2 = j - (((lodVar.a() - a) + 0) / 1000000);
            long j3 = j;
            long pow = ((long) Math.pow(2.0d, i - 1)) * 1000;
            if (j2 < pow) {
                tud.h("BillingClient", "Reconnection failed due to timeout limit reached.");
                return o();
            }
            if (i < 3 && pow > 0) {
                try {
                    Thread.sleep(pow);
                    j2 = j3 - (((lodVar.a() - a) + 0) / 1000000);
                } catch (InterruptedException e2) {
                    Thread.currentThread().interrupt();
                    tud.i("BillingClient", "Error sleeping during reconnection attempt: ", e2);
                }
            }
            i++;
            j = j3;
        }
        tud.h("BillingClient", "Max retries reached.");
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

    public final jq s(pj0 pj0Var, int i, String str, Exception exc) {
        tud.i("BillingClient", str, exc);
        A(i, 7, pj0Var, vwd.a(exc));
        return new jq(pj0Var.a, pj0Var.c, new ArrayList(), new ArrayList());
    }

    public final pj0 t(int i) {
        tud.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        ive s = awe.s();
        s.b();
        awe.r((awe) s.b, 6);
        r4f r = z4f.r();
        r.b();
        z4f.q((z4f) r.b);
        r.c(i > 0);
        r.d(i);
        s.b();
        awe.q((awe) s.b, (z4f) r.a());
        i((awe) s.a());
        return nxd.g;
    }

    public final pj0 u() {
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i = 0; i < 2; i++) {
                if (this.b == iArr[i]) {
                    return nxd.h;
                }
            }
            return nxd.f;
        }
    }

    public final u0e v(int i) {
        tud.g("BillingClient", "Already connected or not opted into auto reconnection.");
        return new j0e(nxd.g);
    }

    public final vec x(pj0 pj0Var, int i, String str, Exception exc) {
        A(i, 9, pj0Var, vwd.a(exc));
        tud.i("BillingClient", str, exc);
        return new vec(pj0Var, null, (byte) 16);
    }

    public final void y(int i, int i2, pj0 pj0Var) {
        try {
            int i3 = vwd.a;
            h(vwd.b(i, i2, pj0Var, null, yxe.b));
        } catch (Throwable th) {
            tud.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void z(int i, pj0 pj0Var, long j) {
        try {
            int i2 = vwd.a;
            try {
                this.h.A(vwd.b(i, 2, pj0Var, null, yxe.b), this.l, j);
            } catch (Throwable th) {
                tud.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            tud.i("BillingClient", "Unable to log.", th2);
        }
    }

    public dj0(yje yjeVar, Context context, nk nkVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = zod.a;
        this.c = "8.0.0";
        String w = w();
        this.d = w;
        this.g = context.getApplicationContext();
        wye x = hze.x();
        x.b();
        hze.v((hze) x.b);
        if (w != null) {
            x.b();
            hze.w((hze) x.b, w);
        }
        String packageName = this.g.getPackageName();
        x.b();
        hze.t((hze) x.b, packageName);
        x.b();
        hze.q((hze) x.b, nextLong);
        x.b();
        hze.u((hze) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        hze.n((hze) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            hze.o((hze) x.b, i2);
        } catch (Throwable th) {
            tud.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new vec(this.g, (hze) x.a());
        tud.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new oj0(this.g, null, this.h);
        this.x = yjeVar;
        this.g.getPackageName();
    }
}
