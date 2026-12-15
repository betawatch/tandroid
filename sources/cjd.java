// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class cjd implements qhd, si9, bpd, qe6, OnCompleteListener, ija {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cjd(qe4 qe4Var, String[] strArr) {
        this.a = (byte) 7;
        this.b = strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00c1  */
    @Override // ija
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(bia biaVar, String str) {
        fcf fcfVar;
        cl6 cl6Var = w7f.j;
        boolean z = false;
        cl6Var.b("onSessionResuming with sessionId = %s", str);
        w7f w7fVar = (w7f) this.b;
        w7fVar.h = (af1) biaVar;
        SharedPreferences sharedPreferences = w7fVar.f;
        boolean g = w7fVar.g(str);
        kmd kmdVar = w7fVar.b;
        if (g) {
            cl6Var.b("Use the existing ApplicationAnalyticsSession if it is available and valid.", new Object[0]);
            l7f.h(w7fVar.g);
        } else {
            if (sharedPreferences == null) {
                cl6 cl6Var2 = fcf.k;
            } else {
                fcfVar = new fcf(kmdVar);
                fcfVar.i = sharedPreferences.getBoolean("is_output_switcher_enabled", false);
                if (sharedPreferences.contains("application_id")) {
                    fcfVar.b = sharedPreferences.getString("application_id", "");
                    if (sharedPreferences.contains("receiver_metrics_id")) {
                        fcfVar.c = sharedPreferences.getString("receiver_metrics_id", "");
                        if (sharedPreferences.contains("analytics_session_id")) {
                            fcfVar.d = sharedPreferences.getLong("analytics_session_id", 0L);
                            if (sharedPreferences.contains("event_sequence_number")) {
                                fcfVar.e = sharedPreferences.getInt("event_sequence_number", 0);
                                if (sharedPreferences.contains("receiver_session_id")) {
                                    fcfVar.f = sharedPreferences.getString("receiver_session_id", "");
                                    fcfVar.g = sharedPreferences.getInt("device_capabilities", 0);
                                    fcfVar.h = sharedPreferences.getString("device_model_name", "");
                                    fcfVar.j = sharedPreferences.getInt("analytics_session_start_type", 0);
                                    w7fVar.g = fcfVar;
                                    if (w7fVar.g(str)) {
                                        cl6Var.b("The restored ApplicationAnalyticsSession is not valid, create a new one.", new Object[0]);
                                        fcf fcfVar2 = new fcf(kmdVar);
                                        fcf.l++;
                                        w7fVar.g = fcfVar2;
                                        af1 af1Var = w7fVar.h;
                                        if (af1Var != null && af1Var.g.f) {
                                            z = true;
                                        }
                                        fcfVar2.i = z;
                                        cl6 cl6Var3 = we1.l;
                                        l7f.e("Must be called from the main thread.");
                                        we1 we1Var = we1.n;
                                        l7f.h(we1Var);
                                        l7f.e("Must be called from the main thread.");
                                        fcfVar2.b = we1Var.e.a;
                                        fcf fcfVar3 = w7fVar.g;
                                        l7f.h(fcfVar3);
                                        fcfVar3.f = str;
                                    } else {
                                        cl6Var.b("Use the restored ApplicationAnalyticsSession if it is valid.", new Object[0]);
                                        l7f.h(w7fVar.g);
                                        fcf.l = w7fVar.g.d + 1;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            fcfVar = null;
            w7fVar.g = fcfVar;
            if (w7fVar.g(str)) {
            }
        }
        l7f.h(w7fVar.g);
        pjf b = w7fVar.c.b(w7fVar.g);
        djf m = ejf.m(b.d());
        m.c();
        ejf.r((ejf) m.b, 10);
        b.e((ejf) m.a());
        djf m2 = ejf.m(b.d());
        m2.c();
        ejf.p((ejf) m2.b, true);
        b.c();
        rjf.p((rjf) b.b, (ejf) m2.a());
        w7fVar.a.a((rjf) b.a(), sv7.C3);
    }

    @Override // ija
    public final void D(bia biaVar, String str) {
        w7f.j.b("onSessionStarted with sessionId = %s", str);
        w7f w7fVar = (w7f) this.b;
        w7fVar.h = (af1) biaVar;
        w7fVar.c();
        fcf fcfVar = w7fVar.g;
        fcfVar.f = str;
        w7fVar.a.a((rjf) w7fVar.c.b(fcfVar).a(), sv7.y3);
        w7f.b(w7fVar);
        w7fVar.e();
    }

    @Override // qhd
    public final void a(mv2 mv2Var) {
        ejd ejdVar = (ejd) this.b;
        ReentrantLock reentrantLock = ejdVar.o;
        reentrantLock.lock();
        try {
            ejdVar.l = mv2Var;
            ejdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // si9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        byte b2 = 0;
        byte b3 = 1;
        switch (b) {
            case 2:
                ma8 ma8Var = (ma8) obj3;
                pld pldVar = (pld) obj;
                Bundle B = pldVar.B();
                B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
                gld gldVar = new gld((TaskCompletionSource) obj2, b2);
                try {
                    osf osfVar = (osf) pldVar.k();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i = twd.a;
                    obtain.writeInt(1);
                    ma8Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(gldVar);
                    try {
                        osfVar.a.transact(19, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th) {
                        obtain.recycle();
                        throw th;
                    }
                } catch (RemoteException e) {
                    Log.e("WalletClientImpl", "RemoteException getting payment data", e);
                    Bundle bundle = Bundle.EMPTY;
                    gldVar.R(Status.h, null);
                    return;
                }
            case 3:
            case 5:
            case 6:
            default:
                cy5 cy5Var = new cy5((TaskCompletionSource) obj2, (byte) 1);
                wp5 wp5Var = (wp5) ((ms5) obj).k();
                ip ipVar = new ip(new ns2(-1, -1, 0, true), false);
                ipVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = jwd.a;
                obtain2.writeStrongBinder(cy5Var);
                jwd.b(obtain2, (GetCredentialRequest) obj3);
                jwd.b(obtain2, ipVar);
                ((up5) wp5Var).a(obtain2, 1);
                return;
            case 4:
                rif rifVar = (rif) ((k3e) obj).k();
                b0e b0eVar = new b0e((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = rifVar.R();
                int i3 = kwd.a;
                R.writeInt(1);
                ((hk6) obj3).writeToParcel(R, 0);
                kwd.c(R, b0eVar);
                R.writeString(null);
                rifVar.V(R, 63);
                return;
            case 7:
                u7f u7fVar = new u7f((TaskCompletionSource) obj2, (byte) 0);
                ind indVar = (ind) ((wkf) obj).k();
                Parcel R2 = indVar.R();
                cwd.d(R2, u7fVar);
                R2.writeStringArray((String[]) obj3);
                indVar.W(R2, 5);
                return;
            case 8:
                k2f k2fVar = new k2f((TaskCompletionSource) obj2, b3);
                iee ieeVar = (iee) ((rff) obj).k();
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i4 = rwd.a;
                obtain3.writeStrongBinder(k2fVar);
                obtain3.writeInt(1);
                ((zv5) obj3).writeToParcel(obtain3, 0);
                ieeVar.a(obtain3, 1);
                return;
        }
    }

    @Override // qe6
    public final void b(Object obj) {
        pe6 pe6Var;
        oy oyVar = ((y1e) this.b).b;
        synchronized (oyVar) {
            oyVar.b = false;
            pe6Var = ((re6) oyVar.c).b;
        }
        if (pe6Var != null) {
            ((qe4) oyVar.d).c(pe6Var, 2441);
        }
    }

    @Override // qhd
    public final void c(int i) {
        mv2 mv2Var;
        ejd ejdVar = (ejd) this.b;
        ReentrantLock reentrantLock = ejdVar.o;
        reentrantLock.lock();
        try {
            if (ejdVar.n || (mv2Var = ejdVar.m) == null || !mv2Var.c()) {
                ejdVar.n = false;
                ejdVar.b.c(i);
                ejdVar.m = null;
                ejdVar.l = null;
            } else {
                ejdVar.n = true;
                ejdVar.e.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // qhd
    public final void d(Bundle bundle) {
        ejd ejdVar = (ejd) this.b;
        ReentrantLock reentrantLock = ejdVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = ejdVar.k;
            if (bundle2 == null) {
                ejdVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            ejdVar.l = mv2.f;
            ejdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // ija
    public final /* bridge */ /* synthetic */ void f(bia biaVar, int i) {
        w7f w7fVar = (w7f) this.b;
        w7fVar.h = (af1) biaVar;
        w7f.a(w7fVar, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0039 A[LOOP:0: B:8:0x0033->B:10:0x0039, LOOP_END] */
    @Override // bpd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(String str, long j, int i, mod modVar, long j2, long j3) {
        int i2;
        Iterator it;
        itd itdVar = (itd) this.b;
        try {
            i2 = i;
            try {
                itdVar.a(new rsd(new Status(i2, null, null, null), (byte) 2));
            } catch (IllegalStateException e) {
                e = e;
                cl6 cl6Var = vi9.k;
                Log.e(cl6Var.a, cl6Var.d("Result already set when calling onRequestCompleted", new Object[0]), e);
                it = itdVar.q.i.iterator();
                while (it.hasNext()) {
                }
            }
        } catch (IllegalStateException e2) {
            e = e2;
            i2 = i;
        }
        it = itdVar.q.i.iterator();
        while (it.hasNext()) {
            ((ui9) it.next()).h(str, j, i2, j2, j3);
            i2 = i;
        }
    }

    @Override // bpd
    public final void i(String str, long j, long j2, long j3) {
        itd itdVar = (itd) this.b;
        try {
            itdVar.a(new rsd(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            cl6 cl6Var = vi9.k;
            Log.e(cl6Var.a, cl6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = itdVar.q.i.iterator();
        while (it.hasNext()) {
            ((ui9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    @Override // ija
    public final void j(bia biaVar) {
        cl6 cl6Var = w7f.j;
        cl6Var.b("onSessionStarting", new Object[0]);
        w7f w7fVar = (w7f) this.b;
        w7fVar.h = (af1) biaVar;
        if (w7fVar.g != null) {
            Log.w(cl6Var.a, cl6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        w7fVar.d();
        wff wffVar = w7fVar.c;
        fcf fcfVar = w7fVar.g;
        pjf b = wffVar.b(fcfVar);
        if (fcfVar.j == 1) {
            djf m = ejf.m(b.d());
            m.c();
            ejf.r((ejf) m.b, 17);
            b.e((ejf) m.a());
        }
        w7fVar.a.a((rjf) b.a(), sv7.x3);
    }

    @Override // ija
    public final void l(bia biaVar, int i) {
        w7f.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        w7f w7fVar = (w7f) this.b;
        w7fVar.h = (af1) biaVar;
        w7fVar.c();
        l7f.h(w7fVar.g);
        w7fVar.a.a(w7fVar.c.a(w7fVar.g, i), sv7.B3);
        w7f.b(w7fVar);
        w7fVar.e.removeCallbacks(w7fVar.d);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                ((CountDownLatch) obj).countDown();
                break;
            default:
                af1.h((af1) ((mld) obj).c, "joinApplication", task);
                break;
        }
    }

    @Override // ija
    public final /* synthetic */ void r(bia biaVar) {
        ((w7f) this.b).h = (af1) biaVar;
    }

    @Override // ija
    public final void u(bia biaVar, boolean z) {
        w7f.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        w7f w7fVar = (w7f) this.b;
        w7fVar.h = (af1) biaVar;
        w7fVar.c();
        l7f.h(w7fVar.g);
        pjf b = w7fVar.c.b(w7fVar.g);
        djf m = ejf.m(b.d());
        m.c();
        ejf.p((ejf) m.b, z);
        b.c();
        rjf.p((rjf) b.b, (ejf) m.a());
        w7fVar.a.a((rjf) b.a(), sv7.D3);
        w7f.b(w7fVar);
        w7fVar.e();
    }

    @Override // ija
    public final /* bridge */ /* synthetic */ void w(bia biaVar, int i) {
        w7f w7fVar = (w7f) this.b;
        w7fVar.h = (af1) biaVar;
        w7f.a(w7fVar, i);
    }

    @Override // ija
    public final /* bridge */ /* synthetic */ void y(bia biaVar, int i) {
        w7f w7fVar = (w7f) this.b;
        w7fVar.h = (af1) biaVar;
        w7f.a(w7fVar, i);
    }

    public /* synthetic */ cjd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
