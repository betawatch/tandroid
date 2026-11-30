// default package

import android.content.SharedPreferences;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class a8e implements OnCompleteListener, hd9, vda {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a8e(sb4 sb4Var, String[] strArr) {
        this.a = (byte) 1;
        this.b = strArr;
    }

    @Override // hd9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        byte b2 = 1;
        switch (b) {
            case 1:
                j1f j1fVar = new j1f((TaskCompletionSource) obj2, (byte) 0);
                vgd vgdVar = (vgd) ((kef) obj).k();
                Parcel R = vgdVar.R();
                ppd.d(R, j1fVar);
                R.writeStringArray((String[]) obj3);
                vgdVar.W(R, 5);
                break;
            case 2:
                zve zveVar = new zve((TaskCompletionSource) obj2, b2);
                v7e v7eVar = (v7e) ((f9f) obj).k();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i = eqd.a;
                obtain.writeStrongBinder(zveVar);
                obtain.writeInt(1);
                ((sr5) obj3).writeToParcel(obtain, 0);
                v7eVar.a(obtain, 1);
                break;
            default:
                vt5 vt5Var = new vt5((TaskCompletionSource) obj2, (byte) 1);
                pl5 pl5Var = (pl5) ((fo5) obj).k();
                io ioVar = new io(new mq2(-1, -1, 0, true), false);
                ioVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = wpd.a;
                obtain2.writeStrongBinder(vt5Var);
                wpd.b(obtain2, (GetCredentialRequest) obj3);
                wpd.b(obtain2, ioVar);
                ((nl5) pl5Var).a(obtain2, 1);
                break;
        }
    }

    @Override // vda
    public final /* bridge */ /* synthetic */ void c(oca ocaVar, int i) {
        l1f l1fVar = (l1f) this.b;
        l1fVar.h = (od1) ocaVar;
        l1f.a(l1fVar, i);
    }

    @Override // vda
    public final void d(oca ocaVar) {
        rg6 rg6Var = l1f.j;
        rg6Var.b("onSessionStarting", new Object[0]);
        l1f l1fVar = (l1f) this.b;
        l1fVar.h = (od1) ocaVar;
        if (l1fVar.g != null) {
            Log.w(rg6Var.a, rg6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        l1fVar.d();
        k9f k9fVar = l1fVar.c;
        t5f t5fVar = l1fVar.g;
        cdf b = k9fVar.b(t5fVar);
        if (t5fVar.j == 1) {
            rcf m = scf.m(b.d());
            m.c();
            scf.r((scf) m.b, 17);
            b.e((scf) m.a());
        }
        l1fVar.a.a((edf) b.a(), lq7.x3);
    }

    @Override // vda
    public final void e(oca ocaVar, int i) {
        l1f.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        l1f l1fVar = (l1f) this.b;
        l1fVar.h = (od1) ocaVar;
        l1fVar.c();
        r0f.h(l1fVar.g);
        l1fVar.a.a(l1fVar.c.a(l1fVar.g, i), lq7.B3);
        l1f.b(l1fVar);
        l1fVar.e.removeCallbacks(l1fVar.d);
    }

    @Override // vda
    public final /* synthetic */ void h(oca ocaVar) {
        ((l1f) this.b).h = (od1) ocaVar;
    }

    @Override // vda
    public final void j(oca ocaVar, boolean z) {
        l1f.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        l1f l1fVar = (l1f) this.b;
        l1fVar.h = (od1) ocaVar;
        l1fVar.c();
        r0f.h(l1fVar.g);
        cdf b = l1fVar.c.b(l1fVar.g);
        rcf m = scf.m(b.d());
        m.c();
        scf.p((scf) m.b, z);
        b.c();
        edf.p((edf) b.b, (scf) m.a());
        l1fVar.a.a((edf) b.a(), lq7.D3);
        l1f.b(l1fVar);
        l1fVar.e();
    }

    @Override // vda
    public final /* bridge */ /* synthetic */ void l(oca ocaVar, int i) {
        l1f l1fVar = (l1f) this.b;
        l1fVar.h = (od1) ocaVar;
        l1f.a(l1fVar, i);
    }

    @Override // vda
    public final /* bridge */ /* synthetic */ void m(oca ocaVar, int i) {
        l1f l1fVar = (l1f) this.b;
        l1fVar.h = (od1) ocaVar;
        l1f.a(l1fVar, i);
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
                od1.h((od1) ((zed) obj).c, "joinApplication", task);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00c1  */
    @Override // vda
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p(oca ocaVar, String str) {
        t5f t5fVar;
        rg6 rg6Var = l1f.j;
        boolean z = false;
        rg6Var.b("onSessionResuming with sessionId = %s", str);
        l1f l1fVar = (l1f) this.b;
        l1fVar.h = (od1) ocaVar;
        SharedPreferences sharedPreferences = l1fVar.f;
        boolean g = l1fVar.g(str);
        xfd xfdVar = l1fVar.b;
        if (g) {
            rg6Var.b("Use the existing ApplicationAnalyticsSession if it is available and valid.", new Object[0]);
            r0f.h(l1fVar.g);
        } else {
            if (sharedPreferences == null) {
                rg6 rg6Var2 = t5f.k;
            } else {
                t5fVar = new t5f(xfdVar);
                t5fVar.i = sharedPreferences.getBoolean("is_output_switcher_enabled", false);
                if (sharedPreferences.contains("application_id")) {
                    t5fVar.b = sharedPreferences.getString("application_id", "");
                    if (sharedPreferences.contains("receiver_metrics_id")) {
                        t5fVar.c = sharedPreferences.getString("receiver_metrics_id", "");
                        if (sharedPreferences.contains("analytics_session_id")) {
                            t5fVar.d = sharedPreferences.getLong("analytics_session_id", 0L);
                            if (sharedPreferences.contains("event_sequence_number")) {
                                t5fVar.e = sharedPreferences.getInt("event_sequence_number", 0);
                                if (sharedPreferences.contains("receiver_session_id")) {
                                    t5fVar.f = sharedPreferences.getString("receiver_session_id", "");
                                    t5fVar.g = sharedPreferences.getInt("device_capabilities", 0);
                                    t5fVar.h = sharedPreferences.getString("device_model_name", "");
                                    t5fVar.j = sharedPreferences.getInt("analytics_session_start_type", 0);
                                    l1fVar.g = t5fVar;
                                    if (l1fVar.g(str)) {
                                        rg6Var.b("The restored ApplicationAnalyticsSession is not valid, create a new one.", new Object[0]);
                                        t5f t5fVar2 = new t5f(xfdVar);
                                        t5f.l++;
                                        l1fVar.g = t5fVar2;
                                        od1 od1Var = l1fVar.h;
                                        if (od1Var != null && od1Var.g.f) {
                                            z = true;
                                        }
                                        t5fVar2.i = z;
                                        rg6 rg6Var3 = kd1.l;
                                        r0f.e("Must be called from the main thread.");
                                        kd1 kd1Var = kd1.n;
                                        r0f.h(kd1Var);
                                        r0f.e("Must be called from the main thread.");
                                        t5fVar2.b = kd1Var.e.a;
                                        t5f t5fVar3 = l1fVar.g;
                                        r0f.h(t5fVar3);
                                        t5fVar3.f = str;
                                    } else {
                                        rg6Var.b("Use the restored ApplicationAnalyticsSession if it is valid.", new Object[0]);
                                        r0f.h(l1fVar.g);
                                        t5f.l = l1fVar.g.d + 1;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            t5fVar = null;
            l1fVar.g = t5fVar;
            if (l1fVar.g(str)) {
            }
        }
        r0f.h(l1fVar.g);
        cdf b = l1fVar.c.b(l1fVar.g);
        rcf m = scf.m(b.d());
        m.c();
        scf.r((scf) m.b, 10);
        b.e((scf) m.a());
        rcf m2 = scf.m(b.d());
        m2.c();
        scf.p((scf) m2.b, true);
        b.c();
        edf.p((edf) b.b, (scf) m2.a());
        l1fVar.a.a((edf) b.a(), lq7.C3);
    }

    @Override // vda
    public final void q(oca ocaVar, String str) {
        l1f.j.b("onSessionStarted with sessionId = %s", str);
        l1f l1fVar = (l1f) this.b;
        l1fVar.h = (od1) ocaVar;
        l1fVar.c();
        t5f t5fVar = l1fVar.g;
        t5fVar.f = str;
        l1fVar.a.a((edf) l1fVar.c.b(t5fVar).a(), lq7.y3);
        l1f.b(l1fVar);
        l1fVar.e();
    }

    public /* synthetic */ a8e(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
