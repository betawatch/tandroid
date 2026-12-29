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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class uj0 {
    public final Long A;
    public final pgg B;
    public final String c;
    public final String d;
    public volatile ek0 f;
    public final Context g;
    public final uk9 h;
    public volatile heg i;
    public volatile uig j;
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
    public final d8i x;
    public final boolean y;
    public ExecutorService z;
    public final Object a = new Object();
    public volatile byte b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int l = 0;

    public uj0(d8i d8iVar, Context context, ck0 ck0Var, zk zkVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = dhg.a;
        this.c = "8.0.0";
        String v = v();
        this.d = v;
        this.g = context.getApplicationContext();
        vqh x = grh.x();
        x.b();
        grh.v((grh) x.b);
        if (v != null) {
            x.b();
            grh.w((grh) x.b, v);
        }
        String packageName = this.g.getPackageName();
        x.b();
        grh.t((grh) x.b, packageName);
        x.b();
        grh.q((grh) x.b, nextLong);
        x.b();
        grh.u((grh) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        grh.n((grh) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            grh.o((grh) x.b, i2);
        } catch (Throwable th) {
            xmg.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new uk9(this.g, (grh) x.a());
        if (ck0Var == null) {
            xmg.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new ek0(this.g, ck0Var, this.h);
        this.x = d8iVar;
        this.y = false;
        this.g.getPackageName();
    }

    public static Future f(Callable callable, long j, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future submit = executorService.submit(callable);
            handler.postDelayed(new ay4((Object) submit, (Object) runnable, (byte) 17), (long) (j * 0.95d));
            return submit;
        } catch (Exception e) {
            xmg.i("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    public static void p(uj0 uj0Var, int i) {
        if (i != 0) {
            uj0Var.k(0);
            return;
        }
        synchronized (uj0Var.a) {
            if (uj0Var.b == 3) {
                return;
            }
            uj0Var.k(2);
            ek0 ek0Var = uj0Var.f != null ? uj0Var.f : null;
            if (ek0Var != null) {
                boolean z = uj0Var.u;
                IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                ek0Var.b = z;
                bhi bhiVar = (bhi) ek0Var.f;
                Context context = (Context) ek0Var.a;
                bhiVar.a(context, intentFilter2);
                boolean z2 = ek0Var.b;
                bhi bhiVar2 = (bhi) ek0Var.e;
                if (z2) {
                    bhiVar2.b(context, intentFilter);
                } else {
                    bhiVar2.a(context, intentFilter);
                }
            }
        }
    }

    public static /* bridge */ /* synthetic */ boolean q(uj0 uj0Var) {
        boolean z;
        synchronized (uj0Var.a) {
            z = uj0Var.b == 1;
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

    public final void A(int i, fk0 fk0Var, long j, boolean z) {
        try {
            int i2 = yog.a;
            try {
                this.h.l1(yog.b(i, 2, fk0Var, null, yph.b), this.l, j, z);
            } catch (Throwable th) {
                xmg.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            xmg.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void B(int i, fk0 fk0Var, String str, long j, boolean z) {
        try {
            int i2 = yog.a;
            try {
                this.h.l1(yog.b(i, 2, fk0Var, str, yph.b), this.l, j, z);
            } catch (Throwable th) {
                xmg.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            xmg.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void C(fk0 fk0Var) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new trg((Object) this, (Object) fk0Var, (byte) 14));
    }

    public void a(mv2 mv2Var, nv2 nv2Var) {
        if (f(new vag(this, nv2Var, mv2Var, (byte) 1), 30000L, new trg(this, nv2Var, mv2Var), r(), e()) == null) {
            fk0 u = u();
            x(25, 4, u);
            nv2Var.b(u);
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
    public fk0 b(Activity activity, final ek0 ek0Var) {
        String str;
        long j;
        String str2;
        fk0 fk0Var;
        wy8 wy8Var;
        fk0 fk0Var2;
        HashSet hashSet;
        fk0 a;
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
        if (this.f == null || ((ck0) this.f.c) == null) {
            fk0 fk0Var3 = qpg.o;
            y(12, fk0Var3, nextLong);
            return fk0Var3;
        }
        try {
            xmg.g("BillingClient", "Already connected or not opted into auto reconnection.");
            fk0 fk0Var4 = qpg.g;
            TimeUnit.MILLISECONDS.getClass();
            int i3 = fk0Var4.a;
            if (i3 == 0) {
                xmg.g("BillingClient", "Reconnection succeeded with result: " + i3);
            } else {
                xmg.h("BillingClient", "Reconnection failed with result: " + i3);
            }
        } catch (Exception e) {
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            xmg.i("BillingClient", "Error during reconnection attempt: ", e);
        }
        if (!o()) {
            fk0 fk0Var5 = qpg.h;
            y(2, fk0Var5, nextLong);
            C(fk0Var5);
            return fk0Var5;
        }
        synchronized (this.a) {
            if (this.j != null) {
                this.j.getClass();
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll((ArrayList) ek0Var.f);
        elg elgVar = (elg) ek0Var.e;
        Iterator it = arrayList.iterator();
        if ((it.hasNext() ? it.next() : null) != null) {
            cze.e();
            return null;
        }
        rkg rkgVar = (rkg) elgVar.iterator();
        dk0 dk0Var = (dk0) (rkgVar.hasNext() ? rkgVar.next() : null);
        zy8 zy8Var = dk0Var.a;
        String str5 = zy8Var.c;
        String str6 = zy8Var.d;
        if (str6.equals("subs") && !this.k) {
            xmg.h("BillingClient", "Current client doesn't support subscriptions.");
            fk0 fk0Var6 = qpg.j;
            A(9, fk0Var6, nextLong, false);
            C(fk0Var6);
            return fk0Var6;
        }
        if (((String) ek0Var.a) == null && ((String) ek0Var.c) == null) {
            nlg nlgVar = (nlg) ek0Var.d;
            nlgVar.getClass();
            if (nlgVar.a == 0 && !ek0Var.b) {
                elg elgVar2 = (elg) ek0Var.e;
                if (elgVar2 != null) {
                    int size = elgVar2.size();
                    for (int i4 = 0; i4 < size; i4++) {
                    }
                }
                if (arrayList.size() <= 1 && !this.q) {
                    xmg.h("BillingClient", "Current client doesn't support multi-item purchases.");
                    fk0 fk0Var7 = qpg.k;
                    A(19, fk0Var7, nextLong, false);
                    C(fk0Var7);
                    return fk0Var7;
                }
                if (elgVar.isEmpty() && !this.r) {
                    xmg.h("BillingClient", "Current client doesn't support purchases with ProductDetails.");
                    fk0 fk0Var8 = qpg.m;
                    A(20, fk0Var8, nextLong, false);
                    C(fk0Var8);
                    return fk0Var8;
                }
                if (((elg) ek0Var.e).isEmpty()) {
                    dk0 dk0Var2 = (dk0) ((elg) ek0Var.e).get(0);
                    int i5 = 1;
                    while (i5 < ((elg) ek0Var.e).size()) {
                        dk0 dk0Var3 = (dk0) ((elg) ek0Var.e).get(i5);
                        str = str5;
                        if (dk0Var3.a.d.equals(dk0Var2.a.d) || dk0Var3.a.d.equals("play_pass_subs")) {
                            i5++;
                            str5 = str;
                        } else {
                            a = qpg.a(5, "All products should have same ProductType.");
                        }
                    }
                    str = str5;
                    zy8 zy8Var2 = dk0Var2.a;
                    String optString = zy8Var2.b.optString("packageName");
                    HashMap hashMap = new HashMap();
                    HashSet hashSet2 = new HashSet();
                    j = nextLong;
                    elg elgVar3 = (elg) ek0Var.e;
                    int size2 = elgVar3.size();
                    str2 = str6;
                    int i6 = 0;
                    while (true) {
                        if (i6 < size2) {
                            elg elgVar4 = elgVar3;
                            dk0 dk0Var4 = (dk0) elgVar3.get(i6);
                            int i7 = size2;
                            zy8 zy8Var3 = dk0Var4.a;
                            int i8 = i6;
                            ArrayList arrayList2 = zy8Var3.h;
                            String str7 = zy8Var3.c;
                            if (arrayList2 != null) {
                                hashSet = hashSet2;
                                if (dk0Var4.b == null) {
                                    fk0Var = qpg.a(5, "offerToken is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: " + str7);
                                    break;
                                }
                            } else {
                                hashSet = hashSet2;
                            }
                            if (hashMap.containsKey(str7)) {
                                fk0Var = qpg.a(5, "ProductId can not be duplicated. Invalid product id: " + zy8Var3.c + ".");
                                break;
                            }
                            hashMap.put(zy8Var3.c, dk0Var4);
                            if (!zy8Var2.d.equals("play_pass_subs") && !zy8Var3.d.equals("play_pass_subs") && !optString.equals(zy8Var3.b.optString("packageName"))) {
                                fk0Var = qpg.a(5, "All products must have the same package name.");
                                break;
                            }
                            i6 = i8 + 1;
                            size2 = i7;
                            elgVar3 = elgVar4;
                            hashSet2 = hashSet;
                        } else {
                            Iterator it2 = hashSet2.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    String str8 = (String) it2.next();
                                    if (hashMap.containsKey(str8)) {
                                        fk0Var = qpg.a(5, "OldProductId must not be one of the products to be purchased. Invalid old product id: " + str8 + ".");
                                        break;
                                    }
                                } else {
                                    ArrayList arrayList3 = zy8Var2.i;
                                    String str9 = dk0Var2.b;
                                    if (str9 != null && arrayList3 != null) {
                                        int size3 = arrayList3.size();
                                        int i9 = 0;
                                        while (true) {
                                            if (i9 >= size3) {
                                                wy8Var = null;
                                                break;
                                            }
                                            Object obj2 = arrayList3.get(i9);
                                            i9++;
                                            wy8Var = (wy8) obj2;
                                            if (str9.equals(wy8Var.d)) {
                                                break;
                                            }
                                        }
                                        if (wy8Var != null && wy8Var.g != null) {
                                            fk0Var = qpg.a(5, "Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay.");
                                        }
                                    }
                                    fk0Var = qpg.g;
                                }
                            }
                        }
                    }
                    fk0Var2 = fk0Var;
                    if (fk0Var2 != qpg.g) {
                        A(ex7.s1, fk0Var2, j, false);
                        C(fk0Var2);
                        return fk0Var2;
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
                        int i10 = xmg.a;
                        z = false;
                        final ?? bundle = new Bundle();
                        xmg.b(bundle, str10, str11, longValue);
                        bundle.putLong("billingClientTransactionId", j5);
                        byte b2 = ((nlg) ek0Var.d).a;
                        if (b2 != 0) {
                            bundle.putInt("prorationMode", b2);
                        }
                        if (!TextUtils.isEmpty((String) ek0Var.a)) {
                            bundle.putString("accountId", (String) ek0Var.a);
                        }
                        if (!TextUtils.isEmpty((String) ek0Var.c)) {
                            bundle.putString("obfuscatedProfileId", (String) ek0Var.c);
                        }
                        if (!TextUtils.isEmpty((String) ((nlg) ek0Var.d).b)) {
                            bundle.putString("oldSkuPurchaseToken", (String) ((nlg) ek0Var.d).b);
                        }
                        ((nlg) ek0Var.d).getClass();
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
                        rkg listIterator = ((elg) ek0Var.e).listIterator(0);
                        while (listIterator.hasNext()) {
                        }
                        if (!arrayList4.isEmpty()) {
                            ovg n = vvg.n();
                            n.b();
                            vvg.o((vvg) n.b, arrayList4);
                            bundle.putByteArray("subscriptionProductReplacementParamsList", ((vvg) n.a()).a());
                        }
                        if (arrayList.isEmpty()) {
                            ArrayList arrayList5 = new ArrayList(elgVar.size() - 1);
                            ArrayList arrayList6 = new ArrayList(elgVar.size() - 1);
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = new ArrayList();
                            int i11 = 0;
                            while (i11 < elgVar.size()) {
                                dk0 dk0Var5 = (dk0) elgVar.get(i11);
                                zy8 zy8Var4 = dk0Var5.a;
                                long j6 = j5;
                                if (!zy8Var4.f.isEmpty()) {
                                    arrayList7.add(zy8Var4.f);
                                }
                                arrayList8.add(dk0Var5.b);
                                String str12 = zy8Var4.g;
                                ArrayList arrayList11 = zy8Var4.i;
                                if (arrayList11 != null && !arrayList11.isEmpty()) {
                                    ArrayList arrayList12 = zy8Var4.i;
                                    int size4 = arrayList12.size();
                                    int i12 = 0;
                                    while (i12 < size4) {
                                        Object obj3 = arrayList12.get(i12);
                                        i12++;
                                        ArrayList arrayList13 = arrayList12;
                                        wy8 wy8Var2 = (wy8) obj3;
                                        String str13 = str12;
                                        if (!TextUtils.isEmpty(wy8Var2.f)) {
                                            str4 = wy8Var2.f;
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
                                    arrayList5.add(((dk0) elgVar.get(i11)).a.c);
                                    arrayList6.add(((dk0) elgVar.get(i11)).a.d);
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
                                throw zt6.l(it3);
                            }
                            if (!arrayList14.isEmpty()) {
                                bundle.putStringArrayList("skuDetailsTokens", arrayList14);
                            }
                            if (arrayList.size() > 1) {
                                ArrayList arrayList15 = new ArrayList(arrayList.size() - 1);
                                ArrayList arrayList16 = new ArrayList(arrayList.size() - 1);
                                if (1 < arrayList.size()) {
                                    arrayList.get(1).getClass();
                                    cze.e();
                                    return null;
                                }
                                bundle.putStringArrayList("additionalSkus", arrayList15);
                                bundle.putStringArrayList("additionalSkuTypes", arrayList16);
                            }
                            j2 = j5;
                        }
                        if (bundle.containsKey("SKU_OFFER_ID_TOKEN_LIST") && !this.o) {
                            fk0 fk0Var9 = qpg.l;
                            A(21, fk0Var9, j2, false);
                            C(fk0Var9);
                            return fk0Var9;
                        }
                        if (TextUtils.isEmpty(dk0Var.a.b.optString("packageName"))) {
                            z4 = false;
                        } else {
                            bundle.putString("skuPackageName", dk0Var.a.b.optString("packageName"));
                            z4 = true;
                        }
                        Intent intent = activity.getIntent();
                        if (intent == null) {
                            xmg.h("BillingClient", "Activity's intent is null.");
                        } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                            String stringExtra = intent.getStringExtra("PROXY_PACKAGE");
                            bundle.putString("proxyPackage", stringExtra);
                            try {
                                bundle.putString("proxyPackageVersion", this.g.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                            } catch (PackageManager.NameNotFoundException unused) {
                                bundle.putString("proxyPackageVersion", "package not found");
                            }
                        }
                        final int i13 = (!this.r || elgVar.isEmpty()) ? (this.p && z4) ? 15 : this.n ? 9 : 6 : 17;
                        final String str14 = str;
                        final ?? r4 = str2;
                        f = f(new Callable(i13, str14, r4, ek0Var, bundle) { // from class: vmi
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
                                heg hegVar;
                                uj0 uj0Var = uj0.this;
                                byte b3 = this.b;
                                String str15 = this.c;
                                String str16 = this.d;
                                Bundle bundle2 = this.e;
                                try {
                                    synchronized (uj0Var.a) {
                                        hegVar = uj0Var.i;
                                    }
                                    if (hegVar == null) {
                                        return xmg.c(ex7.r1, qpg.h);
                                    }
                                    return ((wdg) hegVar).b0(b3, uj0Var.g.getPackageName(), str15, str16, bundle2);
                                } catch (DeadObjectException e2) {
                                    fk0 fk0Var10 = qpg.h;
                                    String a2 = yog.a(e2);
                                    c = xmg.c(5, fk0Var10);
                                    if (a2 != null) {
                                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                                    }
                                    return c;
                                } catch (Exception e3) {
                                    fk0 fk0Var11 = qpg.f;
                                    String a3 = yog.a(e3);
                                    c = xmg.c(5, fk0Var11);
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
                        f = f(new vag(this, str, r42, (byte) 7), 5000L, null, this.e, e());
                        j3 = r42;
                    }
                    try {
                        if (f == null) {
                            try {
                                fk0 fk0Var10 = qpg.b;
                                A(25, fk0Var10, j2, z);
                                C(fk0Var10);
                                return fk0Var10;
                            } catch (CancellationException e2) {
                                e = e2;
                                z5 = z;
                                j3 = j2;
                                xmg.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                                fk0 fk0Var11 = qpg.i;
                                B(4, fk0Var11, yog.a(e), j3, z5);
                                C(fk0Var11);
                                return fk0Var11;
                            } catch (TimeoutException e3) {
                                e = e3;
                                z5 = z;
                                j3 = j2;
                                xmg.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                                fk0 fk0Var112 = qpg.i;
                                B(4, fk0Var112, yog.a(e), j3, z5);
                                C(fk0Var112);
                                return fk0Var112;
                            } catch (Exception e4) {
                                e = e4;
                                z5 = z;
                                j3 = j2;
                                xmg.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                                fk0 fk0Var12 = qpg.h;
                                B(5, fk0Var12, yog.a(e), j3, z5);
                                C(fk0Var12);
                                return fk0Var12;
                            }
                        }
                        z5 = z;
                        j3 = j2;
                        Bundle bundle2 = (Bundle) f.get(5000L, TimeUnit.MILLISECONDS);
                        int a2 = xmg.a("BillingClient", bundle2);
                        String f2 = xmg.f("BillingClient", bundle2);
                        if (a2 == 0) {
                            Intent intent2 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
                            intent2.putExtra("BUY_INTENT", (PendingIntent) bundle2.getParcelable("BUY_INTENT"));
                            intent2.putExtra("billingClientTransactionId", j3);
                            intent2.putExtra("wasServiceAutoReconnected", z5);
                            activity.startActivity(intent2);
                            return qpg.g;
                        }
                        xmg.h("BillingClient", "Unable to buy item, Error response code: " + a2);
                        fk0 a3 = qpg.a(a2, f2);
                        try {
                            if (bundle2 != null) {
                                try {
                                    obj = bundle2.get("LOG_REASON");
                                } catch (Throwable th) {
                                    xmg.h("BillingClient", "Failed to get log reason from bundle: ".concat(String.valueOf(th.getMessage())));
                                }
                                if (obj != null) {
                                    if (obj instanceof Integer) {
                                        b = zkg.b(((Integer) obj).intValue());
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
                                                xmg.h("BillingClient", "Failed to get additional log details from bundle: ".concat(String.valueOf(th2.getMessage())));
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
                                    xmg.h("BillingClient", "Unexpected type for bundle log reason: " + obj.getClass().getName());
                                }
                            }
                            B(i2, a3, str3, j4, z2);
                            C(a3);
                            return a3;
                        } catch (CancellationException e5) {
                            e = e5;
                            j3 = j4;
                            z5 = z2;
                            xmg.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                            fk0 fk0Var1122 = qpg.i;
                            B(4, fk0Var1122, yog.a(e), j3, z5);
                            C(fk0Var1122);
                            return fk0Var1122;
                        } catch (TimeoutException e6) {
                            e = e6;
                            j3 = j4;
                            z5 = z2;
                            xmg.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                            fk0 fk0Var11222 = qpg.i;
                            B(4, fk0Var11222, yog.a(e), j3, z5);
                            C(fk0Var11222);
                            return fk0Var11222;
                        } catch (Exception e7) {
                            e = e7;
                            j3 = j4;
                            z5 = z2;
                            xmg.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                            fk0 fk0Var122 = qpg.h;
                            B(5, fk0Var122, yog.a(e), j3, z5);
                            C(fk0Var122);
                            return fk0Var122;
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
                        xmg.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        fk0 fk0Var112222 = qpg.i;
                        B(4, fk0Var112222, yog.a(e), j3, z5);
                        C(fk0Var112222);
                        return fk0Var112222;
                    } catch (TimeoutException e9) {
                        e = e9;
                        xmg.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        fk0 fk0Var1122222 = qpg.i;
                        B(4, fk0Var1122222, yog.a(e), j3, z5);
                        C(fk0Var1122222);
                        return fk0Var1122222;
                    } catch (Exception e10) {
                        e = e10;
                        xmg.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                        fk0 fk0Var1222 = qpg.h;
                        B(5, fk0Var1222, yog.a(e), j3, z5);
                        C(fk0Var1222);
                        return fk0Var1222;
                    }
                } else {
                    a = qpg.g;
                    str = str5;
                }
                j = nextLong;
                fk0Var2 = a;
                str2 = str6;
                if (fk0Var2 != qpg.g) {
                }
            }
        }
        if (!this.m) {
            xmg.h("BillingClient", "Current client doesn't support extra params for buy intent.");
            fk0 fk0Var13 = qpg.e;
            A(18, fk0Var13, nextLong, false);
            C(fk0Var13);
            return fk0Var13;
        }
        if (arrayList.size() <= 1) {
        }
        if (elgVar.isEmpty()) {
        }
        if (((elg) ek0Var.e).isEmpty()) {
        }
        j = nextLong;
        fk0Var2 = a;
        str2 = str6;
        if (fk0Var2 != qpg.g) {
        }
    }

    public void c(h39 h39Var, ag0 ag0Var) {
        if (f(new vag(this, ag0Var, h39Var, (byte) 2), 30000L, new ay4((Object) this, (Object) ag0Var, (byte) 18), r(), e()) == null) {
            fk0 u = u();
            x(25, 7, u);
            rkg rkgVar = elg.b;
            ((bk0) ag0Var.b).e(u, nng.e);
        }
    }

    public void d(ck0 ck0Var) {
        l(ck0Var);
    }

    public final synchronized ExecutorService e() {
        ExecutorService executorService;
        executorService = this.z;
        if (executorService == null) {
            executorService = Executors.newFixedThreadPool(xmg.a, new f08(this));
            this.z = executorService;
        }
        return executorService;
    }

    public final void g(nv2 nv2Var, String str, fk0 fk0Var, int i, String str2, Exception exc) {
        xmg.i("BillingClient", str2, exc);
        z(i, 4, fk0Var, yog.a(exc));
        nv2Var.b(fk0Var);
    }

    public final void h(anh anhVar) {
        try {
            uk9 uk9Var = this.h;
            int i = this.l;
            uk9Var.getClass();
            try {
                vqh vqhVar = (vqh) ((grh) uk9Var.b).g();
                vqhVar.b();
                grh.p((grh) vqhVar.b, i);
                uk9Var.b = (grh) vqhVar.a();
                uk9Var.X0(anhVar);
            } catch (Throwable th) {
                xmg.i("BillingLogger", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            xmg.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void i(aoh aohVar) {
        try {
            uk9 uk9Var = this.h;
            int i = this.l;
            uk9Var.getClass();
            try {
                vqh vqhVar = (vqh) ((grh) uk9Var.b).g();
                vqhVar.b();
                grh.p((grh) vqhVar.b, i);
                grh grhVar = (grh) vqhVar.a();
                uk9Var.b = grhVar;
                try {
                    uk9Var.w1(aohVar, grhVar);
                } catch (Throwable th) {
                    xmg.i("BillingLogger", "Unable to log.", th);
                }
            } catch (Throwable th2) {
                xmg.i("BillingLogger", "Unable to log.", th2);
            }
        } catch (Throwable th3) {
            xmg.i("BillingClient", "Unable to log.", th3);
        }
    }

    public final void j(int i, fk0 fk0Var) {
        try {
            int i2 = yog.a;
            omh omhVar = (omh) yog.b(i, 6, fk0Var, null, yph.b).g();
            qwh r = ywh.r();
            r.c(false);
            r.d();
            omhVar.d(r);
            h((anh) omhVar.a());
        } catch (Throwable th) {
            xmg.i("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(int i) {
        synchronized (this.a) {
            if (this.b == 3) {
                return;
            }
            byte b = this.b;
            xmg.g("BillingClient", "Setting clientState from " + (b != 0 ? b != 1 ? b != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED") + " to " + (i != 0 ? i != 1 ? i != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED"));
            this.b = i;
        }
    }

    public final void l(vj0 vj0Var) {
        int i;
        fk0 fk0Var;
        fk0 fk0Var2;
        synchronized (this.a) {
            if (o()) {
                fk0Var = t();
            } else {
                if (this.b == 1) {
                    xmg.h("BillingClient", "Client is already in the process of connecting to billing service.");
                    fk0Var2 = qpg.c;
                    j(37, fk0Var2);
                } else if (this.b == 3) {
                    xmg.h("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                    fk0Var2 = qpg.h;
                    j(38, fk0Var2);
                } else {
                    k(1);
                    m();
                    xmg.g("BillingClient", "Starting in-app billing setup.");
                    this.j = new uig(this, vj0Var);
                    gjg gjgVar = this.j.b;
                    gjgVar.c = 0L;
                    gjgVar.b = false;
                    gjgVar.a();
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
                                xmg.h("BillingClient", "The device doesn't have valid Play Store.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                intent2.putExtra("playBillingLibraryVersion", this.c);
                                synchronized (this.a) {
                                    if (this.b == 2) {
                                        fk0Var = t();
                                    } else if (this.b != 1) {
                                        xmg.h("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                        fk0Var2 = qpg.h;
                                        j(ex7.p1, fk0Var2);
                                    } else {
                                        uig uigVar = this.j;
                                        if (this.g.bindService(intent2, uigVar, 1)) {
                                            xmg.g("BillingClient", "Service was bonded successfully.");
                                            fk0Var = null;
                                        } else {
                                            xmg.h("BillingClient", "Connection to Billing service is blocked.");
                                            i = 39;
                                        }
                                    }
                                }
                            }
                        } else {
                            xmg.h("BillingClient", "The device doesn't have valid Play Store.");
                        }
                    }
                    k(0);
                    xmg.g("BillingClient", "Billing service unavailable on device.");
                    fk0 fk0Var3 = qpg.a;
                    j(i, fk0Var3);
                    fk0Var = fk0Var3;
                }
                fk0Var = fk0Var2;
            }
        }
        if (fk0Var != null) {
            vj0Var.a(fk0Var);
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
                        xmg.i("BillingClient", "There was an exception while unbinding service!", th);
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
        pgg pggVar = this.B;
        if (pggVar == null) {
            i3g.j("ticker");
            return false;
        }
        long a = pggVar.a();
        long j = 30000;
        int i = 1;
        long j2 = 30000;
        while (i <= 3) {
            try {
            } catch (Exception e) {
                if (e instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                xmg.i("BillingClient", "Error during reconnection attempt: ", e);
            }
            if (Math.max(0L, j2) <= 0) {
                xmg.h("BillingClient", "No time remaining for reconnection attempt.");
                return o();
            }
            xmg.g("BillingClient", "Already connected or not opted into auto reconnection.");
            fk0 fk0Var = qpg.g;
            timeUnit.getClass();
            int i2 = fk0Var.a;
            if (i2 == 0) {
                xmg.g("BillingClient", "Reconnection succeeded with result: " + i2);
                return o();
            }
            xmg.h("BillingClient", "Reconnection failed with result: " + i2);
            j2 = j - (((pggVar.a() - a) + 0) / 1000000);
            long j3 = j;
            long pow = ((long) Math.pow(2.0d, i - 1)) * 1000;
            if (j2 < pow) {
                xmg.h("BillingClient", "Reconnection failed due to timeout limit reached.");
                return o();
            }
            if (i < 3 && pow > 0) {
                try {
                    Thread.sleep(pow);
                    j2 = j3 - (((pggVar.a() - a) + 0) / 1000000);
                } catch (InterruptedException e2) {
                    Thread.currentThread().interrupt();
                    xmg.i("BillingClient", "Error sleeping during reconnection attempt: ", e2);
                }
            }
            i++;
            j = j3;
        }
        xmg.h("BillingClient", "Max retries reached.");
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

    public final wq s(fk0 fk0Var, int i, String str, Exception exc) {
        xmg.i("BillingClient", str, exc);
        z(i, 7, fk0Var, yog.a(exc));
        return new wq(fk0Var.a, fk0Var.c, new ArrayList(), new ArrayList());
    }

    public final fk0 t() {
        xmg.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        inh s = aoh.s();
        s.b();
        aoh.r((aoh) s.b, 6);
        qwh r = ywh.r();
        r.b();
        ywh.q((ywh) r.b);
        r.c(false);
        r.d();
        s.b();
        aoh.q((aoh) s.b, (ywh) r.a());
        i((aoh) s.a());
        return qpg.g;
    }

    public final fk0 u() {
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i = 0; i < 2; i++) {
                if (this.b == iArr[i]) {
                    return qpg.h;
                }
            }
            return qpg.f;
        }
    }

    public final uk9 w(fk0 fk0Var, int i, String str, Exception exc) {
        z(i, 9, fk0Var, yog.a(exc));
        xmg.i("BillingClient", str, exc);
        return new uk9(fk0Var, null, (byte) 27);
    }

    public final void x(int i, int i2, fk0 fk0Var) {
        try {
            int i3 = yog.a;
            h(yog.b(i, i2, fk0Var, null, yph.b));
        } catch (Throwable th) {
            xmg.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void y(int i, fk0 fk0Var, long j) {
        try {
            int i2 = yog.a;
            try {
                this.h.Z0(yog.b(i, 2, fk0Var, null, yph.b), this.l, j);
            } catch (Throwable th) {
                xmg.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            xmg.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void z(int i, int i2, fk0 fk0Var, String str) {
        try {
            int i3 = yog.a;
            h(yog.b(i, i2, fk0Var, str, yph.b));
        } catch (Throwable th) {
            xmg.i("BillingClient", "Unable to log.", th);
        }
    }

    public uj0(d8i d8iVar, Context context, zk zkVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = dhg.a;
        this.c = "8.0.0";
        String v = v();
        this.d = v;
        this.g = context.getApplicationContext();
        vqh x = grh.x();
        x.b();
        grh.v((grh) x.b);
        if (v != null) {
            x.b();
            grh.w((grh) x.b, v);
        }
        String packageName = this.g.getPackageName();
        x.b();
        grh.t((grh) x.b, packageName);
        x.b();
        grh.q((grh) x.b, nextLong);
        x.b();
        grh.u((grh) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        grh.n((grh) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            grh.o((grh) x.b, i2);
        } catch (Throwable th) {
            xmg.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new uk9(this.g, (grh) x.a());
        xmg.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new ek0(this.g, null, this.h);
        this.x = d8iVar;
        this.g.getPackageName();
    }
}
