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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class tee implements kn2, nda, n6f, pdf, ydf, cr9, glf, zk6, OnCompleteListener, qsa {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ tee(aj4 aj4Var, String[] strArr) {
        this.a = (byte) 12;
        this.b = strArr;
    }

    @Override // pdf
    public final void B() {
        rdf rdfVar = (rdf) this.b;
        Iterator it = ((iu) rdfVar.f.values()).iterator();
        while (it.hasNext()) {
            ((sb5) it.next()).c();
        }
        rdfVar.o.J = Collections.EMPTY_SET;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00c1  */
    @Override // qsa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(jra jraVar, String str) {
        h8h h8hVar;
        lr6 lr6Var = y3h.j;
        boolean z = false;
        lr6Var.b("onSessionResuming with sessionId = %s", str);
        y3h y3hVar = (y3h) this.b;
        y3hVar.h = (lg1) jraVar;
        SharedPreferences sharedPreferences = y3hVar.f;
        boolean g = y3hVar.g(str);
        rif rifVar = y3hVar.b;
        if (g) {
            lr6Var.b("Use the existing ApplicationAnalyticsSession if it is available and valid.", new Object[0]);
            g4h.h(y3hVar.g);
        } else {
            if (sharedPreferences == null) {
                lr6 lr6Var2 = h8h.k;
            } else {
                h8hVar = new h8h(rifVar);
                h8hVar.i = sharedPreferences.getBoolean("is_output_switcher_enabled", false);
                if (sharedPreferences.contains("application_id")) {
                    h8hVar.b = sharedPreferences.getString("application_id", "");
                    if (sharedPreferences.contains("receiver_metrics_id")) {
                        h8hVar.c = sharedPreferences.getString("receiver_metrics_id", "");
                        if (sharedPreferences.contains("analytics_session_id")) {
                            h8hVar.d = sharedPreferences.getLong("analytics_session_id", 0L);
                            if (sharedPreferences.contains("event_sequence_number")) {
                                h8hVar.e = sharedPreferences.getInt("event_sequence_number", 0);
                                if (sharedPreferences.contains("receiver_session_id")) {
                                    h8hVar.f = sharedPreferences.getString("receiver_session_id", "");
                                    h8hVar.g = sharedPreferences.getInt("device_capabilities", 0);
                                    h8hVar.h = sharedPreferences.getString("device_model_name", "");
                                    h8hVar.j = sharedPreferences.getInt("analytics_session_start_type", 0);
                                    y3hVar.g = h8hVar;
                                    if (y3hVar.g(str)) {
                                        lr6Var.b("The restored ApplicationAnalyticsSession is not valid, create a new one.", new Object[0]);
                                        h8h h8hVar2 = new h8h(rifVar);
                                        h8h.l++;
                                        y3hVar.g = h8hVar2;
                                        lg1 lg1Var = y3hVar.h;
                                        if (lg1Var != null && lg1Var.g.f) {
                                            z = true;
                                        }
                                        h8hVar2.i = z;
                                        lr6 lr6Var3 = hg1.l;
                                        g4h.e("Must be called from the main thread.");
                                        hg1 hg1Var = hg1.n;
                                        g4h.h(hg1Var);
                                        g4h.e("Must be called from the main thread.");
                                        h8hVar2.b = hg1Var.e.a;
                                        h8h h8hVar3 = y3hVar.g;
                                        g4h.h(h8hVar3);
                                        h8hVar3.f = str;
                                    } else {
                                        lr6Var.b("Use the restored ApplicationAnalyticsSession if it is valid.", new Object[0]);
                                        g4h.h(y3hVar.g);
                                        h8h.l = y3hVar.g.d + 1;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            h8hVar = null;
            y3hVar.g = h8hVar;
            if (y3hVar.g(str)) {
            }
        }
        g4h.h(y3hVar.g);
        qfh b = y3hVar.c.b(y3hVar.g);
        efh m = ffh.m(b.d());
        m.c();
        ffh.r((ffh) m.b, 10);
        b.e((ffh) m.a());
        efh m2 = ffh.m(b.d());
        m2.c();
        ffh.p((ffh) m2.b, true);
        b.c();
        sfh.p((sfh) b.b, (ffh) m2.a());
        y3hVar.a.a((sfh) b.a(), e38.C3);
    }

    @Override // qsa
    public final void D(jra jraVar, String str) {
        y3h.j.b("onSessionStarted with sessionId = %s", str);
        y3h y3hVar = (y3h) this.b;
        y3hVar.h = (lg1) jraVar;
        y3hVar.c();
        h8h h8hVar = y3hVar.g;
        h8hVar.f = str;
        y3hVar.a.a((sfh) y3hVar.c.b(h8hVar).a(), e38.y3);
        y3h.b(y3hVar);
        y3hVar.e();
    }

    @Override // nda
    public final fv6 F() {
        return null;
    }

    @Override // kn2
    public final boolean G(float f, float f2) {
        int M = an.M(9.0f);
        RectF rectF = ((uee) this.b).g;
        float f3 = -M;
        rectF.inset(f3, f3);
        boolean contains = rectF.contains(f, f2);
        float f4 = M;
        rectF.inset(f4, f4);
        return contains;
    }

    @Override // nda
    public final fv6 H() {
        return null;
    }

    @Override // kn2
    public final boolean I(View view, float f, float f2) {
        return false;
    }

    @Override // nda
    public final boolean J(int i) {
        return true;
    }

    @Override // ydf
    public final void M(Bundle bundle) {
        mff mffVar = (mff) this.b;
        ReentrantLock reentrantLock = mffVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = mffVar.k;
            if (bundle2 == null) {
                mffVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            mffVar.l = nx2.f;
            mffVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kn2
    public final boolean Q() {
        return false;
    }

    @Override // pdf
    public final void a() {
        rdf rdfVar = (rdf) this.b;
        ReentrantLock reentrantLock = rdfVar.a;
        reentrantLock.lock();
        try {
            rdfVar.m = new jdf(rdfVar, rdfVar.j, rdfVar.k, rdfVar.d, rdfVar.l, reentrantLock, rdfVar.c);
            rdfVar.m.B();
            rdfVar.b.signalAll();
        } finally {
            rdfVar.a.unlock();
        }
    }

    @Override // cr9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        byte b2 = 0;
        byte b3 = 1;
        switch (b) {
            case 7:
                mi8 mi8Var = (mi8) obj3;
                zhf zhfVar = (zhf) obj;
                Bundle B = zhfVar.B();
                B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
                qhf qhfVar = new qhf((TaskCompletionSource) obj2, b2);
                try {
                    ooh oohVar = (ooh) zhfVar.k();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i = ysf.a;
                    obtain.writeInt(1);
                    mi8Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(qhfVar);
                    try {
                        oohVar.a.transact(19, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th) {
                        obtain.recycle();
                        throw th;
                    }
                } catch (RemoteException e) {
                    Log.e("WalletClientImpl", "RemoteException getting payment data", e);
                    Bundle bundle = Bundle.EMPTY;
                    qhfVar.R(Status.h, null);
                    return;
                }
            case 8:
            case 10:
            case 11:
            default:
                g46 g46Var = new g46((TaskCompletionSource) obj2, (byte) 1);
                ov5 ov5Var = (ov5) ((ey5) obj).k();
                hq hqVar = new hq(new nu2(-1, -1, 0, true), false);
                hqVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = osf.a;
                obtain2.writeStrongBinder(g46Var);
                osf.b(obtain2, (GetCredentialRequest) obj3);
                osf.b(obtain2, hqVar);
                ((mv5) ov5Var).a(obtain2, 1);
                return;
            case 9:
                teh tehVar = (teh) ((ozf) obj).k();
                gwf gwfVar = new gwf((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = tehVar.R();
                int i3 = psf.a;
                R.writeInt(1);
                ((qq6) obj3).writeToParcel(R, 0);
                psf.c(R, gwfVar);
                R.writeString(null);
                tehVar.V(R, 63);
                return;
            case 12:
                w3h w3hVar = new w3h((TaskCompletionSource) obj2, b2);
                pjf pjfVar = (pjf) ((ygh) obj).k();
                Parcel R2 = pjfVar.R();
                hsf.d(R2, w3hVar);
                R2.writeStringArray((String[]) obj3);
                pjfVar.W(R2, 5);
                return;
            case 13:
                myg mygVar = new myg((TaskCompletionSource) obj2, b3);
                lag lagVar = (lag) ((sbh) obj).k();
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i4 = wsf.a;
                obtain3.writeStrongBinder(mygVar);
                obtain3.writeInt(1);
                ((v16) obj3).writeToParcel(obtain3, 0);
                lagVar.a(obtain3, 1);
                return;
        }
    }

    @Override // pdf
    public final cj0 b(cj0 cj0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override // n6f
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) g11.a(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).createWebView(webView));
    }

    @Override // qsa
    public final /* bridge */ /* synthetic */ void d(jra jraVar, int i) {
        y3h y3hVar = (y3h) this.b;
        y3hVar.h = (lg1) jraVar;
        y3h.a(y3hVar, i);
    }

    @Override // ydf
    public final void e(nx2 nx2Var) {
        mff mffVar = (mff) this.b;
        ReentrantLock reentrantLock = mffVar.o;
        reentrantLock.lock();
        try {
            mffVar.l = nx2Var;
            mffVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kn2
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // n6f
    public final StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) g11.a(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).getStatics());
    }

    @Override // zk6
    public final void i(Object obj) {
        yk6 yk6Var;
        rz rzVar = ((cyf) this.b).b;
        synchronized (rzVar) {
            rzVar.b = false;
            yk6Var = ((al6) rzVar.c).b;
        }
        if (yk6Var != null) {
            ((aj4) rzVar.d).c(yk6Var, 2441);
        }
    }

    @Override // nda
    public final void k(int i) {
        k1f k1fVar = (k1f) this.b;
        if (k1fVar.r || i != k1fVar.N) {
            return;
        }
        k1fVar.r0(k1fVar.R.getText().toString().trim());
    }

    @Override // glf
    public final void l(String str, long j, long j2, long j3) {
        mpf mpfVar = (mpf) this.b;
        try {
            mpfVar.a(new vof(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            lr6 lr6Var = fr9.k;
            Log.e(lr6Var.a, lr6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = mpfVar.q.i.iterator();
        while (it.hasNext()) {
            ((er9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    @Override // qsa
    public final void m(jra jraVar) {
        lr6 lr6Var = y3h.j;
        lr6Var.b("onSessionStarting", new Object[0]);
        y3h y3hVar = (y3h) this.b;
        y3hVar.h = (lg1) jraVar;
        if (y3hVar.g != null) {
            Log.w(lr6Var.a, lr6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        y3hVar.d();
        xbh xbhVar = y3hVar.c;
        h8h h8hVar = y3hVar.g;
        qfh b = xbhVar.b(h8hVar);
        if (h8hVar.j == 1) {
            efh m = ffh.m(b.d());
            m.c();
            ffh.r((ffh) m.b, 17);
            b.e((ffh) m.a());
        }
        y3hVar.a.a((sfh) b.a(), e38.x3);
    }

    @Override // qsa
    public final void n(jra jraVar, int i) {
        y3h.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        y3h y3hVar = (y3h) this.b;
        y3hVar.h = (lg1) jraVar;
        y3hVar.c();
        g4h.h(y3hVar.g);
        y3hVar.a.a(y3hVar.c.a(y3hVar.g, i), e38.B3);
        y3h.b(y3hVar);
        y3hVar.e.removeCallbacks(y3hVar.d);
    }

    @Override // qsa
    public final /* synthetic */ void o(jra jraVar) {
        ((y3h) this.b).h = (lg1) jraVar;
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
                lg1.h((lg1) ((whf) obj).c, "joinApplication", task);
                break;
        }
    }

    @Override // kn2
    public final void p(float f, float f2) {
        Runnable runnable = ((uee) this.b).j;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // kn2
    public final boolean q() {
        return true;
    }

    @Override // qsa
    public final void r(jra jraVar, boolean z) {
        y3h.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        y3h y3hVar = (y3h) this.b;
        y3hVar.h = (lg1) jraVar;
        y3hVar.c();
        g4h.h(y3hVar.g);
        qfh b = y3hVar.c.b(y3hVar.g);
        efh m = ffh.m(b.d());
        m.c();
        ffh.p((ffh) m.b, z);
        b.c();
        sfh.p((sfh) b.b, (ffh) m.a());
        y3hVar.a.a((sfh) b.a(), e38.D3);
        y3h.b(y3hVar);
        y3hVar.e();
    }

    @Override // ydf
    public final void s(int i) {
        nx2 nx2Var;
        mff mffVar = (mff) this.b;
        ReentrantLock reentrantLock = mffVar.o;
        reentrantLock.lock();
        try {
            if (mffVar.n || (nx2Var = mffVar.m) == null || !nx2Var.d()) {
                mffVar.n = false;
                mffVar.b.s(i);
                mffVar.m = null;
                mffVar.l = null;
            } else {
                mffVar.n = true;
                mffVar.e.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // qsa
    public final /* bridge */ /* synthetic */ void t(jra jraVar, int i) {
        y3h y3hVar = (y3h) this.b;
        y3hVar.h = (lg1) jraVar;
        y3h.a(y3hVar, i);
    }

    @Override // kn2
    public final void u() {
        ((uee) this.b).h.c(true);
    }

    @Override // n6f
    public final String[] v() {
        return ((WebViewProviderFactoryBoundaryInterface) this.b).getSupportedFeatures();
    }

    @Override // kn2
    public final void w() {
        ((uee) this.b).h.c(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0039 A[LOOP:0: B:8:0x0033->B:10:0x0039, LOOP_END] */
    @Override // glf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x(String str, long j, int i, s8f s8fVar, long j2, long j3) {
        int i2;
        Iterator it;
        mpf mpfVar = (mpf) this.b;
        try {
            i2 = i;
            try {
                mpfVar.a(new vof(new Status(i2, null, null, null), (byte) 2));
            } catch (IllegalStateException e) {
                e = e;
                lr6 lr6Var = fr9.k;
                Log.e(lr6Var.a, lr6Var.d("Result already set when calling onRequestCompleted", new Object[0]), e);
                it = mpfVar.q.i.iterator();
                while (it.hasNext()) {
                }
            }
        } catch (IllegalStateException e2) {
            e = e2;
            i2 = i;
        }
        it = mpfVar.q.i.iterator();
        while (it.hasNext()) {
            ((er9) it.next()).h(str, j, i2, j2, j3);
            i2 = i;
        }
    }

    @Override // qsa
    public final /* bridge */ /* synthetic */ void y(jra jraVar, int i) {
        y3h y3hVar = (y3h) this.b;
        y3hVar.h = (lg1) jraVar;
        y3h.a(y3hVar, i);
    }

    @Override // pdf
    public final boolean z() {
        return true;
    }

    public /* synthetic */ tee(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // nda
    public final void L(ArrayList arrayList) {
    }

    @Override // pdf
    public final void f(Bundle bundle) {
    }

    @Override // pdf
    public final void j(int i) {
    }

    @Override // kn2
    public final void g(float f, float f2) {
    }

    @Override // pdf
    public final void A(nx2 nx2Var, zp zpVar, boolean z) {
    }

    @Override // kn2
    public final void K(View view, float f, float f2) {
    }

    @Override // kn2
    public final void c(View view, float f, float f2) {
    }

    @Override // kn2
    public final void h(View view, float f, float f2) {
    }
}
