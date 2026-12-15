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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ejd implements shd, ui9, dpd, se6, OnCompleteListener, kja {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ejd(qe4 qe4Var, String[] strArr) {
        this.a = (byte) 7;
        this.b = strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00c1  */
    @Override // kja
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(dia diaVar, String str) {
        hcf hcfVar;
        el6 el6Var = y7f.j;
        boolean z = false;
        el6Var.b("onSessionResuming with sessionId = %s", str);
        y7f y7fVar = (y7f) this.b;
        y7fVar.h = (af1) diaVar;
        SharedPreferences sharedPreferences = y7fVar.f;
        boolean g = y7fVar.g(str);
        mmd mmdVar = y7fVar.b;
        if (g) {
            el6Var.b("Use the existing ApplicationAnalyticsSession if it is available and valid.", new Object[0]);
            n7f.h(y7fVar.g);
        } else {
            if (sharedPreferences == null) {
                el6 el6Var2 = hcf.k;
            } else {
                hcfVar = new hcf(mmdVar);
                hcfVar.i = sharedPreferences.getBoolean("is_output_switcher_enabled", false);
                if (sharedPreferences.contains("application_id")) {
                    hcfVar.b = sharedPreferences.getString("application_id", "");
                    if (sharedPreferences.contains("receiver_metrics_id")) {
                        hcfVar.c = sharedPreferences.getString("receiver_metrics_id", "");
                        if (sharedPreferences.contains("analytics_session_id")) {
                            hcfVar.d = sharedPreferences.getLong("analytics_session_id", 0L);
                            if (sharedPreferences.contains("event_sequence_number")) {
                                hcfVar.e = sharedPreferences.getInt("event_sequence_number", 0);
                                if (sharedPreferences.contains("receiver_session_id")) {
                                    hcfVar.f = sharedPreferences.getString("receiver_session_id", "");
                                    hcfVar.g = sharedPreferences.getInt("device_capabilities", 0);
                                    hcfVar.h = sharedPreferences.getString("device_model_name", "");
                                    hcfVar.j = sharedPreferences.getInt("analytics_session_start_type", 0);
                                    y7fVar.g = hcfVar;
                                    if (y7fVar.g(str)) {
                                        el6Var.b("The restored ApplicationAnalyticsSession is not valid, create a new one.", new Object[0]);
                                        hcf hcfVar2 = new hcf(mmdVar);
                                        hcf.l++;
                                        y7fVar.g = hcfVar2;
                                        af1 af1Var = y7fVar.h;
                                        if (af1Var != null && af1Var.g.f) {
                                            z = true;
                                        }
                                        hcfVar2.i = z;
                                        el6 el6Var3 = we1.l;
                                        n7f.e("Must be called from the main thread.");
                                        we1 we1Var = we1.n;
                                        n7f.h(we1Var);
                                        n7f.e("Must be called from the main thread.");
                                        hcfVar2.b = we1Var.e.a;
                                        hcf hcfVar3 = y7fVar.g;
                                        n7f.h(hcfVar3);
                                        hcfVar3.f = str;
                                    } else {
                                        el6Var.b("Use the restored ApplicationAnalyticsSession if it is valid.", new Object[0]);
                                        n7f.h(y7fVar.g);
                                        hcf.l = y7fVar.g.d + 1;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            hcfVar = null;
            y7fVar.g = hcfVar;
            if (y7fVar.g(str)) {
            }
        }
        n7f.h(y7fVar.g);
        rjf b = y7fVar.c.b(y7fVar.g);
        fjf m = gjf.m(b.d());
        m.c();
        gjf.r((gjf) m.b, 10);
        b.e((gjf) m.a());
        fjf m2 = gjf.m(b.d());
        m2.c();
        gjf.p((gjf) m2.b, true);
        b.c();
        tjf.p((tjf) b.b, (gjf) m2.a());
        y7fVar.a.a((tjf) b.a(), uv7.C3);
    }

    @Override // kja
    public final void D(dia diaVar, String str) {
        y7f.j.b("onSessionStarted with sessionId = %s", str);
        y7f y7fVar = (y7f) this.b;
        y7fVar.h = (af1) diaVar;
        y7fVar.c();
        hcf hcfVar = y7fVar.g;
        hcfVar.f = str;
        y7fVar.a.a((tjf) y7fVar.c.b(hcfVar).a(), uv7.y3);
        y7f.b(y7fVar);
        y7fVar.e();
    }

    @Override // shd
    public final void a(mv2 mv2Var) {
        gjd gjdVar = (gjd) this.b;
        ReentrantLock reentrantLock = gjdVar.o;
        reentrantLock.lock();
        try {
            gjdVar.l = mv2Var;
            gjdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // ui9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        byte b2 = 0;
        byte b3 = 1;
        switch (b) {
            case 2:
                oa8 oa8Var = (oa8) obj3;
                rld rldVar = (rld) obj;
                Bundle B = rldVar.B();
                B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
                ild ildVar = new ild((TaskCompletionSource) obj2, b2);
                try {
                    qsf qsfVar = (qsf) rldVar.k();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i = vwd.a;
                    obtain.writeInt(1);
                    oa8Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(ildVar);
                    try {
                        qsfVar.a.transact(19, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th) {
                        obtain.recycle();
                        throw th;
                    }
                } catch (RemoteException e) {
                    Log.e("WalletClientImpl", "RemoteException getting payment data", e);
                    Bundle bundle = Bundle.EMPTY;
                    ildVar.R(Status.h, null);
                    return;
                }
            case 3:
            case 5:
            case 6:
            default:
                ey5 ey5Var = new ey5((TaskCompletionSource) obj2, (byte) 1);
                yp5 yp5Var = (yp5) ((os5) obj).k();
                ip ipVar = new ip(new ns2(-1, -1, 0, true), false);
                ipVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = lwd.a;
                obtain2.writeStrongBinder(ey5Var);
                lwd.b(obtain2, (GetCredentialRequest) obj3);
                lwd.b(obtain2, ipVar);
                ((wp5) yp5Var).a(obtain2, 1);
                return;
            case 4:
                tif tifVar = (tif) ((m3e) obj).k();
                d0e d0eVar = new d0e((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = tifVar.R();
                int i3 = mwd.a;
                R.writeInt(1);
                ((jk6) obj3).writeToParcel(R, 0);
                mwd.c(R, d0eVar);
                R.writeString(null);
                tifVar.V(R, 63);
                return;
            case 7:
                w7f w7fVar = new w7f((TaskCompletionSource) obj2, (byte) 0);
                knd kndVar = (knd) ((ykf) obj).k();
                Parcel R2 = kndVar.R();
                ewd.d(R2, w7fVar);
                R2.writeStringArray((String[]) obj3);
                kndVar.W(R2, 5);
                return;
            case 8:
                m2f m2fVar = new m2f((TaskCompletionSource) obj2, b3);
                kee keeVar = (kee) ((tff) obj).k();
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i4 = twd.a;
                obtain3.writeStrongBinder(m2fVar);
                obtain3.writeInt(1);
                ((bw5) obj3).writeToParcel(obtain3, 0);
                keeVar.a(obtain3, 1);
                return;
        }
    }

    @Override // se6
    public final void b(Object obj) {
        re6 re6Var;
        oy oyVar = ((a2e) this.b).b;
        synchronized (oyVar) {
            oyVar.b = false;
            re6Var = ((te6) oyVar.c).b;
        }
        if (re6Var != null) {
            ((qe4) oyVar.d).c(re6Var, 2441);
        }
    }

    @Override // shd
    public final void c(int i) {
        mv2 mv2Var;
        gjd gjdVar = (gjd) this.b;
        ReentrantLock reentrantLock = gjdVar.o;
        reentrantLock.lock();
        try {
            if (gjdVar.n || (mv2Var = gjdVar.m) == null || !mv2Var.c()) {
                gjdVar.n = false;
                gjdVar.b.c(i);
                gjdVar.m = null;
                gjdVar.l = null;
            } else {
                gjdVar.n = true;
                gjdVar.e.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // shd
    public final void d(Bundle bundle) {
        gjd gjdVar = (gjd) this.b;
        ReentrantLock reentrantLock = gjdVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = gjdVar.k;
            if (bundle2 == null) {
                gjdVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            gjdVar.l = mv2.f;
            gjdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kja
    public final /* bridge */ /* synthetic */ void f(dia diaVar, int i) {
        y7f y7fVar = (y7f) this.b;
        y7fVar.h = (af1) diaVar;
        y7f.a(y7fVar, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0039 A[LOOP:0: B:8:0x0033->B:10:0x0039, LOOP_END] */
    @Override // dpd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(String str, long j, int i, ood oodVar, long j2, long j3) {
        int i2;
        Iterator it;
        ktd ktdVar = (ktd) this.b;
        try {
            i2 = i;
            try {
                ktdVar.a(new tsd(new Status(i2, null, null, null), (byte) 2));
            } catch (IllegalStateException e) {
                e = e;
                el6 el6Var = xi9.k;
                Log.e(el6Var.a, el6Var.d("Result already set when calling onRequestCompleted", new Object[0]), e);
                it = ktdVar.q.i.iterator();
                while (it.hasNext()) {
                }
            }
        } catch (IllegalStateException e2) {
            e = e2;
            i2 = i;
        }
        it = ktdVar.q.i.iterator();
        while (it.hasNext()) {
            ((wi9) it.next()).h(str, j, i2, j2, j3);
            i2 = i;
        }
    }

    @Override // dpd
    public final void i(String str, long j, long j2, long j3) {
        ktd ktdVar = (ktd) this.b;
        try {
            ktdVar.a(new tsd(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            el6 el6Var = xi9.k;
            Log.e(el6Var.a, el6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = ktdVar.q.i.iterator();
        while (it.hasNext()) {
            ((wi9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    @Override // kja
    public final void j(dia diaVar) {
        el6 el6Var = y7f.j;
        el6Var.b("onSessionStarting", new Object[0]);
        y7f y7fVar = (y7f) this.b;
        y7fVar.h = (af1) diaVar;
        if (y7fVar.g != null) {
            Log.w(el6Var.a, el6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        y7fVar.d();
        yff yffVar = y7fVar.c;
        hcf hcfVar = y7fVar.g;
        rjf b = yffVar.b(hcfVar);
        if (hcfVar.j == 1) {
            fjf m = gjf.m(b.d());
            m.c();
            gjf.r((gjf) m.b, 17);
            b.e((gjf) m.a());
        }
        y7fVar.a.a((tjf) b.a(), uv7.x3);
    }

    @Override // kja
    public final void l(dia diaVar, int i) {
        y7f.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        y7f y7fVar = (y7f) this.b;
        y7fVar.h = (af1) diaVar;
        y7fVar.c();
        n7f.h(y7fVar.g);
        y7fVar.a.a(y7fVar.c.a(y7fVar.g, i), uv7.B3);
        y7f.b(y7fVar);
        y7fVar.e.removeCallbacks(y7fVar.d);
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
                af1.h((af1) ((old) obj).c, "joinApplication", task);
                break;
        }
    }

    @Override // kja
    public final /* synthetic */ void r(dia diaVar) {
        ((y7f) this.b).h = (af1) diaVar;
    }

    @Override // kja
    public final void u(dia diaVar, boolean z) {
        y7f.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        y7f y7fVar = (y7f) this.b;
        y7fVar.h = (af1) diaVar;
        y7fVar.c();
        n7f.h(y7fVar.g);
        rjf b = y7fVar.c.b(y7fVar.g);
        fjf m = gjf.m(b.d());
        m.c();
        gjf.p((gjf) m.b, z);
        b.c();
        tjf.p((tjf) b.b, (gjf) m.a());
        y7fVar.a.a((tjf) b.a(), uv7.D3);
        y7f.b(y7fVar);
        y7fVar.e();
    }

    @Override // kja
    public final /* bridge */ /* synthetic */ void w(dia diaVar, int i) {
        y7f y7fVar = (y7f) this.b;
        y7fVar.h = (af1) diaVar;
        y7f.a(y7fVar, i);
    }

    @Override // kja
    public final /* bridge */ /* synthetic */ void y(dia diaVar, int i) {
        y7f y7fVar = (y7f) this.b;
        y7fVar.h = (af1) diaVar;
        y7f.a(y7fVar, i);
    }

    public /* synthetic */ ejd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
