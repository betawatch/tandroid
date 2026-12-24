// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.webkit.WebView;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.locks.ReentrantLock;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class rdd implements qdd, tkd, cld, pk9, lsd, ef6, OnCompleteListener, gla {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ rdd(ne4 ne4Var, String[] strArr) {
        this.a = (byte) 10;
        this.b = strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00c1  */
    @Override // gla
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(zja zjaVar, String str) {
        pff pffVar;
        ql6 ql6Var = gbf.j;
        boolean z = false;
        ql6Var.b("onSessionResuming with sessionId = %s", str);
        gbf gbfVar = (gbf) this.b;
        gbfVar.h = (we1) zjaVar;
        SharedPreferences sharedPreferences = gbfVar.f;
        boolean g = gbfVar.g(str);
        upd updVar = gbfVar.b;
        if (g) {
            ql6Var.b("Use the existing ApplicationAnalyticsSession if it is available and valid.", new Object[0]);
            raf.h(gbfVar.g);
        } else {
            if (sharedPreferences == null) {
                ql6 ql6Var2 = pff.k;
            } else {
                pffVar = new pff(updVar);
                pffVar.i = sharedPreferences.getBoolean("is_output_switcher_enabled", false);
                if (sharedPreferences.contains("application_id")) {
                    pffVar.b = sharedPreferences.getString("application_id", "");
                    if (sharedPreferences.contains("receiver_metrics_id")) {
                        pffVar.c = sharedPreferences.getString("receiver_metrics_id", "");
                        if (sharedPreferences.contains("analytics_session_id")) {
                            pffVar.d = sharedPreferences.getLong("analytics_session_id", 0L);
                            if (sharedPreferences.contains("event_sequence_number")) {
                                pffVar.e = sharedPreferences.getInt("event_sequence_number", 0);
                                if (sharedPreferences.contains("receiver_session_id")) {
                                    pffVar.f = sharedPreferences.getString("receiver_session_id", "");
                                    pffVar.g = sharedPreferences.getInt("device_capabilities", 0);
                                    pffVar.h = sharedPreferences.getString("device_model_name", "");
                                    pffVar.j = sharedPreferences.getInt("analytics_session_start_type", 0);
                                    gbfVar.g = pffVar;
                                    if (gbfVar.g(str)) {
                                        ql6Var.b("The restored ApplicationAnalyticsSession is not valid, create a new one.", new Object[0]);
                                        pff pffVar2 = new pff(updVar);
                                        pff.l++;
                                        gbfVar.g = pffVar2;
                                        we1 we1Var = gbfVar.h;
                                        if (we1Var != null && we1Var.g.f) {
                                            z = true;
                                        }
                                        pffVar2.i = z;
                                        ql6 ql6Var3 = se1.l;
                                        raf.e("Must be called from the main thread.");
                                        se1 se1Var = se1.n;
                                        raf.h(se1Var);
                                        raf.e("Must be called from the main thread.");
                                        pffVar2.b = se1Var.e.a;
                                        pff pffVar3 = gbfVar.g;
                                        raf.h(pffVar3);
                                        pffVar3.f = str;
                                    } else {
                                        ql6Var.b("Use the restored ApplicationAnalyticsSession if it is valid.", new Object[0]);
                                        raf.h(gbfVar.g);
                                        pff.l = gbfVar.g.d + 1;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            pffVar = null;
            gbfVar.g = pffVar;
            if (gbfVar.g(str)) {
            }
        }
        raf.h(gbfVar.g);
        zmf b = gbfVar.c.b(gbfVar.g);
        nmf m = omf.m(b.d());
        m.c();
        omf.r((omf) m.b, 10);
        b.e((omf) m.a());
        nmf m2 = omf.m(b.d());
        m2.c();
        omf.p((omf) m2.b, true);
        b.c();
        bnf.p((bnf) b.b, (omf) m2.a());
        gbfVar.a.a((bnf) b.a(), xw7.C3);
    }

    @Override // gla
    public final void D(zja zjaVar, String str) {
        gbf.j.b("onSessionStarted with sessionId = %s", str);
        gbf gbfVar = (gbf) this.b;
        gbfVar.h = (we1) zjaVar;
        gbfVar.c();
        pff pffVar = gbfVar.g;
        pffVar.f = str;
        gbfVar.a.a((bnf) gbfVar.c.b(pffVar).a(), xw7.y3);
        gbf.b(gbfVar);
        gbfVar.e();
    }

    @Override // tkd
    public final void a() {
        vkd vkdVar = (vkd) this.b;
        ReentrantLock reentrantLock = vkdVar.a;
        reentrantLock.lock();
        try {
            vkdVar.m = new nkd(vkdVar, vkdVar.j, vkdVar.k, vkdVar.d, vkdVar.l, reentrantLock, vkdVar.c);
            vkdVar.m.r();
            vkdVar.b.signalAll();
        } finally {
            vkdVar.a.unlock();
        }
    }

    @Override // pk9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        byte b2 = 0;
        byte b3 = 1;
        switch (b) {
            case 5:
                dc8 dc8Var = (dc8) obj3;
                zod zodVar = (zod) obj;
                Bundle B = zodVar.B();
                B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
                qod qodVar = new qod((TaskCompletionSource) obj2, b2);
                try {
                    yvf yvfVar = (yvf) zodVar.k();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i = g0e.a;
                    obtain.writeInt(1);
                    dc8Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(qodVar);
                    try {
                        yvfVar.a.transact(19, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th) {
                        obtain.recycle();
                        throw th;
                    }
                } catch (RemoteException e) {
                    Log.e("WalletClientImpl", "RemoteException getting payment data", e);
                    Bundle bundle = Bundle.EMPTY;
                    qodVar.R(Status.h, null);
                    return;
                }
            case 6:
            case 8:
            case 9:
            default:
                py5 py5Var = new py5((TaskCompletionSource) obj2, (byte) 1);
                jq5 jq5Var = (jq5) ((zs5) obj).k();
                ip ipVar = new ip(new ls2(-1, -1, 0, true), false);
                ipVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = vzd.a;
                obtain2.writeStrongBinder(py5Var);
                vzd.b(obtain2, (GetCredentialRequest) obj3);
                vzd.b(obtain2, ipVar);
                ((hq5) jq5Var).a(obtain2, 1);
                return;
            case 7:
                bmf bmfVar = (bmf) ((v6e) obj).k();
                n3e n3eVar = new n3e((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = bmfVar.R();
                int i3 = wzd.a;
                R.writeInt(1);
                ((vk6) obj3).writeToParcel(R, 0);
                wzd.c(R, n3eVar);
                R.writeString(null);
                bmfVar.V(R, 63);
                return;
            case 10:
                ebf ebfVar = new ebf((TaskCompletionSource) obj2, b2);
                sqd sqdVar = (sqd) ((gof) obj).k();
                Parcel R2 = sqdVar.R();
                ozd.d(R2, ebfVar);
                R2.writeStringArray((String[]) obj3);
                sqdVar.W(R2, 5);
                return;
            case 11:
                u5f u5fVar = new u5f((TaskCompletionSource) obj2, b3);
                the theVar = (the) ((bjf) obj).k();
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i4 = e0e.a;
                obtain3.writeStrongBinder(u5fVar);
                obtain3.writeInt(1);
                ((lw5) obj3).writeToParcel(obtain3, 0);
                theVar.a(obtain3, 1);
                return;
        }
    }

    @Override // tkd
    public final th0 b(th0 th0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override // cld
    public final void c(kv2 kv2Var) {
        omd omdVar = (omd) this.b;
        ReentrantLock reentrantLock = omdVar.o;
        reentrantLock.lock();
        try {
            omdVar.l = kv2Var;
            omdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // qdd
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) uz0.a(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).createWebView(webView));
    }

    @Override // ef6
    public final void e(Object obj) {
        df6 df6Var;
        oy oyVar = ((i5e) this.b).b;
        synchronized (oyVar) {
            oyVar.b = false;
            df6Var = ((ff6) oyVar.c).b;
        }
        if (df6Var != null) {
            ((ne4) oyVar.d).c(df6Var, 2441);
        }
    }

    @Override // gla
    public final /* bridge */ /* synthetic */ void f(zja zjaVar, int i) {
        gbf gbfVar = (gbf) this.b;
        gbfVar.h = (we1) zjaVar;
        gbf.a(gbfVar, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0039 A[LOOP:0: B:8:0x0033->B:10:0x0039, LOOP_END] */
    @Override // lsd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(String str, long j, int i, wrd wrdVar, long j2, long j3) {
        int i2;
        Iterator it;
        twd twdVar = (twd) this.b;
        try {
            i2 = i;
            try {
                twdVar.a(new cwd(new Status(i2, null, null, null), (byte) 2));
            } catch (IllegalStateException e) {
                e = e;
                ql6 ql6Var = sk9.k;
                Log.e(ql6Var.a, ql6Var.d("Result already set when calling onRequestCompleted", new Object[0]), e);
                it = twdVar.q.i.iterator();
                while (it.hasNext()) {
                }
            }
        } catch (IllegalStateException e2) {
            e = e2;
            i2 = i;
        }
        it = twdVar.q.i.iterator();
        while (it.hasNext()) {
            ((rk9) it.next()).h(str, j, i2, j2, j3);
            i2 = i;
        }
    }

    @Override // qdd
    public final StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) uz0.a(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).getStatics());
    }

    @Override // gla
    public final void h(zja zjaVar) {
        ql6 ql6Var = gbf.j;
        ql6Var.b("onSessionStarting", new Object[0]);
        gbf gbfVar = (gbf) this.b;
        gbfVar.h = (we1) zjaVar;
        if (gbfVar.g != null) {
            Log.w(ql6Var.a, ql6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        gbfVar.d();
        gjf gjfVar = gbfVar.c;
        pff pffVar = gbfVar.g;
        zmf b = gjfVar.b(pffVar);
        if (pffVar.j == 1) {
            nmf m = omf.m(b.d());
            m.c();
            omf.r((omf) m.b, 17);
            b.e((omf) m.a());
        }
        gbfVar.a.a((bnf) b.a(), xw7.x3);
    }

    @Override // gla
    public final void j(zja zjaVar, int i) {
        gbf.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        gbf gbfVar = (gbf) this.b;
        gbfVar.h = (we1) zjaVar;
        gbfVar.c();
        raf.h(gbfVar.g);
        gbfVar.a.a(gbfVar.c.a(gbfVar.g, i), xw7.B3);
        gbf.b(gbfVar);
        gbfVar.e.removeCallbacks(gbfVar.d);
    }

    @Override // gla
    public final /* synthetic */ void k(zja zjaVar) {
        ((gbf) this.b).h = (we1) zjaVar;
    }

    @Override // lsd
    public final void l(String str, long j, long j2, long j3) {
        twd twdVar = (twd) this.b;
        try {
            twdVar.a(new cwd(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            ql6 ql6Var = sk9.k;
            Log.e(ql6Var.a, ql6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = twdVar.q.i.iterator();
        while (it.hasNext()) {
            ((rk9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    @Override // gla
    public final void m(zja zjaVar, boolean z) {
        gbf.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        gbf gbfVar = (gbf) this.b;
        gbfVar.h = (we1) zjaVar;
        gbfVar.c();
        raf.h(gbfVar.g);
        zmf b = gbfVar.c.b(gbfVar.g);
        nmf m = omf.m(b.d());
        m.c();
        omf.p((omf) m.b, z);
        b.c();
        bnf.p((bnf) b.b, (omf) m.a());
        gbfVar.a.a((bnf) b.a(), xw7.D3);
        gbf.b(gbfVar);
        gbfVar.e();
    }

    @Override // cld
    public final void n(int i) {
        kv2 kv2Var;
        omd omdVar = (omd) this.b;
        ReentrantLock reentrantLock = omdVar.o;
        reentrantLock.lock();
        try {
            if (omdVar.n || (kv2Var = omdVar.m) == null || !kv2Var.d()) {
                omdVar.n = false;
                omdVar.b.n(i);
                omdVar.m = null;
                omdVar.l = null;
            } else {
                omdVar.n = true;
                omdVar.e.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // cld
    public final void o(Bundle bundle) {
        omd omdVar = (omd) this.b;
        ReentrantLock reentrantLock = omdVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = omdVar.k;
            if (bundle2 == null) {
                omdVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            omdVar.l = kv2.f;
            omdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                ((CountDownLatch) obj).countDown();
                break;
            default:
                we1.h((we1) ((wod) obj).c, "joinApplication", task);
                break;
        }
    }

    @Override // tkd
    public final boolean p() {
        return true;
    }

    @Override // tkd
    public final void r() {
        vkd vkdVar = (vkd) this.b;
        Iterator it = ((jt) vkdVar.f.values()).iterator();
        while (it.hasNext()) {
            ((k65) it.next()).c();
        }
        vkdVar.o.G = Collections.EMPTY_SET;
    }

    @Override // gla
    public final /* bridge */ /* synthetic */ void v(zja zjaVar, int i) {
        gbf gbfVar = (gbf) this.b;
        gbfVar.h = (we1) zjaVar;
        gbf.a(gbfVar, i);
    }

    @Override // gla
    public final /* bridge */ /* synthetic */ void y(zja zjaVar, int i) {
        gbf gbfVar = (gbf) this.b;
        gbfVar.h = (we1) zjaVar;
        gbf.a(gbfVar, i);
    }

    @Override // qdd
    public final String[] y0() {
        return ((WebViewProviderFactoryBoundaryInterface) this.b).getSupportedFeatures();
    }

    public /* synthetic */ rdd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // tkd
    public final void d(Bundle bundle) {
    }

    @Override // tkd
    public final void i(int i) {
    }

    @Override // tkd
    public final void q(kv2 kv2Var, ap apVar, boolean z) {
    }
}
