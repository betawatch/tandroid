// default package

import android.content.SharedPreferences;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class mhe implements bf9, ofa, OnCompleteListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mhe(id4 id4Var, String[] strArr) {
        this.a = (byte) 0;
        this.b = strArr;
    }

    @Override // ofa
    public final /* bridge */ /* synthetic */ void a(hea heaVar, int i) {
        l3f l3fVar = (l3f) this.b;
        l3fVar.h = (me1) heaVar;
        l3f.a(l3fVar, i);
    }

    @Override // bf9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                j3f j3fVar = new j3f((TaskCompletionSource) obj2, (byte) 0);
                xid xidVar = (xid) ((mgf) obj).k();
                Parcel R = xidVar.R();
                srd.d(R, j3fVar);
                R.writeStringArray((String[]) obj3);
                xidVar.W(R, 5);
                break;
            case 1:
                zxe zxeVar = new zxe((TaskCompletionSource) obj2, b2);
                x9e x9eVar = (x9e) ((hbf) obj).k();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i = hsd.a;
                obtain.writeStrongBinder(zxeVar);
                obtain.writeInt(1);
                ((it5) obj3).writeToParcel(obtain, 0);
                x9eVar.a(obtain, 1);
                break;
            default:
                mv5 mv5Var = new mv5((TaskCompletionSource) obj2, (byte) 1);
                gn5 gn5Var = (gn5) ((vp5) obj).k();
                uo uoVar = new uo(new sr2(-1, -1, 0, true), false);
                uoVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = zrd.a;
                obtain2.writeStrongBinder(mv5Var);
                zrd.b(obtain2, (GetCredentialRequest) obj3);
                zrd.b(obtain2, uoVar);
                ((en5) gn5Var).a(obtain2, 1);
                break;
        }
    }

    @Override // ofa
    public final void b(hea heaVar) {
        ii6 ii6Var = l3f.j;
        ii6Var.b("onSessionStarting", new Object[0]);
        l3f l3fVar = (l3f) this.b;
        l3fVar.h = (me1) heaVar;
        if (l3fVar.g != null) {
            Log.w(ii6Var.a, ii6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        l3fVar.d();
        mbf mbfVar = l3fVar.c;
        u7f u7fVar = l3fVar.g;
        eff b = mbfVar.b(u7fVar);
        if (u7fVar.j == 1) {
            tef m = uef.m(b.d());
            m.c();
            uef.r((uef) m.b, 17);
            b.e((uef) m.a());
        }
        l3fVar.a.a((gff) b.a(), ds7.x3);
    }

    @Override // ofa
    public final void c(hea heaVar, int i) {
        l3f.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        l3f l3fVar = (l3f) this.b;
        l3fVar.h = (me1) heaVar;
        l3fVar.c();
        u2f.h(l3fVar.g);
        l3fVar.a.a(l3fVar.c.a(l3fVar.g, i), ds7.B3);
        l3f.b(l3fVar);
        l3fVar.e.removeCallbacks(l3fVar.d);
    }

    @Override // ofa
    public final /* synthetic */ void d(hea heaVar) {
        ((l3f) this.b).h = (me1) heaVar;
    }

    @Override // ofa
    public final void f(hea heaVar, boolean z) {
        l3f.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        l3f l3fVar = (l3f) this.b;
        l3fVar.h = (me1) heaVar;
        l3fVar.c();
        u2f.h(l3fVar.g);
        eff b = l3fVar.c.b(l3fVar.g);
        tef m = uef.m(b.d());
        m.c();
        uef.p((uef) m.b, z);
        b.c();
        gff.p((gff) b.b, (uef) m.a());
        l3fVar.a.a((gff) b.a(), ds7.D3);
        l3f.b(l3fVar);
        l3fVar.e();
    }

    @Override // ofa
    public final /* bridge */ /* synthetic */ void j(hea heaVar, int i) {
        l3f l3fVar = (l3f) this.b;
        l3fVar.h = (me1) heaVar;
        l3f.a(l3fVar, i);
    }

    @Override // ofa
    public final /* bridge */ /* synthetic */ void k(hea heaVar, int i) {
        l3f l3fVar = (l3f) this.b;
        l3fVar.h = (me1) heaVar;
        l3f.a(l3fVar, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00c1  */
    @Override // ofa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(hea heaVar, String str) {
        u7f u7fVar;
        ii6 ii6Var = l3f.j;
        boolean z = false;
        ii6Var.b("onSessionResuming with sessionId = %s", str);
        l3f l3fVar = (l3f) this.b;
        l3fVar.h = (me1) heaVar;
        SharedPreferences sharedPreferences = l3fVar.f;
        boolean g = l3fVar.g(str);
        zhd zhdVar = l3fVar.b;
        if (g) {
            ii6Var.b("Use the existing ApplicationAnalyticsSession if it is available and valid.", new Object[0]);
            u2f.h(l3fVar.g);
        } else {
            if (sharedPreferences == null) {
                ii6 ii6Var2 = u7f.k;
            } else {
                u7fVar = new u7f(zhdVar);
                u7fVar.i = sharedPreferences.getBoolean("is_output_switcher_enabled", false);
                if (sharedPreferences.contains("application_id")) {
                    u7fVar.b = sharedPreferences.getString("application_id", "");
                    if (sharedPreferences.contains("receiver_metrics_id")) {
                        u7fVar.c = sharedPreferences.getString("receiver_metrics_id", "");
                        if (sharedPreferences.contains("analytics_session_id")) {
                            u7fVar.d = sharedPreferences.getLong("analytics_session_id", 0L);
                            if (sharedPreferences.contains("event_sequence_number")) {
                                u7fVar.e = sharedPreferences.getInt("event_sequence_number", 0);
                                if (sharedPreferences.contains("receiver_session_id")) {
                                    u7fVar.f = sharedPreferences.getString("receiver_session_id", "");
                                    u7fVar.g = sharedPreferences.getInt("device_capabilities", 0);
                                    u7fVar.h = sharedPreferences.getString("device_model_name", "");
                                    u7fVar.j = sharedPreferences.getInt("analytics_session_start_type", 0);
                                    l3fVar.g = u7fVar;
                                    if (l3fVar.g(str)) {
                                        ii6Var.b("The restored ApplicationAnalyticsSession is not valid, create a new one.", new Object[0]);
                                        u7f u7fVar2 = new u7f(zhdVar);
                                        u7f.l++;
                                        l3fVar.g = u7fVar2;
                                        me1 me1Var = l3fVar.h;
                                        if (me1Var != null && me1Var.g.f) {
                                            z = true;
                                        }
                                        u7fVar2.i = z;
                                        ii6 ii6Var3 = ie1.l;
                                        u2f.e("Must be called from the main thread.");
                                        ie1 ie1Var = ie1.n;
                                        u2f.h(ie1Var);
                                        u2f.e("Must be called from the main thread.");
                                        u7fVar2.b = ie1Var.e.a;
                                        u7f u7fVar3 = l3fVar.g;
                                        u2f.h(u7fVar3);
                                        u7fVar3.f = str;
                                    } else {
                                        ii6Var.b("Use the restored ApplicationAnalyticsSession if it is valid.", new Object[0]);
                                        u2f.h(l3fVar.g);
                                        u7f.l = l3fVar.g.d + 1;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            u7fVar = null;
            l3fVar.g = u7fVar;
            if (l3fVar.g(str)) {
            }
        }
        u2f.h(l3fVar.g);
        eff b = l3fVar.c.b(l3fVar.g);
        tef m = uef.m(b.d());
        m.c();
        uef.r((uef) m.b, 10);
        b.e((uef) m.a());
        tef m2 = uef.m(b.d());
        m2.c();
        uef.p((uef) m2.b, true);
        b.c();
        gff.p((gff) b.b, (uef) m2.a());
        l3fVar.a.a((gff) b.a(), ds7.C3);
    }

    @Override // ofa
    public final void o(hea heaVar, String str) {
        l3f.j.b("onSessionStarted with sessionId = %s", str);
        l3f l3fVar = (l3f) this.b;
        l3fVar.h = (me1) heaVar;
        l3fVar.c();
        u7f u7fVar = l3fVar.g;
        u7fVar.f = str;
        l3fVar.a.a((gff) l3fVar.c.b(u7fVar).a(), ds7.y3);
        l3f.b(l3fVar);
        l3fVar.e();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        me1.h((me1) ((bhd) this.b).c, "joinApplication", task);
    }

    public /* synthetic */ mhe(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
