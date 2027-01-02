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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class nj0 {
    public final Long A;
    public final zng B;
    public final String c;
    public final String d;
    public volatile xj0 f;
    public final Context g;
    public final ubg h;
    public volatile qlg i;
    public volatile eqg j;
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
    public final qii x;
    public final boolean y;
    public ExecutorService z;
    public final Object a = new Object();
    public volatile byte b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int l = 0;

    public nj0(qii qiiVar, Context context, vj0 vj0Var, bl blVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = nog.a;
        this.c = "8.0.0";
        String v = v();
        this.d = v;
        this.g = context.getApplicationContext();
        cyh x = nyh.x();
        x.b();
        nyh.v((nyh) x.b);
        if (v != null) {
            x.b();
            nyh.w((nyh) x.b, v);
        }
        String packageName = this.g.getPackageName();
        x.b();
        nyh.t((nyh) x.b, packageName);
        x.b();
        nyh.q((nyh) x.b, nextLong);
        x.b();
        nyh.u((nyh) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        nyh.n((nyh) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            nyh.o((nyh) x.b, i2);
        } catch (Throwable th) {
            fug.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new ubg(this.g, (nyh) x.a());
        if (vj0Var == null) {
            fug.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new xj0(this.g, vj0Var, this.h);
        this.x = qiiVar;
        this.y = false;
        this.g.getPackageName();
    }

    public static Future f(Callable callable, long j, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future submit = executorService.submit(callable);
            handler.postDelayed(new qt4((Object) submit, (Object) runnable, (byte) 17), (long) (j * 0.95d));
            return submit;
        } catch (Exception e) {
            fug.i("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    public static void p(nj0 nj0Var, int i) {
        if (i != 0) {
            nj0Var.k(0);
            return;
        }
        synchronized (nj0Var.a) {
            if (nj0Var.b == 3) {
                return;
            }
            nj0Var.k(2);
            xj0 xj0Var = nj0Var.f != null ? nj0Var.f : null;
            if (xj0Var != null) {
                boolean z = nj0Var.u;
                IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                xj0Var.b = z;
                foi foiVar = (foi) xj0Var.f;
                Context context = (Context) xj0Var.a;
                foiVar.a(context, intentFilter2);
                boolean z2 = xj0Var.b;
                foi foiVar2 = (foi) xj0Var.e;
                if (z2) {
                    foiVar2.b(context, intentFilter);
                } else {
                    foiVar2.a(context, intentFilter);
                }
            }
        }
    }

    public static /* bridge */ /* synthetic */ boolean q(nj0 nj0Var) {
        boolean z;
        synchronized (nj0Var.a) {
            z = nj0Var.b == 1;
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

    public final void A(int i, yj0 yj0Var, long j, boolean z) {
        try {
            int i2 = gwg.a;
            try {
                this.h.k(gwg.b(i, 2, yj0Var, null, fxh.b), this.l, j, z);
            } catch (Throwable th) {
                fug.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            fug.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void B(int i, yj0 yj0Var, String str, long j, boolean z) {
        try {
            int i2 = gwg.a;
            try {
                this.h.k(gwg.b(i, 2, yj0Var, str, fxh.b), this.l, j, z);
            } catch (Throwable th) {
                fug.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            fug.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void C(yj0 yj0Var) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new azg((Object) this, (Object) yj0Var, (byte) 14));
    }

    public void a(at2 at2Var, bt2 bt2Var) {
        if (f(new fig(this, bt2Var, at2Var, (byte) 1), 30000L, new azg(this, bt2Var, at2Var), r(), e()) == null) {
            yj0 u = u();
            x(25, 4, u);
            bt2Var.b(u);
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
    public yj0 b(Activity activity, final xj0 xj0Var) {
        String str;
        long j;
        String str2;
        yj0 yj0Var;
        tq8 tq8Var;
        yj0 yj0Var2;
        HashSet hashSet;
        yj0 a;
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
        if (this.f == null || ((vj0) this.f.c) == null) {
            yj0 yj0Var3 = xwg.o;
            y(12, yj0Var3, nextLong);
            return yj0Var3;
        }
        try {
            fug.g("BillingClient", "Already connected or not opted into auto reconnection.");
            yj0 yj0Var4 = xwg.g;
            TimeUnit.MILLISECONDS.getClass();
            int i3 = yj0Var4.a;
            if (i3 == 0) {
                fug.g("BillingClient", "Reconnection succeeded with result: " + i3);
            } else {
                fug.h("BillingClient", "Reconnection failed with result: " + i3);
            }
        } catch (Exception e) {
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            fug.i("BillingClient", "Error during reconnection attempt: ", e);
        }
        if (!o()) {
            yj0 yj0Var5 = xwg.h;
            y(2, yj0Var5, nextLong);
            C(yj0Var5);
            return yj0Var5;
        }
        synchronized (this.a) {
            if (this.j != null) {
                this.j.getClass();
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll((ArrayList) xj0Var.f);
        msg msgVar = (msg) xj0Var.e;
        Iterator it = arrayList.iterator();
        if ((it.hasNext() ? it.next() : null) != null) {
            o7f.e();
            return null;
        }
        asg asgVar = (asg) msgVar.iterator();
        wj0 wj0Var = (wj0) (asgVar.hasNext() ? asgVar.next() : null);
        wq8 wq8Var = wj0Var.a;
        String str5 = wq8Var.c;
        String str6 = wq8Var.d;
        if (str6.equals("subs") && !this.k) {
            fug.h("BillingClient", "Current client doesn't support subscriptions.");
            yj0 yj0Var6 = xwg.j;
            A(9, yj0Var6, nextLong, false);
            C(yj0Var6);
            return yj0Var6;
        }
        if (((String) xj0Var.a) == null && ((String) xj0Var.c) == null) {
            vsg vsgVar = (vsg) xj0Var.d;
            vsgVar.getClass();
            if (vsgVar.a == 0 && !xj0Var.b) {
                msg msgVar2 = (msg) xj0Var.e;
                if (msgVar2 != null) {
                    int size = msgVar2.size();
                    for (int i4 = 0; i4 < size; i4++) {
                    }
                }
                if (arrayList.size() <= 1 && !this.q) {
                    fug.h("BillingClient", "Current client doesn't support multi-item purchases.");
                    yj0 yj0Var7 = xwg.k;
                    A(19, yj0Var7, nextLong, false);
                    C(yj0Var7);
                    return yj0Var7;
                }
                if (msgVar.isEmpty() && !this.r) {
                    fug.h("BillingClient", "Current client doesn't support purchases with ProductDetails.");
                    yj0 yj0Var8 = xwg.m;
                    A(20, yj0Var8, nextLong, false);
                    C(yj0Var8);
                    return yj0Var8;
                }
                if (((msg) xj0Var.e).isEmpty()) {
                    wj0 wj0Var2 = (wj0) ((msg) xj0Var.e).get(0);
                    int i5 = 1;
                    while (i5 < ((msg) xj0Var.e).size()) {
                        wj0 wj0Var3 = (wj0) ((msg) xj0Var.e).get(i5);
                        str = str5;
                        if (wj0Var3.a.d.equals(wj0Var2.a.d) || wj0Var3.a.d.equals("play_pass_subs")) {
                            i5++;
                            str5 = str;
                        } else {
                            a = xwg.a(5, "All products should have same ProductType.");
                        }
                    }
                    str = str5;
                    wq8 wq8Var2 = wj0Var2.a;
                    String optString = wq8Var2.b.optString("packageName");
                    HashMap hashMap = new HashMap();
                    HashSet hashSet2 = new HashSet();
                    j = nextLong;
                    msg msgVar3 = (msg) xj0Var.e;
                    int size2 = msgVar3.size();
                    str2 = str6;
                    int i6 = 0;
                    while (true) {
                        if (i6 < size2) {
                            msg msgVar4 = msgVar3;
                            wj0 wj0Var4 = (wj0) msgVar3.get(i6);
                            int i7 = size2;
                            wq8 wq8Var3 = wj0Var4.a;
                            int i8 = i6;
                            ArrayList arrayList2 = wq8Var3.h;
                            String str7 = wq8Var3.c;
                            if (arrayList2 != null) {
                                hashSet = hashSet2;
                                if (wj0Var4.b == null) {
                                    yj0Var = xwg.a(5, "offerToken is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: " + str7);
                                    break;
                                }
                            } else {
                                hashSet = hashSet2;
                            }
                            if (hashMap.containsKey(str7)) {
                                yj0Var = xwg.a(5, "ProductId can not be duplicated. Invalid product id: " + wq8Var3.c + ".");
                                break;
                            }
                            hashMap.put(wq8Var3.c, wj0Var4);
                            if (!wq8Var2.d.equals("play_pass_subs") && !wq8Var3.d.equals("play_pass_subs") && !optString.equals(wq8Var3.b.optString("packageName"))) {
                                yj0Var = xwg.a(5, "All products must have the same package name.");
                                break;
                            }
                            i6 = i8 + 1;
                            size2 = i7;
                            msgVar3 = msgVar4;
                            hashSet2 = hashSet;
                        } else {
                            Iterator it2 = hashSet2.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    String str8 = (String) it2.next();
                                    if (hashMap.containsKey(str8)) {
                                        yj0Var = xwg.a(5, "OldProductId must not be one of the products to be purchased. Invalid old product id: " + str8 + ".");
                                        break;
                                    }
                                } else {
                                    ArrayList arrayList3 = wq8Var2.i;
                                    String str9 = wj0Var2.b;
                                    if (str9 != null && arrayList3 != null) {
                                        int size3 = arrayList3.size();
                                        int i9 = 0;
                                        while (true) {
                                            if (i9 >= size3) {
                                                tq8Var = null;
                                                break;
                                            }
                                            Object obj2 = arrayList3.get(i9);
                                            i9++;
                                            tq8Var = (tq8) obj2;
                                            if (str9.equals(tq8Var.d)) {
                                                break;
                                            }
                                        }
                                        if (tq8Var != null && tq8Var.g != null) {
                                            yj0Var = xwg.a(5, "Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay.");
                                        }
                                    }
                                    yj0Var = xwg.g;
                                }
                            }
                        }
                    }
                    yj0Var2 = yj0Var;
                    if (yj0Var2 != xwg.g) {
                        A(jq7.s1, yj0Var2, j, false);
                        C(yj0Var2);
                        return yj0Var2;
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
                        int i10 = fug.a;
                        z = false;
                        final ?? bundle = new Bundle();
                        fug.b(bundle, str10, str11, longValue);
                        bundle.putLong("billingClientTransactionId", j5);
                        byte b2 = ((vsg) xj0Var.d).a;
                        if (b2 != 0) {
                            bundle.putInt("prorationMode", b2);
                        }
                        if (!TextUtils.isEmpty((String) xj0Var.a)) {
                            bundle.putString("accountId", (String) xj0Var.a);
                        }
                        if (!TextUtils.isEmpty((String) xj0Var.c)) {
                            bundle.putString("obfuscatedProfileId", (String) xj0Var.c);
                        }
                        if (!TextUtils.isEmpty((String) ((vsg) xj0Var.d).b)) {
                            bundle.putString("oldSkuPurchaseToken", (String) ((vsg) xj0Var.d).b);
                        }
                        ((vsg) xj0Var.d).getClass();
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
                        asg listIterator = ((msg) xj0Var.e).listIterator(0);
                        while (listIterator.hasNext()) {
                        }
                        if (!arrayList4.isEmpty()) {
                            v2h n = c3h.n();
                            n.b();
                            c3h.o((c3h) n.b, arrayList4);
                            bundle.putByteArray("subscriptionProductReplacementParamsList", ((c3h) n.a()).a());
                        }
                        if (arrayList.isEmpty()) {
                            ArrayList arrayList5 = new ArrayList(msgVar.size() - 1);
                            ArrayList arrayList6 = new ArrayList(msgVar.size() - 1);
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = new ArrayList();
                            int i11 = 0;
                            while (i11 < msgVar.size()) {
                                wj0 wj0Var5 = (wj0) msgVar.get(i11);
                                wq8 wq8Var4 = wj0Var5.a;
                                long j6 = j5;
                                if (!wq8Var4.f.isEmpty()) {
                                    arrayList7.add(wq8Var4.f);
                                }
                                arrayList8.add(wj0Var5.b);
                                String str12 = wq8Var4.g;
                                ArrayList arrayList11 = wq8Var4.i;
                                if (arrayList11 != null && !arrayList11.isEmpty()) {
                                    ArrayList arrayList12 = wq8Var4.i;
                                    int size4 = arrayList12.size();
                                    int i12 = 0;
                                    while (i12 < size4) {
                                        Object obj3 = arrayList12.get(i12);
                                        i12++;
                                        ArrayList arrayList13 = arrayList12;
                                        tq8 tq8Var2 = (tq8) obj3;
                                        String str13 = str12;
                                        if (!TextUtils.isEmpty(tq8Var2.f)) {
                                            str4 = tq8Var2.f;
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
                                    arrayList5.add(((wj0) msgVar.get(i11)).a.c);
                                    arrayList6.add(((wj0) msgVar.get(i11)).a.d);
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
                                throw tm6.m(it3);
                            }
                            if (!arrayList14.isEmpty()) {
                                bundle.putStringArrayList("skuDetailsTokens", arrayList14);
                            }
                            if (arrayList.size() > 1) {
                                ArrayList arrayList15 = new ArrayList(arrayList.size() - 1);
                                ArrayList arrayList16 = new ArrayList(arrayList.size() - 1);
                                if (1 < arrayList.size()) {
                                    arrayList.get(1).getClass();
                                    o7f.e();
                                    return null;
                                }
                                bundle.putStringArrayList("additionalSkus", arrayList15);
                                bundle.putStringArrayList("additionalSkuTypes", arrayList16);
                            }
                            j2 = j5;
                        }
                        if (bundle.containsKey("SKU_OFFER_ID_TOKEN_LIST") && !this.o) {
                            yj0 yj0Var9 = xwg.l;
                            A(21, yj0Var9, j2, false);
                            C(yj0Var9);
                            return yj0Var9;
                        }
                        if (TextUtils.isEmpty(wj0Var.a.b.optString("packageName"))) {
                            z4 = false;
                        } else {
                            bundle.putString("skuPackageName", wj0Var.a.b.optString("packageName"));
                            z4 = true;
                        }
                        Intent intent = activity.getIntent();
                        if (intent == null) {
                            fug.h("BillingClient", "Activity's intent is null.");
                        } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                            String stringExtra = intent.getStringExtra("PROXY_PACKAGE");
                            bundle.putString("proxyPackage", stringExtra);
                            try {
                                bundle.putString("proxyPackageVersion", this.g.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                            } catch (PackageManager.NameNotFoundException unused) {
                                bundle.putString("proxyPackageVersion", "package not found");
                            }
                        }
                        final int i13 = (!this.r || msgVar.isEmpty()) ? (this.p && z4) ? 15 : this.n ? 9 : 6 : 17;
                        final String str14 = str;
                        final ?? r4 = str2;
                        f = f(new Callable(i13, str14, r4, xj0Var, bundle) { // from class: zti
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
                                qlg qlgVar;
                                nj0 nj0Var = nj0.this;
                                byte b3 = this.b;
                                String str15 = this.c;
                                String str16 = this.d;
                                Bundle bundle2 = this.e;
                                try {
                                    synchronized (nj0Var.a) {
                                        qlgVar = nj0Var.i;
                                    }
                                    if (qlgVar == null) {
                                        return fug.c(jq7.r1, xwg.h);
                                    }
                                    return ((flg) qlgVar).b0(b3, nj0Var.g.getPackageName(), str15, str16, bundle2);
                                } catch (DeadObjectException e2) {
                                    yj0 yj0Var10 = xwg.h;
                                    String a2 = gwg.a(e2);
                                    c = fug.c(5, yj0Var10);
                                    if (a2 != null) {
                                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                                    }
                                    return c;
                                } catch (Exception e3) {
                                    yj0 yj0Var11 = xwg.f;
                                    String a3 = gwg.a(e3);
                                    c = fug.c(5, yj0Var11);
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
                        f = f(new fig(this, str, r42, (byte) 7), 5000L, null, this.e, e());
                        j3 = r42;
                    }
                    try {
                        if (f == null) {
                            try {
                                yj0 yj0Var10 = xwg.b;
                                A(25, yj0Var10, j2, z);
                                C(yj0Var10);
                                return yj0Var10;
                            } catch (CancellationException e2) {
                                e = e2;
                                z5 = z;
                                j3 = j2;
                                fug.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                                yj0 yj0Var11 = xwg.i;
                                B(4, yj0Var11, gwg.a(e), j3, z5);
                                C(yj0Var11);
                                return yj0Var11;
                            } catch (TimeoutException e3) {
                                e = e3;
                                z5 = z;
                                j3 = j2;
                                fug.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                                yj0 yj0Var112 = xwg.i;
                                B(4, yj0Var112, gwg.a(e), j3, z5);
                                C(yj0Var112);
                                return yj0Var112;
                            } catch (Exception e4) {
                                e = e4;
                                z5 = z;
                                j3 = j2;
                                fug.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                                yj0 yj0Var12 = xwg.h;
                                B(5, yj0Var12, gwg.a(e), j3, z5);
                                C(yj0Var12);
                                return yj0Var12;
                            }
                        }
                        z5 = z;
                        j3 = j2;
                        Bundle bundle2 = (Bundle) f.get(5000L, TimeUnit.MILLISECONDS);
                        int a2 = fug.a("BillingClient", bundle2);
                        String f2 = fug.f("BillingClient", bundle2);
                        if (a2 == 0) {
                            Intent intent2 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
                            intent2.putExtra("BUY_INTENT", (PendingIntent) bundle2.getParcelable("BUY_INTENT"));
                            intent2.putExtra("billingClientTransactionId", j3);
                            intent2.putExtra("wasServiceAutoReconnected", z5);
                            activity.startActivity(intent2);
                            return xwg.g;
                        }
                        fug.h("BillingClient", "Unable to buy item, Error response code: " + a2);
                        yj0 a3 = xwg.a(a2, f2);
                        try {
                            if (bundle2 != null) {
                                try {
                                    obj = bundle2.get("LOG_REASON");
                                } catch (Throwable th) {
                                    fug.h("BillingClient", "Failed to get log reason from bundle: ".concat(String.valueOf(th.getMessage())));
                                }
                                if (obj != null) {
                                    if (obj instanceof Integer) {
                                        b = zlg.b(((Integer) obj).intValue());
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
                                                fug.h("BillingClient", "Failed to get additional log details from bundle: ".concat(String.valueOf(th2.getMessage())));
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
                                    fug.h("BillingClient", "Unexpected type for bundle log reason: " + obj.getClass().getName());
                                }
                            }
                            B(i2, a3, str3, j4, z2);
                            C(a3);
                            return a3;
                        } catch (CancellationException e5) {
                            e = e5;
                            j3 = j4;
                            z5 = z2;
                            fug.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                            yj0 yj0Var1122 = xwg.i;
                            B(4, yj0Var1122, gwg.a(e), j3, z5);
                            C(yj0Var1122);
                            return yj0Var1122;
                        } catch (TimeoutException e6) {
                            e = e6;
                            j3 = j4;
                            z5 = z2;
                            fug.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                            yj0 yj0Var11222 = xwg.i;
                            B(4, yj0Var11222, gwg.a(e), j3, z5);
                            C(yj0Var11222);
                            return yj0Var11222;
                        } catch (Exception e7) {
                            e = e7;
                            j3 = j4;
                            z5 = z2;
                            fug.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                            yj0 yj0Var122 = xwg.h;
                            B(5, yj0Var122, gwg.a(e), j3, z5);
                            C(yj0Var122);
                            return yj0Var122;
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
                        fug.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        yj0 yj0Var112222 = xwg.i;
                        B(4, yj0Var112222, gwg.a(e), j3, z5);
                        C(yj0Var112222);
                        return yj0Var112222;
                    } catch (TimeoutException e9) {
                        e = e9;
                        fug.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        yj0 yj0Var1122222 = xwg.i;
                        B(4, yj0Var1122222, gwg.a(e), j3, z5);
                        C(yj0Var1122222);
                        return yj0Var1122222;
                    } catch (Exception e10) {
                        e = e10;
                        fug.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                        yj0 yj0Var1222 = xwg.h;
                        B(5, yj0Var1222, gwg.a(e), j3, z5);
                        C(yj0Var1222);
                        return yj0Var1222;
                    }
                } else {
                    a = xwg.g;
                    str = str5;
                }
                j = nextLong;
                yj0Var2 = a;
                str2 = str6;
                if (yj0Var2 != xwg.g) {
                }
            }
        }
        if (!this.m) {
            fug.h("BillingClient", "Current client doesn't support extra params for buy intent.");
            yj0 yj0Var13 = xwg.e;
            A(18, yj0Var13, nextLong, false);
            C(yj0Var13);
            return yj0Var13;
        }
        if (arrayList.size() <= 1) {
        }
        if (msgVar.isEmpty()) {
        }
        if (((msg) xj0Var.e).isEmpty()) {
        }
        j = nextLong;
        yj0Var2 = a;
        str2 = str6;
        if (yj0Var2 != xwg.g) {
        }
    }

    public void c(vm7 vm7Var, tf0 tf0Var) {
        if (f(new fig(this, tf0Var, vm7Var, (byte) 2), 30000L, new qt4((Object) this, (Object) tf0Var, (byte) 18), r(), e()) == null) {
            yj0 u = u();
            x(25, 7, u);
            asg asgVar = msg.b;
            ((uj0) tf0Var.b).d(u, vug.e);
        }
    }

    public void d(vj0 vj0Var) {
        l(vj0Var);
    }

    public final synchronized ExecutorService e() {
        ExecutorService executorService;
        executorService = this.z;
        if (executorService == null) {
            executorService = Executors.newFixedThreadPool(fug.a, new jt7(this));
            this.z = executorService;
        }
        return executorService;
    }

    public final void g(bt2 bt2Var, String str, yj0 yj0Var, int i, String str2, Exception exc) {
        fug.i("BillingClient", str2, exc);
        z(i, 4, yj0Var, gwg.a(exc));
        bt2Var.b(yj0Var);
    }

    public final void h(huh huhVar) {
        try {
            ubg ubgVar = this.h;
            int i = this.l;
            ubgVar.getClass();
            try {
                cyh cyhVar = (cyh) ((nyh) ubgVar.b).g();
                cyhVar.b();
                nyh.p((nyh) cyhVar.b, i);
                ubgVar.b = (nyh) cyhVar.a();
                ubgVar.h(huhVar);
            } catch (Throwable th) {
                fug.i("BillingLogger", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            fug.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void i(hvh hvhVar) {
        try {
            ubg ubgVar = this.h;
            int i = this.l;
            ubgVar.getClass();
            try {
                cyh cyhVar = (cyh) ((nyh) ubgVar.b).g();
                cyhVar.b();
                nyh.p((nyh) cyhVar.b, i);
                nyh nyhVar = (nyh) cyhVar.a();
                ubgVar.b = nyhVar;
                try {
                    ubgVar.q(hvhVar, nyhVar);
                } catch (Throwable th) {
                    fug.i("BillingLogger", "Unable to log.", th);
                }
            } catch (Throwable th2) {
                fug.i("BillingLogger", "Unable to log.", th2);
            }
        } catch (Throwable th3) {
            fug.i("BillingClient", "Unable to log.", th3);
        }
    }

    public final void j(int i, yj0 yj0Var) {
        try {
            int i2 = gwg.a;
            vth vthVar = (vth) gwg.b(i, 6, yj0Var, null, fxh.b).g();
            x3i r = f4i.r();
            r.c(false);
            r.d();
            vthVar.d(r);
            h((huh) vthVar.a());
        } catch (Throwable th) {
            fug.i("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(int i) {
        synchronized (this.a) {
            if (this.b == 3) {
                return;
            }
            byte b = this.b;
            fug.g("BillingClient", "Setting clientState from " + (b != 0 ? b != 1 ? b != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED") + " to " + (i != 0 ? i != 1 ? i != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED"));
            this.b = i;
        }
    }

    public final void l(oj0 oj0Var) {
        int i;
        yj0 yj0Var;
        yj0 yj0Var2;
        synchronized (this.a) {
            if (o()) {
                yj0Var = t();
            } else {
                if (this.b == 1) {
                    fug.h("BillingClient", "Client is already in the process of connecting to billing service.");
                    yj0Var2 = xwg.c;
                    j(37, yj0Var2);
                } else if (this.b == 3) {
                    fug.h("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                    yj0Var2 = xwg.h;
                    j(38, yj0Var2);
                } else {
                    k(1);
                    m();
                    fug.g("BillingClient", "Starting in-app billing setup.");
                    this.j = new eqg(this, oj0Var);
                    qqg qqgVar = this.j.b;
                    qqgVar.c = 0L;
                    qqgVar.b = false;
                    qqgVar.a();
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
                                fug.h("BillingClient", "The device doesn't have valid Play Store.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                intent2.putExtra("playBillingLibraryVersion", this.c);
                                synchronized (this.a) {
                                    if (this.b == 2) {
                                        yj0Var = t();
                                    } else if (this.b != 1) {
                                        fug.h("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                        yj0Var2 = xwg.h;
                                        j(jq7.p1, yj0Var2);
                                    } else {
                                        eqg eqgVar = this.j;
                                        if (this.g.bindService(intent2, eqgVar, 1)) {
                                            fug.g("BillingClient", "Service was bonded successfully.");
                                            yj0Var = null;
                                        } else {
                                            fug.h("BillingClient", "Connection to Billing service is blocked.");
                                            i = 39;
                                        }
                                    }
                                }
                            }
                        } else {
                            fug.h("BillingClient", "The device doesn't have valid Play Store.");
                        }
                    }
                    k(0);
                    fug.g("BillingClient", "Billing service unavailable on device.");
                    yj0 yj0Var3 = xwg.a;
                    j(i, yj0Var3);
                    yj0Var = yj0Var3;
                }
                yj0Var = yj0Var2;
            }
        }
        if (yj0Var != null) {
            oj0Var.a(yj0Var);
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
                        fug.i("BillingClient", "There was an exception while unbinding service!", th);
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
        zng zngVar = this.B;
        if (zngVar == null) {
            tag.j("ticker");
            return false;
        }
        long a = zngVar.a();
        long j = 30000;
        int i = 1;
        long j2 = 30000;
        while (i <= 3) {
            try {
            } catch (Exception e) {
                if (e instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                fug.i("BillingClient", "Error during reconnection attempt: ", e);
            }
            if (Math.max(0L, j2) <= 0) {
                fug.h("BillingClient", "No time remaining for reconnection attempt.");
                return o();
            }
            fug.g("BillingClient", "Already connected or not opted into auto reconnection.");
            yj0 yj0Var = xwg.g;
            timeUnit.getClass();
            int i2 = yj0Var.a;
            if (i2 == 0) {
                fug.g("BillingClient", "Reconnection succeeded with result: " + i2);
                return o();
            }
            fug.h("BillingClient", "Reconnection failed with result: " + i2);
            j2 = j - (((zngVar.a() - a) + 0) / 1000000);
            long j3 = j;
            long pow = ((long) Math.pow(2.0d, i - 1)) * 1000;
            if (j2 < pow) {
                fug.h("BillingClient", "Reconnection failed due to timeout limit reached.");
                return o();
            }
            if (i < 3 && pow > 0) {
                try {
                    Thread.sleep(pow);
                    j2 = j3 - (((zngVar.a() - a) + 0) / 1000000);
                } catch (InterruptedException e2) {
                    Thread.currentThread().interrupt();
                    fug.i("BillingClient", "Error sleeping during reconnection attempt: ", e2);
                }
            }
            i++;
            j = j3;
        }
        fug.h("BillingClient", "Max retries reached.");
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

    public final yq s(yj0 yj0Var, int i, String str, Exception exc) {
        fug.i("BillingClient", str, exc);
        z(i, 7, yj0Var, gwg.a(exc));
        return new yq(yj0Var.a, yj0Var.c, new ArrayList(), new ArrayList());
    }

    public final yj0 t() {
        fug.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        puh s = hvh.s();
        s.b();
        hvh.r((hvh) s.b, 6);
        x3i r = f4i.r();
        r.b();
        f4i.q((f4i) r.b);
        r.c(false);
        r.d();
        s.b();
        hvh.q((hvh) s.b, (f4i) r.a());
        i((hvh) s.a());
        return xwg.g;
    }

    public final yj0 u() {
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i = 0; i < 2; i++) {
                if (this.b == iArr[i]) {
                    return xwg.h;
                }
            }
            return xwg.f;
        }
    }

    public final ubg w(yj0 yj0Var, int i, String str, Exception exc) {
        z(i, 9, yj0Var, gwg.a(exc));
        fug.i("BillingClient", str, exc);
        return new ubg(yj0Var, null, (byte) 11);
    }

    public final void x(int i, int i2, yj0 yj0Var) {
        try {
            int i3 = gwg.a;
            h(gwg.b(i, i2, yj0Var, null, fxh.b));
        } catch (Throwable th) {
            fug.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void y(int i, yj0 yj0Var, long j) {
        try {
            int i2 = gwg.a;
            try {
                this.h.i(gwg.b(i, 2, yj0Var, null, fxh.b), this.l, j);
            } catch (Throwable th) {
                fug.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            fug.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void z(int i, int i2, yj0 yj0Var, String str) {
        try {
            int i3 = gwg.a;
            h(gwg.b(i, i2, yj0Var, str, fxh.b));
        } catch (Throwable th) {
            fug.i("BillingClient", "Unable to log.", th);
        }
    }

    public nj0(qii qiiVar, Context context, bl blVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = nog.a;
        this.c = "8.0.0";
        String v = v();
        this.d = v;
        this.g = context.getApplicationContext();
        cyh x = nyh.x();
        x.b();
        nyh.v((nyh) x.b);
        if (v != null) {
            x.b();
            nyh.w((nyh) x.b, v);
        }
        String packageName = this.g.getPackageName();
        x.b();
        nyh.t((nyh) x.b, packageName);
        x.b();
        nyh.q((nyh) x.b, nextLong);
        x.b();
        nyh.u((nyh) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        nyh.n((nyh) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            nyh.o((nyh) x.b, i2);
        } catch (Throwable th) {
            fug.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new ubg(this.g, (nyh) x.a());
        fug.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new xj0(this.g, null, this.h);
        this.x = qiiVar;
        this.g.getPackageName();
    }
}
