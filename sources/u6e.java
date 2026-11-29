// default package

import android.content.SharedPreferences;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class u6e implements OnCompleteListener, kc9, vca {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u6e(tb4 tb4Var, String[] strArr) {
        this.a = (byte) 1;
        this.b = strArr;
    }

    @Override // vca
    public final /* bridge */ /* synthetic */ void a(oba obaVar, int i) {
        e0f e0fVar = (e0f) this.b;
        e0fVar.h = (ne1) obaVar;
        e0f.a(e0fVar, i);
    }

    @Override // kc9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        byte b2 = 1;
        switch (b) {
            case 1:
                c0f c0fVar = new c0f((TaskCompletionSource) obj2, (byte) 0);
                pfd pfdVar = (pfd) ((edf) obj).k();
                Parcel R = pfdVar.R();
                jod.d(R, c0fVar);
                R.writeStringArray((String[]) obj3);
                pfdVar.W(R, 5);
                break;
            case 2:
                sue sueVar = new sue((TaskCompletionSource) obj2, b2);
                p6e p6eVar = (p6e) ((z7f) obj).k();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i = yod.a;
                obtain.writeStrongBinder(sueVar);
                obtain.writeInt(1);
                ((kr5) obj3).writeToParcel(obtain, 0);
                p6eVar.a(obtain, 1);
                break;
            default:
                nt5 nt5Var = new nt5((TaskCompletionSource) obj2, (byte) 1);
                gl5 gl5Var = (gl5) ((wn5) obj).k();
                ip ipVar = new ip(new ir2(-1, -1, 0, true), false);
                ipVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = qod.a;
                obtain2.writeStrongBinder(nt5Var);
                qod.b(obtain2, (GetCredentialRequest) obj3);
                qod.b(obtain2, ipVar);
                ((el5) gl5Var).a(obtain2, 1);
                break;
        }
    }

    @Override // vca
    public final void b(oba obaVar) {
        hg6 hg6Var = e0f.j;
        hg6Var.b("onSessionStarting", new Object[0]);
        e0f e0fVar = (e0f) this.b;
        e0fVar.h = (ne1) obaVar;
        if (e0fVar.g != null) {
            Log.w(hg6Var.a, hg6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        e0fVar.d();
        e8f e8fVar = e0fVar.c;
        n4f n4fVar = e0fVar.g;
        wbf b = e8fVar.b(n4fVar);
        if (n4fVar.j == 1) {
            kbf m = lbf.m(b.d());
            m.c();
            lbf.r((lbf) m.b, 17);
            b.e((lbf) m.a());
        }
        e0fVar.a.a((ybf) b.a(), op7.x3);
    }

    @Override // vca
    public final void d(oba obaVar, int i) {
        e0f.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        e0f e0fVar = (e0f) this.b;
        e0fVar.h = (ne1) obaVar;
        e0fVar.c();
        hze.h(e0fVar.g);
        e0fVar.a.a(e0fVar.c.a(e0fVar.g, i), op7.B3);
        e0f.b(e0fVar);
        e0fVar.e.removeCallbacks(e0fVar.d);
    }

    @Override // vca
    public final /* synthetic */ void e(oba obaVar) {
        ((e0f) this.b).h = (ne1) obaVar;
    }

    @Override // vca
    public final void f(oba obaVar, boolean z) {
        e0f.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        e0f e0fVar = (e0f) this.b;
        e0fVar.h = (ne1) obaVar;
        e0fVar.c();
        hze.h(e0fVar.g);
        wbf b = e0fVar.c.b(e0fVar.g);
        kbf m = lbf.m(b.d());
        m.c();
        lbf.p((lbf) m.b, z);
        b.c();
        ybf.p((ybf) b.b, (lbf) m.a());
        e0fVar.a.a((ybf) b.a(), op7.D3);
        e0f.b(e0fVar);
        e0fVar.e();
    }

    @Override // vca
    public final /* bridge */ /* synthetic */ void j(oba obaVar, int i) {
        e0f e0fVar = (e0f) this.b;
        e0fVar.h = (ne1) obaVar;
        e0f.a(e0fVar, i);
    }

    @Override // vca
    public final /* bridge */ /* synthetic */ void k(oba obaVar, int i) {
        e0f e0fVar = (e0f) this.b;
        e0fVar.h = (ne1) obaVar;
        e0f.a(e0fVar, i);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((CountDownLatch) obj).countDown();
                break;
            default:
                ne1.h((ne1) ((tdd) obj).c, "joinApplication", task);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00c1  */
    @Override // vca
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p(oba obaVar, String str) {
        n4f n4fVar;
        hg6 hg6Var = e0f.j;
        boolean z = false;
        hg6Var.b("onSessionResuming with sessionId = %s", str);
        e0f e0fVar = (e0f) this.b;
        e0fVar.h = (ne1) obaVar;
        SharedPreferences sharedPreferences = e0fVar.f;
        boolean g = e0fVar.g(str);
        red redVar = e0fVar.b;
        if (g) {
            hg6Var.b("Use the existing ApplicationAnalyticsSession if it is available and valid.", new Object[0]);
            hze.h(e0fVar.g);
        } else {
            if (sharedPreferences == null) {
                hg6 hg6Var2 = n4f.k;
            } else {
                n4fVar = new n4f(redVar);
                n4fVar.i = sharedPreferences.getBoolean("is_output_switcher_enabled", false);
                if (sharedPreferences.contains("application_id")) {
                    n4fVar.b = sharedPreferences.getString("application_id", "");
                    if (sharedPreferences.contains("receiver_metrics_id")) {
                        n4fVar.c = sharedPreferences.getString("receiver_metrics_id", "");
                        if (sharedPreferences.contains("analytics_session_id")) {
                            n4fVar.d = sharedPreferences.getLong("analytics_session_id", 0L);
                            if (sharedPreferences.contains("event_sequence_number")) {
                                n4fVar.e = sharedPreferences.getInt("event_sequence_number", 0);
                                if (sharedPreferences.contains("receiver_session_id")) {
                                    n4fVar.f = sharedPreferences.getString("receiver_session_id", "");
                                    n4fVar.g = sharedPreferences.getInt("device_capabilities", 0);
                                    n4fVar.h = sharedPreferences.getString("device_model_name", "");
                                    n4fVar.j = sharedPreferences.getInt("analytics_session_start_type", 0);
                                    e0fVar.g = n4fVar;
                                    if (e0fVar.g(str)) {
                                        hg6Var.b("The restored ApplicationAnalyticsSession is not valid, create a new one.", new Object[0]);
                                        n4f n4fVar2 = new n4f(redVar);
                                        n4f.l++;
                                        e0fVar.g = n4fVar2;
                                        ne1 ne1Var = e0fVar.h;
                                        if (ne1Var != null && ne1Var.g.f) {
                                            z = true;
                                        }
                                        n4fVar2.i = z;
                                        hg6 hg6Var3 = je1.l;
                                        hze.e("Must be called from the main thread.");
                                        je1 je1Var = je1.n;
                                        hze.h(je1Var);
                                        hze.e("Must be called from the main thread.");
                                        n4fVar2.b = je1Var.e.a;
                                        n4f n4fVar3 = e0fVar.g;
                                        hze.h(n4fVar3);
                                        n4fVar3.f = str;
                                    } else {
                                        hg6Var.b("Use the restored ApplicationAnalyticsSession if it is valid.", new Object[0]);
                                        hze.h(e0fVar.g);
                                        n4f.l = e0fVar.g.d + 1;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            n4fVar = null;
            e0fVar.g = n4fVar;
            if (e0fVar.g(str)) {
            }
        }
        hze.h(e0fVar.g);
        wbf b = e0fVar.c.b(e0fVar.g);
        kbf m = lbf.m(b.d());
        m.c();
        lbf.r((lbf) m.b, 10);
        b.e((lbf) m.a());
        kbf m2 = lbf.m(b.d());
        m2.c();
        lbf.p((lbf) m2.b, true);
        b.c();
        ybf.p((ybf) b.b, (lbf) m2.a());
        e0fVar.a.a((ybf) b.a(), op7.C3);
    }

    @Override // vca
    public final void q(oba obaVar, String str) {
        e0f.j.b("onSessionStarted with sessionId = %s", str);
        e0f e0fVar = (e0f) this.b;
        e0fVar.h = (ne1) obaVar;
        e0fVar.c();
        n4f n4fVar = e0fVar.g;
        n4fVar.f = str;
        e0fVar.a.a((ybf) e0fVar.c.b(n4fVar).a(), op7.y3);
        e0f.b(e0fVar);
        e0fVar.e();
    }

    public /* synthetic */ u6e(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
