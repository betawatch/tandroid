// default package

import android.content.SharedPreferences;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.locks.ReentrantLock;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class hde implements jn2, oca, y4f, acf, jcf, dq9, rjf, xk6, OnCompleteListener, rra {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ hde(zi4 zi4Var, String[] strArr) {
        this.a = (byte) 12;
        this.b = strArr;
    }

    @Override // acf
    public final void B() {
        ccf ccfVar = (ccf) this.b;
        Iterator it = ((iu) ccfVar.f.values()).iterator();
        while (it.hasNext()) {
            ((rb5) it.next()).c();
        }
        ccfVar.o.J = Collections.EMPTY_SET;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00c1  */
    @Override // rra
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(kqa kqaVar, String str) {
        s6h s6hVar;
        jr6 jr6Var = j2h.j;
        boolean z = false;
        jr6Var.b("onSessionResuming with sessionId = %s", str);
        j2h j2hVar = (j2h) this.b;
        j2hVar.h = (kg1) kqaVar;
        SharedPreferences sharedPreferences = j2hVar.f;
        boolean g = j2hVar.g(str);
        chf chfVar = j2hVar.b;
        if (g) {
            jr6Var.b("Use the existing ApplicationAnalyticsSession if it is available and valid.", new Object[0]);
            t2h.h(j2hVar.g);
        } else {
            if (sharedPreferences == null) {
                jr6 jr6Var2 = s6h.k;
            } else {
                s6hVar = new s6h(chfVar);
                s6hVar.i = sharedPreferences.getBoolean("is_output_switcher_enabled", false);
                if (sharedPreferences.contains("application_id")) {
                    s6hVar.b = sharedPreferences.getString("application_id", "");
                    if (sharedPreferences.contains("receiver_metrics_id")) {
                        s6hVar.c = sharedPreferences.getString("receiver_metrics_id", "");
                        if (sharedPreferences.contains("analytics_session_id")) {
                            s6hVar.d = sharedPreferences.getLong("analytics_session_id", 0L);
                            if (sharedPreferences.contains("event_sequence_number")) {
                                s6hVar.e = sharedPreferences.getInt("event_sequence_number", 0);
                                if (sharedPreferences.contains("receiver_session_id")) {
                                    s6hVar.f = sharedPreferences.getString("receiver_session_id", "");
                                    s6hVar.g = sharedPreferences.getInt("device_capabilities", 0);
                                    s6hVar.h = sharedPreferences.getString("device_model_name", "");
                                    s6hVar.j = sharedPreferences.getInt("analytics_session_start_type", 0);
                                    j2hVar.g = s6hVar;
                                    if (j2hVar.g(str)) {
                                        jr6Var.b("The restored ApplicationAnalyticsSession is not valid, create a new one.", new Object[0]);
                                        s6h s6hVar2 = new s6h(chfVar);
                                        s6h.l++;
                                        j2hVar.g = s6hVar2;
                                        kg1 kg1Var = j2hVar.h;
                                        if (kg1Var != null && kg1Var.g.f) {
                                            z = true;
                                        }
                                        s6hVar2.i = z;
                                        jr6 jr6Var3 = gg1.l;
                                        t2h.e("Must be called from the main thread.");
                                        gg1 gg1Var = gg1.n;
                                        t2h.h(gg1Var);
                                        t2h.e("Must be called from the main thread.");
                                        s6hVar2.b = gg1Var.e.a;
                                        s6h s6hVar3 = j2hVar.g;
                                        t2h.h(s6hVar3);
                                        s6hVar3.f = str;
                                    } else {
                                        jr6Var.b("Use the restored ApplicationAnalyticsSession if it is valid.", new Object[0]);
                                        t2h.h(j2hVar.g);
                                        s6h.l = j2hVar.g.d + 1;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            s6hVar = null;
            j2hVar.g = s6hVar;
            if (j2hVar.g(str)) {
            }
        }
        t2h.h(j2hVar.g);
        beh b = j2hVar.c.b(j2hVar.g);
        pdh m = qdh.m(b.d());
        m.c();
        qdh.r((qdh) m.b, 10);
        b.e((qdh) m.a());
        pdh m2 = qdh.m(b.d());
        m2.c();
        qdh.p((qdh) m2.b, true);
        b.c();
        deh.p((deh) b.b, (qdh) m2.a());
        j2hVar.a.a((deh) b.a(), q28.C3);
    }

    @Override // rra
    public final void D(kqa kqaVar, String str) {
        j2h.j.b("onSessionStarted with sessionId = %s", str);
        j2h j2hVar = (j2h) this.b;
        j2hVar.h = (kg1) kqaVar;
        j2hVar.c();
        s6h s6hVar = j2hVar.g;
        s6hVar.f = str;
        j2hVar.a.a((deh) j2hVar.c.b(s6hVar).a(), q28.y3);
        j2h.b(j2hVar);
        j2hVar.e();
    }

    @Override // oca
    public final dv6 F() {
        return null;
    }

    @Override // jn2
    public final boolean G(float f, float f2) {
        int M = an.M(9.0f);
        RectF rectF = ((ide) this.b).g;
        float f3 = -M;
        rectF.inset(f3, f3);
        boolean contains = rectF.contains(f, f2);
        float f4 = M;
        rectF.inset(f4, f4);
        return contains;
    }

    @Override // oca
    public final dv6 H() {
        return null;
    }

    @Override // jn2
    public final boolean I(View view, float f, float f2) {
        return false;
    }

    @Override // oca
    public final boolean J(int i) {
        return true;
    }

    @Override // jcf
    public final void M(Bundle bundle) {
        xdf xdfVar = (xdf) this.b;
        ReentrantLock reentrantLock = xdfVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = xdfVar.k;
            if (bundle2 == null) {
                xdfVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            xdfVar.l = mx2.f;
            xdfVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // jn2
    public final boolean Q() {
        return false;
    }

    @Override // acf
    public final void a() {
        ccf ccfVar = (ccf) this.b;
        ReentrantLock reentrantLock = ccfVar.a;
        reentrantLock.lock();
        try {
            ccfVar.m = new ubf(ccfVar, ccfVar.j, ccfVar.k, ccfVar.d, ccfVar.l, reentrantLock, ccfVar.c);
            ccfVar.m.B();
            ccfVar.b.signalAll();
        } finally {
            ccfVar.a.unlock();
        }
    }

    @Override // dq9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        byte b2 = 0;
        byte b3 = 1;
        switch (b) {
            case 7:
                mh8 mh8Var = (mh8) obj3;
                kgf kgfVar = (kgf) obj;
                Bundle B = kgfVar.B();
                B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
                bgf bgfVar = new bgf((TaskCompletionSource) obj2, b2);
                try {
                    zmh zmhVar = (zmh) kgfVar.k();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i = jrf.a;
                    obtain.writeInt(1);
                    mh8Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(bgfVar);
                    try {
                        zmhVar.a.transact(19, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th) {
                        obtain.recycle();
                        throw th;
                    }
                } catch (RemoteException e) {
                    Log.e("WalletClientImpl", "RemoteException getting payment data", e);
                    Bundle bundle = Bundle.EMPTY;
                    bgfVar.R(Status.h, null);
                    return;
                }
            case 8:
            case 10:
            case 11:
            default:
                e46 e46Var = new e46((TaskCompletionSource) obj2, (byte) 1);
                mv5 mv5Var = (mv5) ((cy5) obj).k();
                hq hqVar = new hq(new mu2(-1, -1, 0, true), false);
                hqVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = zqf.a;
                obtain2.writeStrongBinder(e46Var);
                zqf.b(obtain2, (GetCredentialRequest) obj3);
                zqf.b(obtain2, hqVar);
                ((kv5) mv5Var).a(obtain2, 1);
                return;
            case 9:
                edh edhVar = (edh) ((zxf) obj).k();
                ruf rufVar = new ruf((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = edhVar.R();
                int i3 = arf.a;
                R.writeInt(1);
                ((oq6) obj3).writeToParcel(R, 0);
                arf.c(R, rufVar);
                R.writeString(null);
                edhVar.V(R, 63);
                return;
            case 12:
                h2h h2hVar = new h2h((TaskCompletionSource) obj2, b2);
                aif aifVar = (aif) ((jfh) obj).k();
                Parcel R2 = aifVar.R();
                sqf.d(R2, h2hVar);
                R2.writeStringArray((String[]) obj3);
                aifVar.W(R2, 5);
                return;
            case 13:
                xwg xwgVar = new xwg((TaskCompletionSource) obj2, b3);
                x8g x8gVar = (x8g) ((dah) obj).k();
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i4 = hrf.a;
                obtain3.writeStrongBinder(xwgVar);
                obtain3.writeInt(1);
                ((t16) obj3).writeToParcel(obtain3, 0);
                x8gVar.a(obtain3, 1);
                return;
        }
    }

    @Override // acf
    public final cj0 b(cj0 cj0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override // y4f
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) g11.a(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).createWebView(webView));
    }

    @Override // rra
    public final /* bridge */ /* synthetic */ void d(kqa kqaVar, int i) {
        j2h j2hVar = (j2h) this.b;
        j2hVar.h = (kg1) kqaVar;
        j2h.a(j2hVar, i);
    }

    @Override // jcf
    public final void e(mx2 mx2Var) {
        xdf xdfVar = (xdf) this.b;
        ReentrantLock reentrantLock = xdfVar.o;
        reentrantLock.lock();
        try {
            xdfVar.l = mx2Var;
            xdfVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // jn2
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // y4f
    public final StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) g11.a(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).getStatics());
    }

    @Override // xk6
    public final void i(Object obj) {
        wk6 wk6Var;
        rz rzVar = ((owf) this.b).b;
        synchronized (rzVar) {
            rzVar.b = false;
            wk6Var = ((yk6) rzVar.c).b;
        }
        if (wk6Var != null) {
            ((zi4) rzVar.d).c(wk6Var, 2441);
        }
    }

    @Override // oca
    public final void k(int i) {
        vze vzeVar = (vze) this.b;
        if (vzeVar.r || i != vzeVar.N) {
            return;
        }
        vzeVar.r0(vzeVar.R.getText().toString().trim());
    }

    @Override // rjf
    public final void l(String str, long j, long j2, long j3) {
        xnf xnfVar = (xnf) this.b;
        try {
            xnfVar.a(new gnf(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            jr6 jr6Var = gq9.k;
            Log.e(jr6Var.a, jr6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = xnfVar.q.i.iterator();
        while (it.hasNext()) {
            ((fq9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    @Override // rra
    public final void m(kqa kqaVar) {
        jr6 jr6Var = j2h.j;
        jr6Var.b("onSessionStarting", new Object[0]);
        j2h j2hVar = (j2h) this.b;
        j2hVar.h = (kg1) kqaVar;
        if (j2hVar.g != null) {
            Log.w(jr6Var.a, jr6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        j2hVar.d();
        iah iahVar = j2hVar.c;
        s6h s6hVar = j2hVar.g;
        beh b = iahVar.b(s6hVar);
        if (s6hVar.j == 1) {
            pdh m = qdh.m(b.d());
            m.c();
            qdh.r((qdh) m.b, 17);
            b.e((qdh) m.a());
        }
        j2hVar.a.a((deh) b.a(), q28.x3);
    }

    @Override // rra
    public final void n(kqa kqaVar, int i) {
        j2h.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        j2h j2hVar = (j2h) this.b;
        j2hVar.h = (kg1) kqaVar;
        j2hVar.c();
        t2h.h(j2hVar.g);
        j2hVar.a.a(j2hVar.c.a(j2hVar.g, i), q28.B3);
        j2h.b(j2hVar);
        j2hVar.e.removeCallbacks(j2hVar.d);
    }

    @Override // rra
    public final /* synthetic */ void o(kqa kqaVar) {
        ((j2h) this.b).h = (kg1) kqaVar;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                ((CountDownLatch) obj).countDown();
                break;
            default:
                kg1.h((kg1) ((hgf) obj).c, "joinApplication", task);
                break;
        }
    }

    @Override // jn2
    public final void p(float f, float f2) {
        Runnable runnable = ((ide) this.b).j;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // jn2
    public final boolean q() {
        return true;
    }

    @Override // rra
    public final void r(kqa kqaVar, boolean z) {
        j2h.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        j2h j2hVar = (j2h) this.b;
        j2hVar.h = (kg1) kqaVar;
        j2hVar.c();
        t2h.h(j2hVar.g);
        beh b = j2hVar.c.b(j2hVar.g);
        pdh m = qdh.m(b.d());
        m.c();
        qdh.p((qdh) m.b, z);
        b.c();
        deh.p((deh) b.b, (qdh) m.a());
        j2hVar.a.a((deh) b.a(), q28.D3);
        j2h.b(j2hVar);
        j2hVar.e();
    }

    @Override // jcf
    public final void s(int i) {
        mx2 mx2Var;
        xdf xdfVar = (xdf) this.b;
        ReentrantLock reentrantLock = xdfVar.o;
        reentrantLock.lock();
        try {
            if (xdfVar.n || (mx2Var = xdfVar.m) == null || !mx2Var.d()) {
                xdfVar.n = false;
                xdfVar.b.s(i);
                xdfVar.m = null;
                xdfVar.l = null;
            } else {
                xdfVar.n = true;
                xdfVar.e.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // rra
    public final /* bridge */ /* synthetic */ void t(kqa kqaVar, int i) {
        j2h j2hVar = (j2h) this.b;
        j2hVar.h = (kg1) kqaVar;
        j2h.a(j2hVar, i);
    }

    @Override // jn2
    public final void u() {
        ((ide) this.b).h.c(true);
    }

    @Override // y4f
    public final String[] v() {
        return ((WebViewProviderFactoryBoundaryInterface) this.b).getSupportedFeatures();
    }

    @Override // jn2
    public final void w() {
        ((ide) this.b).h.c(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0039 A[LOOP:0: B:8:0x0033->B:10:0x0039, LOOP_END] */
    @Override // rjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x(String str, long j, int i, d7f d7fVar, long j2, long j3) {
        int i2;
        Iterator it;
        xnf xnfVar = (xnf) this.b;
        try {
            i2 = i;
            try {
                xnfVar.a(new gnf(new Status(i2, null, null, null), (byte) 2));
            } catch (IllegalStateException e) {
                e = e;
                jr6 jr6Var = gq9.k;
                Log.e(jr6Var.a, jr6Var.d("Result already set when calling onRequestCompleted", new Object[0]), e);
                it = xnfVar.q.i.iterator();
                while (it.hasNext()) {
                }
            }
        } catch (IllegalStateException e2) {
            e = e2;
            i2 = i;
        }
        it = xnfVar.q.i.iterator();
        while (it.hasNext()) {
            ((fq9) it.next()).h(str, j, i2, j2, j3);
            i2 = i;
        }
    }

    @Override // rra
    public final /* bridge */ /* synthetic */ void y(kqa kqaVar, int i) {
        j2h j2hVar = (j2h) this.b;
        j2hVar.h = (kg1) kqaVar;
        j2h.a(j2hVar, i);
    }

    @Override // acf
    public final boolean z() {
        return true;
    }

    public /* synthetic */ hde(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // oca
    public final void L(ArrayList arrayList) {
    }

    @Override // acf
    public final void f(Bundle bundle) {
    }

    @Override // acf
    public final void j(int i) {
    }

    @Override // jn2
    public final void g(float f, float f2) {
    }

    @Override // acf
    public final void A(mx2 mx2Var, zp zpVar, boolean z) {
    }

    @Override // jn2
    public final void K(View view, float f, float f2) {
    }

    @Override // jn2
    public final void c(View view, float f, float f2) {
    }

    @Override // jn2
    public final void h(View view, float f, float f2) {
    }
}
