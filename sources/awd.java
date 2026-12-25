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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class awd implements iq9, q0e, dl6, OnCompleteListener, yra {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ awd(fj4 fj4Var, String[] strArr) {
        this.a = (byte) 6;
        this.b = strArr;
    }

    @Override // yra
    public final /* bridge */ /* synthetic */ void a(rqa rqaVar, int i) {
        jjf jjfVar = (jjf) this.b;
        jjfVar.h = (pg1) rqaVar;
        jjf.a(jjfVar, i);
    }

    @Override // iq9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        byte b2 = 0;
        byte b3 = 1;
        switch (b) {
            case 1:
                rh8 rh8Var = (rh8) obj3;
                jxd jxdVar = (jxd) obj;
                Bundle B = jxdVar.B();
                B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
                axd axdVar = new axd((TaskCompletionSource) obj2, b2);
                try {
                    z3g z3gVar = (z3g) jxdVar.k();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i = i8e.a;
                    obtain.writeInt(1);
                    rh8Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(axdVar);
                    try {
                        z3gVar.a.transact(19, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th) {
                        obtain.recycle();
                        throw th;
                    }
                } catch (RemoteException e) {
                    Log.e("WalletClientImpl", "RemoteException getting payment data", e);
                    Bundle bundle = Bundle.EMPTY;
                    axdVar.R(Status.h, null);
                    return;
                }
            case 2:
            case 4:
            case 5:
            default:
                l46 l46Var = new l46((TaskCompletionSource) obj2, (byte) 1);
                tv5 tv5Var = (tv5) ((jy5) obj).k();
                jq jqVar = new jq(new tu2(-1, -1, 0, true), false);
                jqVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = y7e.a;
                obtain2.writeStrongBinder(l46Var);
                y7e.b(obtain2, (GetCredentialRequest) obj3);
                y7e.b(obtain2, jqVar);
                ((rv5) tv5Var).a(obtain2, 1);
                return;
            case 3:
                duf dufVar = (duf) ((zee) obj).k();
                qbe qbeVar = new qbe((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = dufVar.R();
                int i3 = z7e.a;
                R.writeInt(1);
                ((uq6) obj3).writeToParcel(R, 0);
                z7e.c(R, qbeVar);
                R.writeString(null);
                dufVar.V(R, 63);
                return;
            case 6:
                hjf hjfVar = new hjf((TaskCompletionSource) obj2, (byte) 0);
                zyd zydVar = (zyd) ((jwf) obj).k();
                Parcel R2 = zydVar.R();
                r7e.d(R2, hjfVar);
                R2.writeStringArray((String[]) obj3);
                zydVar.W(R2, 5);
                return;
            case 7:
                xdf xdfVar = new xdf((TaskCompletionSource) obj2, b3);
                wpe wpeVar = (wpe) ((drf) obj).k();
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i4 = g8e.a;
                obtain3.writeStrongBinder(xdfVar);
                obtain3.writeInt(1);
                ((z16) obj3).writeToParcel(obtain3, 0);
                wpeVar.a(obtain3, 1);
                return;
        }
    }

    @Override // yra
    public final void b(rqa rqaVar) {
        pr6 pr6Var = jjf.j;
        pr6Var.b("onSessionStarting", new Object[0]);
        jjf jjfVar = (jjf) this.b;
        jjfVar.h = (pg1) rqaVar;
        if (jjfVar.g != null) {
            Log.w(pr6Var.a, pr6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        jjfVar.d();
        irf irfVar = jjfVar.c;
        rnf rnfVar = jjfVar.g;
        bvf b = irfVar.b(rnfVar);
        if (rnfVar.j == 1) {
            puf m = quf.m(b.d());
            m.c();
            quf.r((quf) m.b, 17);
            b.e((quf) m.a());
        }
        jjfVar.a.a((dvf) b.a(), v28.x3);
    }

    @Override // dl6
    public final void c(Object obj) {
        cl6 cl6Var;
        tz tzVar = ((nde) this.b).b;
        synchronized (tzVar) {
            tzVar.b = false;
            cl6Var = ((el6) tzVar.c).b;
        }
        if (cl6Var != null) {
            ((fj4) tzVar.d).c(cl6Var, 2441);
        }
    }

    @Override // yra
    public final void d(rqa rqaVar, int i) {
        jjf.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        jjf jjfVar = (jjf) this.b;
        jjfVar.h = (pg1) rqaVar;
        jjfVar.c();
        rjf.h(jjfVar.g);
        jjfVar.a.a(jjfVar.c.a(jjfVar.g, i), v28.B3);
        jjf.b(jjfVar);
        jjfVar.e.removeCallbacks(jjfVar.d);
    }

    @Override // yra
    public final /* synthetic */ void e(rqa rqaVar) {
        ((jjf) this.b).h = (pg1) rqaVar;
    }

    @Override // yra
    public final void f(rqa rqaVar, boolean z) {
        jjf.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        jjf jjfVar = (jjf) this.b;
        jjfVar.h = (pg1) rqaVar;
        jjfVar.c();
        rjf.h(jjfVar.g);
        bvf b = jjfVar.c.b(jjfVar.g);
        puf m = quf.m(b.d());
        m.c();
        quf.p((quf) m.b, z);
        b.c();
        dvf.p((dvf) b.b, (quf) m.a());
        jjfVar.a.a((dvf) b.a(), v28.D3);
        jjf.b(jjfVar);
        jjfVar.e();
    }

    @Override // yra
    public final /* bridge */ /* synthetic */ void j(rqa rqaVar, int i) {
        jjf jjfVar = (jjf) this.b;
        jjfVar.h = (pg1) rqaVar;
        jjf.a(jjfVar, i);
    }

    @Override // yra
    public final /* bridge */ /* synthetic */ void k(rqa rqaVar, int i) {
        jjf jjfVar = (jjf) this.b;
        jjfVar.h = (pg1) rqaVar;
        jjf.a(jjfVar, i);
    }

    @Override // q0e
    public final void l(String str, long j, long j2, long j3) {
        w4e w4eVar = (w4e) this.b;
        try {
            w4eVar.a(new f4e(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            pr6 pr6Var = lq9.k;
            Log.e(pr6Var.a, pr6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = w4eVar.q.i.iterator();
        while (it.hasNext()) {
            ((kq9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0039 A[LOOP:0: B:8:0x0033->B:10:0x0039, LOOP_END] */
    @Override // q0e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(String str, long j, int i, dod dodVar, long j2, long j3) {
        int i2;
        Iterator it;
        w4e w4eVar = (w4e) this.b;
        try {
            i2 = i;
            try {
                w4eVar.a(new f4e(new Status(i2, null, null, null), (byte) 2));
            } catch (IllegalStateException e) {
                e = e;
                pr6 pr6Var = lq9.k;
                Log.e(pr6Var.a, pr6Var.d("Result already set when calling onRequestCompleted", new Object[0]), e);
                it = w4eVar.q.i.iterator();
                while (it.hasNext()) {
                }
            }
        } catch (IllegalStateException e2) {
            e = e2;
            i2 = i;
        }
        it = w4eVar.q.i.iterator();
        while (it.hasNext()) {
            ((kq9) it.next()).h(str, j, i2, j2, j3);
            i2 = i;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                ((CountDownLatch) obj).countDown();
                break;
            default:
                pg1.h((pg1) ((gxd) obj).c, "joinApplication", task);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00c1  */
    @Override // yra
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w(rqa rqaVar, String str) {
        rnf rnfVar;
        pr6 pr6Var = jjf.j;
        boolean z = false;
        pr6Var.b("onSessionResuming with sessionId = %s", str);
        jjf jjfVar = (jjf) this.b;
        jjfVar.h = (pg1) rqaVar;
        SharedPreferences sharedPreferences = jjfVar.f;
        boolean g = jjfVar.g(str);
        byd bydVar = jjfVar.b;
        if (g) {
            pr6Var.b("Use the existing ApplicationAnalyticsSession if it is available and valid.", new Object[0]);
            rjf.h(jjfVar.g);
        } else {
            if (sharedPreferences == null) {
                pr6 pr6Var2 = rnf.k;
            } else {
                rnfVar = new rnf(bydVar);
                rnfVar.i = sharedPreferences.getBoolean("is_output_switcher_enabled", false);
                if (sharedPreferences.contains("application_id")) {
                    rnfVar.b = sharedPreferences.getString("application_id", "");
                    if (sharedPreferences.contains("receiver_metrics_id")) {
                        rnfVar.c = sharedPreferences.getString("receiver_metrics_id", "");
                        if (sharedPreferences.contains("analytics_session_id")) {
                            rnfVar.d = sharedPreferences.getLong("analytics_session_id", 0L);
                            if (sharedPreferences.contains("event_sequence_number")) {
                                rnfVar.e = sharedPreferences.getInt("event_sequence_number", 0);
                                if (sharedPreferences.contains("receiver_session_id")) {
                                    rnfVar.f = sharedPreferences.getString("receiver_session_id", "");
                                    rnfVar.g = sharedPreferences.getInt("device_capabilities", 0);
                                    rnfVar.h = sharedPreferences.getString("device_model_name", "");
                                    rnfVar.j = sharedPreferences.getInt("analytics_session_start_type", 0);
                                    jjfVar.g = rnfVar;
                                    if (jjfVar.g(str)) {
                                        pr6Var.b("The restored ApplicationAnalyticsSession is not valid, create a new one.", new Object[0]);
                                        rnf rnfVar2 = new rnf(bydVar);
                                        rnf.l++;
                                        jjfVar.g = rnfVar2;
                                        pg1 pg1Var = jjfVar.h;
                                        if (pg1Var != null && pg1Var.g.f) {
                                            z = true;
                                        }
                                        rnfVar2.i = z;
                                        pr6 pr6Var3 = lg1.l;
                                        rjf.e("Must be called from the main thread.");
                                        lg1 lg1Var = lg1.n;
                                        rjf.h(lg1Var);
                                        rjf.e("Must be called from the main thread.");
                                        rnfVar2.b = lg1Var.e.a;
                                        rnf rnfVar3 = jjfVar.g;
                                        rjf.h(rnfVar3);
                                        rnfVar3.f = str;
                                    } else {
                                        pr6Var.b("Use the restored ApplicationAnalyticsSession if it is valid.", new Object[0]);
                                        rjf.h(jjfVar.g);
                                        rnf.l = jjfVar.g.d + 1;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            rnfVar = null;
            jjfVar.g = rnfVar;
            if (jjfVar.g(str)) {
            }
        }
        rjf.h(jjfVar.g);
        bvf b = jjfVar.c.b(jjfVar.g);
        puf m = quf.m(b.d());
        m.c();
        quf.r((quf) m.b, 10);
        b.e((quf) m.a());
        puf m2 = quf.m(b.d());
        m2.c();
        quf.p((quf) m2.b, true);
        b.c();
        dvf.p((dvf) b.b, (quf) m2.a());
        jjfVar.a.a((dvf) b.a(), v28.C3);
    }

    @Override // yra
    public final void z(rqa rqaVar, String str) {
        jjf.j.b("onSessionStarted with sessionId = %s", str);
        jjf jjfVar = (jjf) this.b;
        jjfVar.h = (pg1) rqaVar;
        jjfVar.c();
        rnf rnfVar = jjfVar.g;
        rnfVar.f = str;
        jjfVar.a.a((dvf) jjfVar.c.b(rnfVar).a(), v28.y3);
        jjf.b(jjfVar);
        jjfVar.e();
    }

    public /* synthetic */ awd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
