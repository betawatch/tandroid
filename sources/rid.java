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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class rid implements fhd, oi9, pod, ne6, OnCompleteListener, eja {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rid(ne4 ne4Var, String[] strArr) {
        this.a = (byte) 7;
        this.b = strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00c1  */
    @Override // eja
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(xha xhaVar, String str) {
        tbf tbfVar;
        zk6 zk6Var = k7f.j;
        boolean z = false;
        zk6Var.b("onSessionResuming with sessionId = %s", str);
        k7f k7fVar = (k7f) this.b;
        k7fVar.h = (af1) xhaVar;
        SharedPreferences sharedPreferences = k7fVar.f;
        boolean g = k7fVar.g(str);
        zld zldVar = k7fVar.b;
        if (g) {
            zk6Var.b("Use the existing ApplicationAnalyticsSession if it is available and valid.", new Object[0]);
            z6f.h(k7fVar.g);
        } else {
            if (sharedPreferences == null) {
                zk6 zk6Var2 = tbf.k;
            } else {
                tbfVar = new tbf(zldVar);
                tbfVar.i = sharedPreferences.getBoolean("is_output_switcher_enabled", false);
                if (sharedPreferences.contains("application_id")) {
                    tbfVar.b = sharedPreferences.getString("application_id", "");
                    if (sharedPreferences.contains("receiver_metrics_id")) {
                        tbfVar.c = sharedPreferences.getString("receiver_metrics_id", "");
                        if (sharedPreferences.contains("analytics_session_id")) {
                            tbfVar.d = sharedPreferences.getLong("analytics_session_id", 0L);
                            if (sharedPreferences.contains("event_sequence_number")) {
                                tbfVar.e = sharedPreferences.getInt("event_sequence_number", 0);
                                if (sharedPreferences.contains("receiver_session_id")) {
                                    tbfVar.f = sharedPreferences.getString("receiver_session_id", "");
                                    tbfVar.g = sharedPreferences.getInt("device_capabilities", 0);
                                    tbfVar.h = sharedPreferences.getString("device_model_name", "");
                                    tbfVar.j = sharedPreferences.getInt("analytics_session_start_type", 0);
                                    k7fVar.g = tbfVar;
                                    if (k7fVar.g(str)) {
                                        zk6Var.b("The restored ApplicationAnalyticsSession is not valid, create a new one.", new Object[0]);
                                        tbf tbfVar2 = new tbf(zldVar);
                                        tbf.l++;
                                        k7fVar.g = tbfVar2;
                                        af1 af1Var = k7fVar.h;
                                        if (af1Var != null && af1Var.g.f) {
                                            z = true;
                                        }
                                        tbfVar2.i = z;
                                        zk6 zk6Var3 = we1.l;
                                        z6f.e("Must be called from the main thread.");
                                        we1 we1Var = we1.n;
                                        z6f.h(we1Var);
                                        z6f.e("Must be called from the main thread.");
                                        tbfVar2.b = we1Var.e.a;
                                        tbf tbfVar3 = k7fVar.g;
                                        z6f.h(tbfVar3);
                                        tbfVar3.f = str;
                                    } else {
                                        zk6Var.b("Use the restored ApplicationAnalyticsSession if it is valid.", new Object[0]);
                                        z6f.h(k7fVar.g);
                                        tbf.l = k7fVar.g.d + 1;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            tbfVar = null;
            k7fVar.g = tbfVar;
            if (k7fVar.g(str)) {
            }
        }
        z6f.h(k7fVar.g);
        djf b = k7fVar.c.b(k7fVar.g);
        rif m = sif.m(b.d());
        m.c();
        sif.r((sif) m.b, 10);
        b.e((sif) m.a());
        rif m2 = sif.m(b.d());
        m2.c();
        sif.p((sif) m2.b, true);
        b.c();
        fjf.p((fjf) b.b, (sif) m2.a());
        k7fVar.a.a((fjf) b.a(), ov7.C3);
    }

    @Override // eja
    public final void D(xha xhaVar, String str) {
        k7f.j.b("onSessionStarted with sessionId = %s", str);
        k7f k7fVar = (k7f) this.b;
        k7fVar.h = (af1) xhaVar;
        k7fVar.c();
        tbf tbfVar = k7fVar.g;
        tbfVar.f = str;
        k7fVar.a.a((fjf) k7fVar.c.b(tbfVar).a(), ov7.y3);
        k7f.b(k7fVar);
        k7fVar.e();
    }

    @Override // fhd
    public final void a(mv2 mv2Var) {
        tid tidVar = (tid) this.b;
        ReentrantLock reentrantLock = tidVar.o;
        reentrantLock.lock();
        try {
            tidVar.l = mv2Var;
            tidVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // oi9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        byte b2 = 0;
        byte b3 = 1;
        switch (b) {
            case 2:
                ia8 ia8Var = (ia8) obj3;
                eld eldVar = (eld) obj;
                Bundle B = eldVar.B();
                B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
                vkd vkdVar = new vkd((TaskCompletionSource) obj2, b2);
                try {
                    csf csfVar = (csf) eldVar.k();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i = hwd.a;
                    obtain.writeInt(1);
                    ia8Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(vkdVar);
                    try {
                        csfVar.a.transact(19, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th) {
                        obtain.recycle();
                        throw th;
                    }
                } catch (RemoteException e) {
                    Log.e("WalletClientImpl", "RemoteException getting payment data", e);
                    Bundle bundle = Bundle.EMPTY;
                    vkdVar.R(Status.h, null);
                    return;
                }
            case 3:
            case 5:
            case 6:
            default:
                zx5 zx5Var = new zx5((TaskCompletionSource) obj2, (byte) 1);
                tp5 tp5Var = (tp5) ((js5) obj).k();
                ip ipVar = new ip(new ns2(-1, -1, 0, true), false);
                ipVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = xvd.a;
                obtain2.writeStrongBinder(zx5Var);
                xvd.b(obtain2, (GetCredentialRequest) obj3);
                xvd.b(obtain2, ipVar);
                ((rp5) tp5Var).a(obtain2, 1);
                return;
            case 4:
                fif fifVar = (fif) ((y2e) obj).k();
                pzd pzdVar = new pzd((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = fifVar.R();
                int i3 = yvd.a;
                R.writeInt(1);
                ((ek6) obj3).writeToParcel(R, 0);
                yvd.c(R, pzdVar);
                R.writeString(null);
                fifVar.V(R, 63);
                return;
            case 7:
                i7f i7fVar = new i7f((TaskCompletionSource) obj2, (byte) 0);
                xmd xmdVar = (xmd) ((kkf) obj).k();
                Parcel R2 = xmdVar.R();
                qvd.d(R2, i7fVar);
                R2.writeStringArray((String[]) obj3);
                xmdVar.W(R2, 5);
                return;
            case 8:
                y1f y1fVar = new y1f((TaskCompletionSource) obj2, b3);
                wde wdeVar = (wde) ((fff) obj).k();
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i4 = fwd.a;
                obtain3.writeStrongBinder(y1fVar);
                obtain3.writeInt(1);
                ((wv5) obj3).writeToParcel(obtain3, 0);
                wdeVar.a(obtain3, 1);
                return;
        }
    }

    @Override // ne6
    public final void b(Object obj) {
        me6 me6Var;
        oy oyVar = ((m1e) this.b).b;
        synchronized (oyVar) {
            oyVar.b = false;
            me6Var = ((oe6) oyVar.c).b;
        }
        if (me6Var != null) {
            ((ne4) oyVar.d).c(me6Var, 2441);
        }
    }

    @Override // fhd
    public final void c(int i) {
        mv2 mv2Var;
        tid tidVar = (tid) this.b;
        ReentrantLock reentrantLock = tidVar.o;
        reentrantLock.lock();
        try {
            if (tidVar.n || (mv2Var = tidVar.m) == null || !mv2Var.c()) {
                tidVar.n = false;
                tidVar.b.c(i);
                tidVar.m = null;
                tidVar.l = null;
            } else {
                tidVar.n = true;
                tidVar.e.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // fhd
    public final void d(Bundle bundle) {
        tid tidVar = (tid) this.b;
        ReentrantLock reentrantLock = tidVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = tidVar.k;
            if (bundle2 == null) {
                tidVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            tidVar.l = mv2.f;
            tidVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // eja
    public final /* bridge */ /* synthetic */ void f(xha xhaVar, int i) {
        k7f k7fVar = (k7f) this.b;
        k7fVar.h = (af1) xhaVar;
        k7f.a(k7fVar, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0039 A[LOOP:0: B:8:0x0033->B:10:0x0039, LOOP_END] */
    @Override // pod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(String str, long j, int i, bod bodVar, long j2, long j3) {
        int i2;
        Iterator it;
        wsd wsdVar = (wsd) this.b;
        try {
            i2 = i;
            try {
                wsdVar.a(new fsd(new Status(i2, null, null, null), (byte) 2));
            } catch (IllegalStateException e) {
                e = e;
                zk6 zk6Var = ri9.k;
                Log.e(zk6Var.a, zk6Var.d("Result already set when calling onRequestCompleted", new Object[0]), e);
                it = wsdVar.q.i.iterator();
                while (it.hasNext()) {
                }
            }
        } catch (IllegalStateException e2) {
            e = e2;
            i2 = i;
        }
        it = wsdVar.q.i.iterator();
        while (it.hasNext()) {
            ((qi9) it.next()).h(str, j, i2, j2, j3);
            i2 = i;
        }
    }

    @Override // pod
    public final void h(String str, long j, long j2, long j3) {
        wsd wsdVar = (wsd) this.b;
        try {
            wsdVar.a(new fsd(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            zk6 zk6Var = ri9.k;
            Log.e(zk6Var.a, zk6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = wsdVar.q.i.iterator();
        while (it.hasNext()) {
            ((qi9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    @Override // eja
    public final void j(xha xhaVar) {
        zk6 zk6Var = k7f.j;
        zk6Var.b("onSessionStarting", new Object[0]);
        k7f k7fVar = (k7f) this.b;
        k7fVar.h = (af1) xhaVar;
        if (k7fVar.g != null) {
            Log.w(zk6Var.a, zk6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        k7fVar.d();
        kff kffVar = k7fVar.c;
        tbf tbfVar = k7fVar.g;
        djf b = kffVar.b(tbfVar);
        if (tbfVar.j == 1) {
            rif m = sif.m(b.d());
            m.c();
            sif.r((sif) m.b, 17);
            b.e((sif) m.a());
        }
        k7fVar.a.a((fjf) b.a(), ov7.x3);
    }

    @Override // eja
    public final void l(xha xhaVar, int i) {
        k7f.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        k7f k7fVar = (k7f) this.b;
        k7fVar.h = (af1) xhaVar;
        k7fVar.c();
        z6f.h(k7fVar.g);
        k7fVar.a.a(k7fVar.c.a(k7fVar.g, i), ov7.B3);
        k7f.b(k7fVar);
        k7fVar.e.removeCallbacks(k7fVar.d);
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
                af1.h((af1) ((bld) obj).c, "joinApplication", task);
                break;
        }
    }

    @Override // eja
    public final /* synthetic */ void r(xha xhaVar) {
        ((k7f) this.b).h = (af1) xhaVar;
    }

    @Override // eja
    public final void u(xha xhaVar, boolean z) {
        k7f.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        k7f k7fVar = (k7f) this.b;
        k7fVar.h = (af1) xhaVar;
        k7fVar.c();
        z6f.h(k7fVar.g);
        djf b = k7fVar.c.b(k7fVar.g);
        rif m = sif.m(b.d());
        m.c();
        sif.p((sif) m.b, z);
        b.c();
        fjf.p((fjf) b.b, (sif) m.a());
        k7fVar.a.a((fjf) b.a(), ov7.D3);
        k7f.b(k7fVar);
        k7fVar.e();
    }

    @Override // eja
    public final /* bridge */ /* synthetic */ void w(xha xhaVar, int i) {
        k7f k7fVar = (k7f) this.b;
        k7fVar.h = (af1) xhaVar;
        k7f.a(k7fVar, i);
    }

    @Override // eja
    public final /* bridge */ /* synthetic */ void y(xha xhaVar, int i) {
        k7f k7fVar = (k7f) this.b;
        k7fVar.h = (af1) xhaVar;
        k7f.a(k7fVar, i);
    }

    public /* synthetic */ rid(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
