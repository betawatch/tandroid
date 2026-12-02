// default package

import android.content.SharedPreferences;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class nhe implements cf9, pfa, OnCompleteListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nhe(jd4 jd4Var, String[] strArr) {
        this.a = (byte) 0;
        this.b = strArr;
    }

    @Override // pfa
    public final /* bridge */ /* synthetic */ void a(iea ieaVar, int i) {
        m3f m3fVar = (m3f) this.b;
        m3fVar.h = (me1) ieaVar;
        m3f.a(m3fVar, i);
    }

    @Override // cf9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                k3f k3fVar = new k3f((TaskCompletionSource) obj2, (byte) 0);
                yid yidVar = (yid) ((ngf) obj).k();
                Parcel R = yidVar.R();
                trd.d(R, k3fVar);
                R.writeStringArray((String[]) obj3);
                yidVar.W(R, 5);
                break;
            case 1:
                aye ayeVar = new aye((TaskCompletionSource) obj2, b2);
                y9e y9eVar = (y9e) ((ibf) obj).k();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i = isd.a;
                obtain.writeStrongBinder(ayeVar);
                obtain.writeInt(1);
                ((jt5) obj3).writeToParcel(obtain, 0);
                y9eVar.a(obtain, 1);
                break;
            default:
                nv5 nv5Var = new nv5((TaskCompletionSource) obj2, (byte) 1);
                hn5 hn5Var = (hn5) ((wp5) obj).k();
                uo uoVar = new uo(new sr2(-1, -1, 0, true), false);
                uoVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = asd.a;
                obtain2.writeStrongBinder(nv5Var);
                asd.b(obtain2, (GetCredentialRequest) obj3);
                asd.b(obtain2, uoVar);
                ((fn5) hn5Var).a(obtain2, 1);
                break;
        }
    }

    @Override // pfa
    public final void b(iea ieaVar) {
        ji6 ji6Var = m3f.j;
        ji6Var.b("onSessionStarting", new Object[0]);
        m3f m3fVar = (m3f) this.b;
        m3fVar.h = (me1) ieaVar;
        if (m3fVar.g != null) {
            Log.w(ji6Var.a, ji6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        m3fVar.d();
        nbf nbfVar = m3fVar.c;
        v7f v7fVar = m3fVar.g;
        fff b = nbfVar.b(v7fVar);
        if (v7fVar.j == 1) {
            uef m = vef.m(b.d());
            m.c();
            vef.r((vef) m.b, 17);
            b.e((vef) m.a());
        }
        m3fVar.a.a((hff) b.a(), es7.x3);
    }

    @Override // pfa
    public final void c(iea ieaVar, int i) {
        m3f.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        m3f m3fVar = (m3f) this.b;
        m3fVar.h = (me1) ieaVar;
        m3fVar.c();
        v2f.h(m3fVar.g);
        m3fVar.a.a(m3fVar.c.a(m3fVar.g, i), es7.B3);
        m3f.b(m3fVar);
        m3fVar.e.removeCallbacks(m3fVar.d);
    }

    @Override // pfa
    public final /* synthetic */ void d(iea ieaVar) {
        ((m3f) this.b).h = (me1) ieaVar;
    }

    @Override // pfa
    public final void f(iea ieaVar, boolean z) {
        m3f.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        m3f m3fVar = (m3f) this.b;
        m3fVar.h = (me1) ieaVar;
        m3fVar.c();
        v2f.h(m3fVar.g);
        fff b = m3fVar.c.b(m3fVar.g);
        uef m = vef.m(b.d());
        m.c();
        vef.p((vef) m.b, z);
        b.c();
        hff.p((hff) b.b, (vef) m.a());
        m3fVar.a.a((hff) b.a(), es7.D3);
        m3f.b(m3fVar);
        m3fVar.e();
    }

    @Override // pfa
    public final /* bridge */ /* synthetic */ void j(iea ieaVar, int i) {
        m3f m3fVar = (m3f) this.b;
        m3fVar.h = (me1) ieaVar;
        m3f.a(m3fVar, i);
    }

    @Override // pfa
    public final /* bridge */ /* synthetic */ void k(iea ieaVar, int i) {
        m3f m3fVar = (m3f) this.b;
        m3fVar.h = (me1) ieaVar;
        m3f.a(m3fVar, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00c1  */
    @Override // pfa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(iea ieaVar, String str) {
        v7f v7fVar;
        ji6 ji6Var = m3f.j;
        boolean z = false;
        ji6Var.b("onSessionResuming with sessionId = %s", str);
        m3f m3fVar = (m3f) this.b;
        m3fVar.h = (me1) ieaVar;
        SharedPreferences sharedPreferences = m3fVar.f;
        boolean g = m3fVar.g(str);
        aid aidVar = m3fVar.b;
        if (g) {
            ji6Var.b("Use the existing ApplicationAnalyticsSession if it is available and valid.", new Object[0]);
            v2f.h(m3fVar.g);
        } else {
            if (sharedPreferences == null) {
                ji6 ji6Var2 = v7f.k;
            } else {
                v7fVar = new v7f(aidVar);
                v7fVar.i = sharedPreferences.getBoolean("is_output_switcher_enabled", false);
                if (sharedPreferences.contains("application_id")) {
                    v7fVar.b = sharedPreferences.getString("application_id", "");
                    if (sharedPreferences.contains("receiver_metrics_id")) {
                        v7fVar.c = sharedPreferences.getString("receiver_metrics_id", "");
                        if (sharedPreferences.contains("analytics_session_id")) {
                            v7fVar.d = sharedPreferences.getLong("analytics_session_id", 0L);
                            if (sharedPreferences.contains("event_sequence_number")) {
                                v7fVar.e = sharedPreferences.getInt("event_sequence_number", 0);
                                if (sharedPreferences.contains("receiver_session_id")) {
                                    v7fVar.f = sharedPreferences.getString("receiver_session_id", "");
                                    v7fVar.g = sharedPreferences.getInt("device_capabilities", 0);
                                    v7fVar.h = sharedPreferences.getString("device_model_name", "");
                                    v7fVar.j = sharedPreferences.getInt("analytics_session_start_type", 0);
                                    m3fVar.g = v7fVar;
                                    if (m3fVar.g(str)) {
                                        ji6Var.b("The restored ApplicationAnalyticsSession is not valid, create a new one.", new Object[0]);
                                        v7f v7fVar2 = new v7f(aidVar);
                                        v7f.l++;
                                        m3fVar.g = v7fVar2;
                                        me1 me1Var = m3fVar.h;
                                        if (me1Var != null && me1Var.g.f) {
                                            z = true;
                                        }
                                        v7fVar2.i = z;
                                        ji6 ji6Var3 = ie1.l;
                                        v2f.e("Must be called from the main thread.");
                                        ie1 ie1Var = ie1.n;
                                        v2f.h(ie1Var);
                                        v2f.e("Must be called from the main thread.");
                                        v7fVar2.b = ie1Var.e.a;
                                        v7f v7fVar3 = m3fVar.g;
                                        v2f.h(v7fVar3);
                                        v7fVar3.f = str;
                                    } else {
                                        ji6Var.b("Use the restored ApplicationAnalyticsSession if it is valid.", new Object[0]);
                                        v2f.h(m3fVar.g);
                                        v7f.l = m3fVar.g.d + 1;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            v7fVar = null;
            m3fVar.g = v7fVar;
            if (m3fVar.g(str)) {
            }
        }
        v2f.h(m3fVar.g);
        fff b = m3fVar.c.b(m3fVar.g);
        uef m = vef.m(b.d());
        m.c();
        vef.r((vef) m.b, 10);
        b.e((vef) m.a());
        uef m2 = vef.m(b.d());
        m2.c();
        vef.p((vef) m2.b, true);
        b.c();
        hff.p((hff) b.b, (vef) m2.a());
        m3fVar.a.a((hff) b.a(), es7.C3);
    }

    @Override // pfa
    public final void o(iea ieaVar, String str) {
        m3f.j.b("onSessionStarted with sessionId = %s", str);
        m3f m3fVar = (m3f) this.b;
        m3fVar.h = (me1) ieaVar;
        m3fVar.c();
        v7f v7fVar = m3fVar.g;
        v7fVar.f = str;
        m3fVar.a.a((hff) m3fVar.c.b(v7fVar).a(), es7.y3);
        m3f.b(m3fVar);
        m3fVar.e();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        me1.h((me1) ((chd) this.b).c, "joinApplication", task);
    }

    public /* synthetic */ nhe(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
