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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class nk0 {
    public final Long A;
    public final ykf B;
    public final String c;
    public final String d;
    public volatile xk0 f;
    public final Context g;
    public final m7b h;
    public volatile rif i;
    public volatile fnf j;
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
    public final vt7 x;
    public final boolean y;
    public ExecutorService z;
    public final Object a = new Object();
    public volatile byte b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int l = 0;

    public nk0(vt7 vt7Var, Context context, vk0 vk0Var, ml mlVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = mlf.a;
        this.c = "8.0.0";
        String v = v();
        this.d = v;
        this.g = context.getApplicationContext();
        fvg x = qvg.x();
        x.b();
        qvg.v((qvg) x.b);
        if (v != null) {
            x.b();
            qvg.w((qvg) x.b, v);
        }
        String packageName = this.g.getPackageName();
        x.b();
        qvg.t((qvg) x.b, packageName);
        x.b();
        qvg.q((qvg) x.b, nextLong);
        x.b();
        qvg.u((qvg) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        qvg.n((qvg) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            qvg.o((qvg) x.b, i2);
        } catch (Throwable th) {
            grf.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new m7b(this.g, (qvg) x.a());
        if (vk0Var == null) {
            grf.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new xk0(this.g, vk0Var, this.h);
        this.x = vt7Var;
        this.y = false;
        this.g.getPackageName();
    }

    public static Future f(Callable callable, long j, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future submit = executorService.submit(callable);
            handler.postDelayed(new y15((Object) submit, (Object) runnable, (byte) 17), (long) (j * 0.95d));
            return submit;
        } catch (Exception e) {
            grf.i("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    public static void p(nk0 nk0Var, int i) {
        if (i != 0) {
            nk0Var.k(0);
            return;
        }
        synchronized (nk0Var.a) {
            if (nk0Var.b == 3) {
                return;
            }
            nk0Var.k(2);
            xk0 xk0Var = nk0Var.f != null ? nk0Var.f : null;
            if (xk0Var != null) {
                boolean z = nk0Var.u;
                IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                xk0Var.b = z;
                klh klhVar = (klh) xk0Var.f;
                Context context = (Context) xk0Var.a;
                klhVar.a(context, intentFilter2);
                boolean z2 = xk0Var.b;
                klh klhVar2 = (klh) xk0Var.e;
                if (z2) {
                    klhVar2.b(context, intentFilter);
                } else {
                    klhVar2.a(context, intentFilter);
                }
            }
        }
    }

    public static /* bridge */ /* synthetic */ boolean q(nk0 nk0Var) {
        boolean z;
        synchronized (nk0Var.a) {
            z = nk0Var.b == 1;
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

    public final void A(int i, yk0 yk0Var, long j, boolean z) {
        try {
            int i2 = itf.a;
            try {
                this.h.L(itf.b(i, 2, yk0Var, null, iug.b), this.l, j, z);
            } catch (Throwable th) {
                grf.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            grf.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void B(int i, yk0 yk0Var, String str, long j, boolean z) {
        try {
            int i2 = itf.a;
            try {
                this.h.L(itf.b(i, 2, yk0Var, str, iug.b), this.l, j, z);
            } catch (Throwable th) {
                grf.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            grf.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void C(yk0 yk0Var) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new dwf((Object) this, (Object) yk0Var, (byte) 14));
    }

    public void a(cy2 cy2Var, dy2 dy2Var) {
        if (f(new fff(this, dy2Var, cy2Var, (byte) 1), 30000L, new dwf(this, dy2Var, cy2Var), r(), e()) == null) {
            yk0 u = u();
            x(25, 4, u);
            dy2Var.e(u);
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
    public yk0 b(Activity activity, final xk0 xk0Var) {
        String str;
        long j;
        String str2;
        yk0 yk0Var;
        u49 u49Var;
        yk0 yk0Var2;
        HashSet hashSet;
        yk0 a;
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
        if (this.f == null || ((vk0) this.f.c) == null) {
            yk0 yk0Var3 = auf.o;
            y(12, yk0Var3, nextLong);
            return yk0Var3;
        }
        try {
            grf.g("BillingClient", "Already connected or not opted into auto reconnection.");
            yk0 yk0Var4 = auf.g;
            TimeUnit.MILLISECONDS.getClass();
            int i3 = yk0Var4.a;
            if (i3 == 0) {
                grf.g("BillingClient", "Reconnection succeeded with result: " + i3);
            } else {
                grf.h("BillingClient", "Reconnection failed with result: " + i3);
            }
        } catch (Exception e) {
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            grf.i("BillingClient", "Error during reconnection attempt: ", e);
        }
        if (!o()) {
            yk0 yk0Var5 = auf.h;
            y(2, yk0Var5, nextLong);
            C(yk0Var5);
            return yk0Var5;
        }
        synchronized (this.a) {
            if (this.j != null) {
                this.j.getClass();
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll((ArrayList) xk0Var.f);
        npf npfVar = (npf) xk0Var.e;
        Iterator it = arrayList.iterator();
        if ((it.hasNext() ? it.next() : null) != null) {
            mvd.f();
            return null;
        }
        bpf bpfVar = (bpf) npfVar.iterator();
        wk0 wk0Var = (wk0) (bpfVar.hasNext() ? bpfVar.next() : null);
        x49 x49Var = wk0Var.a;
        String str5 = x49Var.c;
        String str6 = x49Var.d;
        if (str6.equals("subs") && !this.k) {
            grf.h("BillingClient", "Current client doesn't support subscriptions.");
            yk0 yk0Var6 = auf.j;
            A(9, yk0Var6, nextLong, false);
            C(yk0Var6);
            return yk0Var6;
        }
        if (((String) xk0Var.a) == null && ((String) xk0Var.c) == null) {
            wpf wpfVar = (wpf) xk0Var.d;
            wpfVar.getClass();
            if (wpfVar.a == 0 && !xk0Var.b) {
                npf npfVar2 = (npf) xk0Var.e;
                if (npfVar2 != null) {
                    int size = npfVar2.size();
                    for (int i4 = 0; i4 < size; i4++) {
                    }
                }
                if (arrayList.size() <= 1 && !this.q) {
                    grf.h("BillingClient", "Current client doesn't support multi-item purchases.");
                    yk0 yk0Var7 = auf.k;
                    A(19, yk0Var7, nextLong, false);
                    C(yk0Var7);
                    return yk0Var7;
                }
                if (npfVar.isEmpty() && !this.r) {
                    grf.h("BillingClient", "Current client doesn't support purchases with ProductDetails.");
                    yk0 yk0Var8 = auf.m;
                    A(20, yk0Var8, nextLong, false);
                    C(yk0Var8);
                    return yk0Var8;
                }
                if (((npf) xk0Var.e).isEmpty()) {
                    wk0 wk0Var2 = (wk0) ((npf) xk0Var.e).get(0);
                    int i5 = 1;
                    while (i5 < ((npf) xk0Var.e).size()) {
                        wk0 wk0Var3 = (wk0) ((npf) xk0Var.e).get(i5);
                        str = str5;
                        if (wk0Var3.a.d.equals(wk0Var2.a.d) || wk0Var3.a.d.equals("play_pass_subs")) {
                            i5++;
                            str5 = str;
                        } else {
                            a = auf.a(5, "All products should have same ProductType.");
                        }
                    }
                    str = str5;
                    x49 x49Var2 = wk0Var2.a;
                    String optString = x49Var2.b.optString("packageName");
                    HashMap hashMap = new HashMap();
                    HashSet hashSet2 = new HashSet();
                    j = nextLong;
                    npf npfVar3 = (npf) xk0Var.e;
                    int size2 = npfVar3.size();
                    str2 = str6;
                    int i6 = 0;
                    while (true) {
                        if (i6 < size2) {
                            npf npfVar4 = npfVar3;
                            wk0 wk0Var4 = (wk0) npfVar3.get(i6);
                            int i7 = size2;
                            x49 x49Var3 = wk0Var4.a;
                            int i8 = i6;
                            ArrayList arrayList2 = x49Var3.h;
                            String str7 = x49Var3.c;
                            if (arrayList2 != null) {
                                hashSet = hashSet2;
                                if (wk0Var4.b == null) {
                                    yk0Var = auf.a(5, "offerToken is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: " + str7);
                                    break;
                                }
                            } else {
                                hashSet = hashSet2;
                            }
                            if (hashMap.containsKey(str7)) {
                                yk0Var = auf.a(5, "ProductId can not be duplicated. Invalid product id: " + x49Var3.c + ".");
                                break;
                            }
                            hashMap.put(x49Var3.c, wk0Var4);
                            if (!x49Var2.d.equals("play_pass_subs") && !x49Var3.d.equals("play_pass_subs") && !optString.equals(x49Var3.b.optString("packageName"))) {
                                yk0Var = auf.a(5, "All products must have the same package name.");
                                break;
                            }
                            i6 = i8 + 1;
                            size2 = i7;
                            npfVar3 = npfVar4;
                            hashSet2 = hashSet;
                        } else {
                            Iterator it2 = hashSet2.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    String str8 = (String) it2.next();
                                    if (hashMap.containsKey(str8)) {
                                        yk0Var = auf.a(5, "OldProductId must not be one of the products to be purchased. Invalid old product id: " + str8 + ".");
                                        break;
                                    }
                                } else {
                                    ArrayList arrayList3 = x49Var2.i;
                                    String str9 = wk0Var2.b;
                                    if (str9 != null && arrayList3 != null) {
                                        int size3 = arrayList3.size();
                                        int i9 = 0;
                                        while (true) {
                                            if (i9 >= size3) {
                                                u49Var = null;
                                                break;
                                            }
                                            Object obj2 = arrayList3.get(i9);
                                            i9++;
                                            u49Var = (u49) obj2;
                                            if (str9.equals(u49Var.d)) {
                                                break;
                                            }
                                        }
                                        if (u49Var != null && u49Var.g != null) {
                                            yk0Var = auf.a(5, "Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay.");
                                        }
                                    }
                                    yk0Var = auf.g;
                                }
                            }
                        }
                    }
                    yk0Var2 = yk0Var;
                    if (yk0Var2 != auf.g) {
                        A(q28.s1, yk0Var2, j, false);
                        C(yk0Var2);
                        return yk0Var2;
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
                        int i10 = grf.a;
                        z = false;
                        final ?? bundle = new Bundle();
                        grf.b(bundle, str10, str11, longValue);
                        bundle.putLong("billingClientTransactionId", j5);
                        byte b2 = ((wpf) xk0Var.d).a;
                        if (b2 != 0) {
                            bundle.putInt("prorationMode", b2);
                        }
                        if (!TextUtils.isEmpty((String) xk0Var.a)) {
                            bundle.putString("accountId", (String) xk0Var.a);
                        }
                        if (!TextUtils.isEmpty((String) xk0Var.c)) {
                            bundle.putString("obfuscatedProfileId", (String) xk0Var.c);
                        }
                        if (!TextUtils.isEmpty((String) ((wpf) xk0Var.d).b)) {
                            bundle.putString("oldSkuPurchaseToken", (String) ((wpf) xk0Var.d).b);
                        }
                        ((wpf) xk0Var.d).getClass();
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
                        bpf listIterator = ((npf) xk0Var.e).listIterator(0);
                        while (listIterator.hasNext()) {
                        }
                        if (!arrayList4.isEmpty()) {
                            xzf n = e0g.n();
                            n.b();
                            e0g.o((e0g) n.b, arrayList4);
                            bundle.putByteArray("subscriptionProductReplacementParamsList", ((e0g) n.a()).a());
                        }
                        if (arrayList.isEmpty()) {
                            ArrayList arrayList5 = new ArrayList(npfVar.size() - 1);
                            ArrayList arrayList6 = new ArrayList(npfVar.size() - 1);
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = new ArrayList();
                            int i11 = 0;
                            while (i11 < npfVar.size()) {
                                wk0 wk0Var5 = (wk0) npfVar.get(i11);
                                x49 x49Var4 = wk0Var5.a;
                                long j6 = j5;
                                if (!x49Var4.f.isEmpty()) {
                                    arrayList7.add(x49Var4.f);
                                }
                                arrayList8.add(wk0Var5.b);
                                String str12 = x49Var4.g;
                                ArrayList arrayList11 = x49Var4.i;
                                if (arrayList11 != null && !arrayList11.isEmpty()) {
                                    ArrayList arrayList12 = x49Var4.i;
                                    int size4 = arrayList12.size();
                                    int i12 = 0;
                                    while (i12 < size4) {
                                        Object obj3 = arrayList12.get(i12);
                                        i12++;
                                        ArrayList arrayList13 = arrayList12;
                                        u49 u49Var2 = (u49) obj3;
                                        String str13 = str12;
                                        if (!TextUtils.isEmpty(u49Var2.f)) {
                                            str4 = u49Var2.f;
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
                                    arrayList5.add(((wk0) npfVar.get(i11)).a.c);
                                    arrayList6.add(((wk0) npfVar.get(i11)).a.d);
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
                                throw cz6.k(it3);
                            }
                            if (!arrayList14.isEmpty()) {
                                bundle.putStringArrayList("skuDetailsTokens", arrayList14);
                            }
                            if (arrayList.size() > 1) {
                                ArrayList arrayList15 = new ArrayList(arrayList.size() - 1);
                                ArrayList arrayList16 = new ArrayList(arrayList.size() - 1);
                                if (1 < arrayList.size()) {
                                    arrayList.get(1).getClass();
                                    mvd.f();
                                    return null;
                                }
                                bundle.putStringArrayList("additionalSkus", arrayList15);
                                bundle.putStringArrayList("additionalSkuTypes", arrayList16);
                            }
                            j2 = j5;
                        }
                        if (bundle.containsKey("SKU_OFFER_ID_TOKEN_LIST") && !this.o) {
                            yk0 yk0Var9 = auf.l;
                            A(21, yk0Var9, j2, false);
                            C(yk0Var9);
                            return yk0Var9;
                        }
                        if (TextUtils.isEmpty(wk0Var.a.b.optString("packageName"))) {
                            z4 = false;
                        } else {
                            bundle.putString("skuPackageName", wk0Var.a.b.optString("packageName"));
                            z4 = true;
                        }
                        Intent intent = activity.getIntent();
                        if (intent == null) {
                            grf.h("BillingClient", "Activity's intent is null.");
                        } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                            String stringExtra = intent.getStringExtra("PROXY_PACKAGE");
                            bundle.putString("proxyPackage", stringExtra);
                            try {
                                bundle.putString("proxyPackageVersion", this.g.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                            } catch (PackageManager.NameNotFoundException unused) {
                                bundle.putString("proxyPackageVersion", "package not found");
                            }
                        }
                        final int i13 = (!this.r || npfVar.isEmpty()) ? (this.p && z4) ? 15 : this.n ? 9 : 6 : 17;
                        final String str14 = str;
                        final ?? r4 = str2;
                        f = f(new Callable(i13, str14, r4, xk0Var, bundle) { // from class: frh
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
                                rif rifVar;
                                nk0 nk0Var = nk0.this;
                                byte b3 = this.b;
                                String str15 = this.c;
                                String str16 = this.d;
                                Bundle bundle2 = this.e;
                                try {
                                    synchronized (nk0Var.a) {
                                        rifVar = nk0Var.i;
                                    }
                                    if (rifVar == null) {
                                        return grf.c(q28.r1, auf.h);
                                    }
                                    return ((gif) rifVar).b0(b3, nk0Var.g.getPackageName(), str15, str16, bundle2);
                                } catch (DeadObjectException e2) {
                                    yk0 yk0Var10 = auf.h;
                                    String a2 = itf.a(e2);
                                    c = grf.c(5, yk0Var10);
                                    if (a2 != null) {
                                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                                    }
                                    return c;
                                } catch (Exception e3) {
                                    yk0 yk0Var11 = auf.f;
                                    String a3 = itf.a(e3);
                                    c = grf.c(5, yk0Var11);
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
                        f = f(new fff(this, str, r42, (byte) 7), 5000L, null, this.e, e());
                        j3 = r42;
                    }
                    try {
                        if (f == null) {
                            try {
                                yk0 yk0Var10 = auf.b;
                                A(25, yk0Var10, j2, z);
                                C(yk0Var10);
                                return yk0Var10;
                            } catch (CancellationException e2) {
                                e = e2;
                                z5 = z;
                                j3 = j2;
                                grf.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                                yk0 yk0Var11 = auf.i;
                                B(4, yk0Var11, itf.a(e), j3, z5);
                                C(yk0Var11);
                                return yk0Var11;
                            } catch (TimeoutException e3) {
                                e = e3;
                                z5 = z;
                                j3 = j2;
                                grf.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                                yk0 yk0Var112 = auf.i;
                                B(4, yk0Var112, itf.a(e), j3, z5);
                                C(yk0Var112);
                                return yk0Var112;
                            } catch (Exception e4) {
                                e = e4;
                                z5 = z;
                                j3 = j2;
                                grf.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                                yk0 yk0Var12 = auf.h;
                                B(5, yk0Var12, itf.a(e), j3, z5);
                                C(yk0Var12);
                                return yk0Var12;
                            }
                        }
                        z5 = z;
                        j3 = j2;
                        Bundle bundle2 = (Bundle) f.get(5000L, TimeUnit.MILLISECONDS);
                        int a2 = grf.a("BillingClient", bundle2);
                        String f2 = grf.f("BillingClient", bundle2);
                        if (a2 == 0) {
                            Intent intent2 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
                            intent2.putExtra("BUY_INTENT", (PendingIntent) bundle2.getParcelable("BUY_INTENT"));
                            intent2.putExtra("billingClientTransactionId", j3);
                            intent2.putExtra("wasServiceAutoReconnected", z5);
                            activity.startActivity(intent2);
                            return auf.g;
                        }
                        grf.h("BillingClient", "Unable to buy item, Error response code: " + a2);
                        yk0 a3 = auf.a(a2, f2);
                        try {
                            if (bundle2 != null) {
                                try {
                                    obj = bundle2.get("LOG_REASON");
                                } catch (Throwable th) {
                                    grf.h("BillingClient", "Failed to get log reason from bundle: ".concat(String.valueOf(th.getMessage())));
                                }
                                if (obj != null) {
                                    if (obj instanceof Integer) {
                                        b = vsf.b(((Integer) obj).intValue());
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
                                                grf.h("BillingClient", "Failed to get additional log details from bundle: ".concat(String.valueOf(th2.getMessage())));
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
                                    grf.h("BillingClient", "Unexpected type for bundle log reason: " + obj.getClass().getName());
                                }
                            }
                            B(i2, a3, str3, j4, z2);
                            C(a3);
                            return a3;
                        } catch (CancellationException e5) {
                            e = e5;
                            j3 = j4;
                            z5 = z2;
                            grf.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                            yk0 yk0Var1122 = auf.i;
                            B(4, yk0Var1122, itf.a(e), j3, z5);
                            C(yk0Var1122);
                            return yk0Var1122;
                        } catch (TimeoutException e6) {
                            e = e6;
                            j3 = j4;
                            z5 = z2;
                            grf.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                            yk0 yk0Var11222 = auf.i;
                            B(4, yk0Var11222, itf.a(e), j3, z5);
                            C(yk0Var11222);
                            return yk0Var11222;
                        } catch (Exception e7) {
                            e = e7;
                            j3 = j4;
                            z5 = z2;
                            grf.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                            yk0 yk0Var122 = auf.h;
                            B(5, yk0Var122, itf.a(e), j3, z5);
                            C(yk0Var122);
                            return yk0Var122;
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
                        grf.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        yk0 yk0Var112222 = auf.i;
                        B(4, yk0Var112222, itf.a(e), j3, z5);
                        C(yk0Var112222);
                        return yk0Var112222;
                    } catch (TimeoutException e9) {
                        e = e9;
                        grf.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        yk0 yk0Var1122222 = auf.i;
                        B(4, yk0Var1122222, itf.a(e), j3, z5);
                        C(yk0Var1122222);
                        return yk0Var1122222;
                    } catch (Exception e10) {
                        e = e10;
                        grf.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                        yk0 yk0Var1222 = auf.h;
                        B(5, yk0Var1222, itf.a(e), j3, z5);
                        C(yk0Var1222);
                        return yk0Var1222;
                    }
                } else {
                    a = auf.g;
                    str = str5;
                }
                j = nextLong;
                yk0Var2 = a;
                str2 = str6;
                if (yk0Var2 != auf.g) {
                }
            }
        }
        if (!this.m) {
            grf.h("BillingClient", "Current client doesn't support extra params for buy intent.");
            yk0 yk0Var13 = auf.e;
            A(18, yk0Var13, nextLong, false);
            C(yk0Var13);
            return yk0Var13;
        }
        if (arrayList.size() <= 1) {
        }
        if (npfVar.isEmpty()) {
        }
        if (((npf) xk0Var.e).isEmpty()) {
        }
        j = nextLong;
        yk0Var2 = a;
        str2 = str6;
        if (yk0Var2 != auf.g) {
        }
    }

    public void c(zk8 zk8Var, tg0 tg0Var) {
        if (f(new fff(this, tg0Var, zk8Var, (byte) 2), 30000L, new y15((Object) this, (Object) tg0Var, (byte) 18), r(), e()) == null) {
            yk0 u = u();
            x(25, 7, u);
            bpf bpfVar = npf.b;
            ((uk0) tg0Var.b).b(u, wrf.e);
        }
    }

    public void d(vk0 vk0Var) {
        l(vk0Var);
    }

    public final synchronized ExecutorService e() {
        ExecutorService executorService;
        executorService = this.z;
        if (executorService == null) {
            executorService = Executors.newFixedThreadPool(grf.a, new r58(this));
            this.z = executorService;
        }
        return executorService;
    }

    public final void g(dy2 dy2Var, String str, yk0 yk0Var, int i, String str2, Exception exc) {
        grf.i("BillingClient", str2, exc);
        z(i, 4, yk0Var, itf.a(exc));
        dy2Var.e(yk0Var);
    }

    public final void h(krg krgVar) {
        try {
            m7b m7bVar = this.h;
            int i = this.l;
            m7bVar.getClass();
            try {
                fvg fvgVar = (fvg) ((qvg) m7bVar.b).g();
                fvgVar.b();
                qvg.p((qvg) fvgVar.b, i);
                m7bVar.b = (qvg) fvgVar.a();
                m7bVar.I(krgVar);
            } catch (Throwable th) {
                grf.i("BillingLogger", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            grf.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void i(ksg ksgVar) {
        try {
            m7b m7bVar = this.h;
            int i = this.l;
            m7bVar.getClass();
            try {
                fvg fvgVar = (fvg) ((qvg) m7bVar.b).g();
                fvgVar.b();
                qvg.p((qvg) fvgVar.b, i);
                qvg qvgVar = (qvg) fvgVar.a();
                m7bVar.b = qvgVar;
                try {
                    m7bVar.R(ksgVar, qvgVar);
                } catch (Throwable th) {
                    grf.i("BillingLogger", "Unable to log.", th);
                }
            } catch (Throwable th2) {
                grf.i("BillingLogger", "Unable to log.", th2);
            }
        } catch (Throwable th3) {
            grf.i("BillingClient", "Unable to log.", th3);
        }
    }

    public final void j(int i, yk0 yk0Var) {
        try {
            int i2 = itf.a;
            yqg yqgVar = (yqg) itf.b(i, 6, yk0Var, null, iug.b).g();
            a1h r = i1h.r();
            r.c(false);
            r.d();
            yqgVar.d(r);
            h((krg) yqgVar.a());
        } catch (Throwable th) {
            grf.i("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(int i) {
        synchronized (this.a) {
            if (this.b == 3) {
                return;
            }
            byte b = this.b;
            grf.g("BillingClient", "Setting clientState from " + (b != 0 ? b != 1 ? b != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED") + " to " + (i != 0 ? i != 1 ? i != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED"));
            this.b = i;
        }
    }

    public final void l(ok0 ok0Var) {
        int i;
        yk0 yk0Var;
        yk0 yk0Var2;
        synchronized (this.a) {
            if (o()) {
                yk0Var = t();
            } else {
                if (this.b == 1) {
                    grf.h("BillingClient", "Client is already in the process of connecting to billing service.");
                    yk0Var2 = auf.c;
                    j(37, yk0Var2);
                } else if (this.b == 3) {
                    grf.h("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                    yk0Var2 = auf.h;
                    j(38, yk0Var2);
                } else {
                    k(1);
                    m();
                    grf.g("BillingClient", "Starting in-app billing setup.");
                    this.j = new fnf(this, ok0Var);
                    rnf rnfVar = this.j.b;
                    rnfVar.c = 0L;
                    rnfVar.b = false;
                    rnfVar.a();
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
                                grf.h("BillingClient", "The device doesn't have valid Play Store.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                intent2.putExtra("playBillingLibraryVersion", this.c);
                                synchronized (this.a) {
                                    if (this.b == 2) {
                                        yk0Var = t();
                                    } else if (this.b != 1) {
                                        grf.h("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                        yk0Var2 = auf.h;
                                        j(q28.p1, yk0Var2);
                                    } else {
                                        fnf fnfVar = this.j;
                                        if (this.g.bindService(intent2, fnfVar, 1)) {
                                            grf.g("BillingClient", "Service was bonded successfully.");
                                            yk0Var = null;
                                        } else {
                                            grf.h("BillingClient", "Connection to Billing service is blocked.");
                                            i = 39;
                                        }
                                    }
                                }
                            }
                        } else {
                            grf.h("BillingClient", "The device doesn't have valid Play Store.");
                        }
                    }
                    k(0);
                    grf.g("BillingClient", "Billing service unavailable on device.");
                    yk0 yk0Var3 = auf.a;
                    j(i, yk0Var3);
                    yk0Var = yk0Var3;
                }
                yk0Var = yk0Var2;
            }
        }
        if (yk0Var != null) {
            ok0Var.a(yk0Var);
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
                        grf.i("BillingClient", "There was an exception while unbinding service!", th);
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
        ykf ykfVar = this.B;
        if (ykfVar == null) {
            j9f.i("ticker");
            return false;
        }
        long a = ykfVar.a();
        long j = 30000;
        int i = 1;
        long j2 = 30000;
        while (i <= 3) {
            try {
            } catch (Exception e) {
                if (e instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                grf.i("BillingClient", "Error during reconnection attempt: ", e);
            }
            if (Math.max(0L, j2) <= 0) {
                grf.h("BillingClient", "No time remaining for reconnection attempt.");
                return o();
            }
            grf.g("BillingClient", "Already connected or not opted into auto reconnection.");
            yk0 yk0Var = auf.g;
            timeUnit.getClass();
            int i2 = yk0Var.a;
            if (i2 == 0) {
                grf.g("BillingClient", "Reconnection succeeded with result: " + i2);
                return o();
            }
            grf.h("BillingClient", "Reconnection failed with result: " + i2);
            j2 = j - (((ykfVar.a() - a) + 0) / 1000000);
            long j3 = j;
            long pow = ((long) Math.pow(2.0d, i - 1)) * 1000;
            if (j2 < pow) {
                grf.h("BillingClient", "Reconnection failed due to timeout limit reached.");
                return o();
            }
            if (i < 3 && pow > 0) {
                try {
                    Thread.sleep(pow);
                    j2 = j3 - (((ykfVar.a() - a) + 0) / 1000000);
                } catch (InterruptedException e2) {
                    Thread.currentThread().interrupt();
                    grf.i("BillingClient", "Error sleeping during reconnection attempt: ", e2);
                }
            }
            i++;
            j = j3;
        }
        grf.h("BillingClient", "Max retries reached.");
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

    public final jr s(yk0 yk0Var, int i, String str, Exception exc) {
        grf.i("BillingClient", str, exc);
        z(i, 7, yk0Var, itf.a(exc));
        return new jr(yk0Var.a, yk0Var.c, new ArrayList(), new ArrayList());
    }

    public final yk0 t() {
        grf.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        srg s = ksg.s();
        s.b();
        ksg.r((ksg) s.b, 6);
        a1h r = i1h.r();
        r.b();
        i1h.q((i1h) r.b);
        r.c(false);
        r.d();
        s.b();
        ksg.q((ksg) s.b, (i1h) r.a());
        i((ksg) s.a());
        return auf.g;
    }

    public final yk0 u() {
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i = 0; i < 2; i++) {
                if (this.b == iArr[i]) {
                    return auf.h;
                }
            }
            return auf.f;
        }
    }

    public final m7b w(yk0 yk0Var, int i, String str, Exception exc) {
        z(i, 9, yk0Var, itf.a(exc));
        grf.i("BillingClient", str, exc);
        return new m7b(yk0Var, null, false, (byte) 21);
    }

    public final void x(int i, int i2, yk0 yk0Var) {
        try {
            int i3 = itf.a;
            h(itf.b(i, i2, yk0Var, null, iug.b));
        } catch (Throwable th) {
            grf.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void y(int i, yk0 yk0Var, long j) {
        try {
            int i2 = itf.a;
            try {
                this.h.J(itf.b(i, 2, yk0Var, null, iug.b), this.l, j);
            } catch (Throwable th) {
                grf.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            grf.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void z(int i, int i2, yk0 yk0Var, String str) {
        try {
            int i3 = itf.a;
            h(itf.b(i, i2, yk0Var, str, iug.b));
        } catch (Throwable th) {
            grf.i("BillingClient", "Unable to log.", th);
        }
    }

    public nk0(vt7 vt7Var, Context context, ml mlVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = mlf.a;
        this.c = "8.0.0";
        String v = v();
        this.d = v;
        this.g = context.getApplicationContext();
        fvg x = qvg.x();
        x.b();
        qvg.v((qvg) x.b);
        if (v != null) {
            x.b();
            qvg.w((qvg) x.b, v);
        }
        String packageName = this.g.getPackageName();
        x.b();
        qvg.t((qvg) x.b, packageName);
        x.b();
        qvg.q((qvg) x.b, nextLong);
        x.b();
        qvg.u((qvg) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        qvg.n((qvg) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            qvg.o((qvg) x.b, i2);
        } catch (Throwable th) {
            grf.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new m7b(this.g, (qvg) x.a());
        grf.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new xk0(this.g, null, this.h);
        this.x = vt7Var;
        this.g.getPackageName();
    }
}
