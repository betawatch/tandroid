// default package

import android.content.SharedPreferences;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class mhe implements cf9, pfa, OnCompleteListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mhe(jd4 jd4Var, String[] strArr) {
        this.a = (byte) 0;
        this.b = strArr;
    }

    @Override // pfa
    public final /* bridge */ /* synthetic */ void a(iea ieaVar, int i) {
        l3f l3fVar = (l3f) this.b;
        l3fVar.h = (ne1) ieaVar;
        l3f.a(l3fVar, i);
    }

    @Override // cf9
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
                ((kt5) obj3).writeToParcel(obtain, 0);
                x9eVar.a(obtain, 1);
                break;
            default:
                ov5 ov5Var = new ov5((TaskCompletionSource) obj2, (byte) 1);
                in5 in5Var = (in5) ((xp5) obj).k();
                vo voVar = new vo(new tr2(-1, -1, 0, true), false);
                voVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = zrd.a;
                obtain2.writeStrongBinder(ov5Var);
                zrd.b(obtain2, (GetCredentialRequest) obj3);
                zrd.b(obtain2, voVar);
                ((gn5) in5Var).a(obtain2, 1);
                break;
        }
    }

    @Override // pfa
    public final void b(iea ieaVar) {
        ki6 ki6Var = l3f.j;
        ki6Var.b("onSessionStarting", new Object[0]);
        l3f l3fVar = (l3f) this.b;
        l3fVar.h = (ne1) ieaVar;
        if (l3fVar.g != null) {
            Log.w(ki6Var.a, ki6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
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
        l3fVar.a.a((gff) b.a(), es7.x3);
    }

    @Override // pfa
    public final void c(iea ieaVar, int i) {
        l3f.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        l3f l3fVar = (l3f) this.b;
        l3fVar.h = (ne1) ieaVar;
        l3fVar.c();
        u2f.h(l3fVar.g);
        l3fVar.a.a(l3fVar.c.a(l3fVar.g, i), es7.B3);
        l3f.b(l3fVar);
        l3fVar.e.removeCallbacks(l3fVar.d);
    }

    @Override // pfa
    public final /* synthetic */ void d(iea ieaVar) {
        ((l3f) this.b).h = (ne1) ieaVar;
    }

    @Override // pfa
    public final void f(iea ieaVar, boolean z) {
        l3f.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        l3f l3fVar = (l3f) this.b;
        l3fVar.h = (ne1) ieaVar;
        l3fVar.c();
        u2f.h(l3fVar.g);
        eff b = l3fVar.c.b(l3fVar.g);
        tef m = uef.m(b.d());
        m.c();
        uef.p((uef) m.b, z);
        b.c();
        gff.p((gff) b.b, (uef) m.a());
        l3fVar.a.a((gff) b.a(), es7.D3);
        l3f.b(l3fVar);
        l3fVar.e();
    }

    @Override // pfa
    public final /* bridge */ /* synthetic */ void j(iea ieaVar, int i) {
        l3f l3fVar = (l3f) this.b;
        l3fVar.h = (ne1) ieaVar;
        l3f.a(l3fVar, i);
    }

    @Override // pfa
    public final /* bridge */ /* synthetic */ void k(iea ieaVar, int i) {
        l3f l3fVar = (l3f) this.b;
        l3fVar.h = (ne1) ieaVar;
        l3f.a(l3fVar, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00c1  */
    @Override // pfa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(iea ieaVar, String str) {
        u7f u7fVar;
        ki6 ki6Var = l3f.j;
        boolean z = false;
        ki6Var.b("onSessionResuming with sessionId = %s", str);
        l3f l3fVar = (l3f) this.b;
        l3fVar.h = (ne1) ieaVar;
        SharedPreferences sharedPreferences = l3fVar.f;
        boolean g = l3fVar.g(str);
        zhd zhdVar = l3fVar.b;
        if (g) {
            ki6Var.b("Use the existing ApplicationAnalyticsSession if it is available and valid.", new Object[0]);
            u2f.h(l3fVar.g);
        } else {
            if (sharedPreferences == null) {
                ki6 ki6Var2 = u7f.k;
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
                                        ki6Var.b("The restored ApplicationAnalyticsSession is not valid, create a new one.", new Object[0]);
                                        u7f u7fVar2 = new u7f(zhdVar);
                                        u7f.l++;
                                        l3fVar.g = u7fVar2;
                                        ne1 ne1Var = l3fVar.h;
                                        if (ne1Var != null && ne1Var.g.f) {
                                            z = true;
                                        }
                                        u7fVar2.i = z;
                                        ki6 ki6Var3 = je1.l;
                                        u2f.e("Must be called from the main thread.");
                                        je1 je1Var = je1.n;
                                        u2f.h(je1Var);
                                        u2f.e("Must be called from the main thread.");
                                        u7fVar2.b = je1Var.e.a;
                                        u7f u7fVar3 = l3fVar.g;
                                        u2f.h(u7fVar3);
                                        u7fVar3.f = str;
                                    } else {
                                        ki6Var.b("Use the restored ApplicationAnalyticsSession if it is valid.", new Object[0]);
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
        l3fVar.a.a((gff) b.a(), es7.C3);
    }

    @Override // pfa
    public final void o(iea ieaVar, String str) {
        l3f.j.b("onSessionStarted with sessionId = %s", str);
        l3f l3fVar = (l3f) this.b;
        l3fVar.h = (ne1) ieaVar;
        l3fVar.c();
        u7f u7fVar = l3fVar.g;
        u7fVar.f = str;
        l3fVar.a.a((gff) l3fVar.c.b(u7fVar).a(), es7.y3);
        l3f.b(l3fVar);
        l3fVar.e();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        ne1.h((ne1) ((bhd) this.b).c, "joinApplication", task);
    }

    public /* synthetic */ mhe(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
