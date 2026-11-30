// default package

import android.content.SharedPreferences;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class rde implements ac9, pca, OnCompleteListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rde(mb4 mb4Var, String[] strArr) {
        this.a = (byte) 0;
        this.b = strArr;
    }

    @Override // pca
    public final /* synthetic */ void B(iba ibaVar) {
        ((sze) this.b).h = (od1) ibaVar;
    }

    @Override // pca
    public final void C(iba ibaVar, boolean z) {
        sze.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        sze szeVar = (sze) this.b;
        szeVar.h = (od1) ibaVar;
        szeVar.c();
        vye.h(szeVar.g);
        kbf b = szeVar.c.b(szeVar.g);
        yaf m = zaf.m(b.d());
        m.c();
        zaf.p((zaf) m.b, z);
        b.c();
        mbf.p((mbf) b.b, (zaf) m.a());
        szeVar.a.a((mbf) b.a(), ep7.D3);
        sze.b(szeVar);
        szeVar.e();
    }

    @Override // pca
    public final /* bridge */ /* synthetic */ void D(iba ibaVar, int i) {
        sze szeVar = (sze) this.b;
        szeVar.h = (od1) ibaVar;
        sze.a(szeVar, i);
    }

    @Override // pca
    public final /* bridge */ /* synthetic */ void J(iba ibaVar, int i) {
        sze szeVar = (sze) this.b;
        szeVar.h = (od1) ibaVar;
        sze.a(szeVar, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00c1  */
    @Override // pca
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N(iba ibaVar, String str) {
        b4f b4fVar;
        mf6 mf6Var = sze.j;
        boolean z = false;
        mf6Var.b("onSessionResuming with sessionId = %s", str);
        sze szeVar = (sze) this.b;
        szeVar.h = (od1) ibaVar;
        SharedPreferences sharedPreferences = szeVar.f;
        boolean g = szeVar.g(str);
        fed fedVar = szeVar.b;
        if (g) {
            mf6Var.b("Use the existing ApplicationAnalyticsSession if it is available and valid.", new Object[0]);
            vye.h(szeVar.g);
        } else {
            if (sharedPreferences == null) {
                mf6 mf6Var2 = b4f.k;
            } else {
                b4fVar = new b4f(fedVar);
                b4fVar.i = sharedPreferences.getBoolean("is_output_switcher_enabled", false);
                if (sharedPreferences.contains("application_id")) {
                    b4fVar.b = sharedPreferences.getString("application_id", "");
                    if (sharedPreferences.contains("receiver_metrics_id")) {
                        b4fVar.c = sharedPreferences.getString("receiver_metrics_id", "");
                        if (sharedPreferences.contains("analytics_session_id")) {
                            b4fVar.d = sharedPreferences.getLong("analytics_session_id", 0L);
                            if (sharedPreferences.contains("event_sequence_number")) {
                                b4fVar.e = sharedPreferences.getInt("event_sequence_number", 0);
                                if (sharedPreferences.contains("receiver_session_id")) {
                                    b4fVar.f = sharedPreferences.getString("receiver_session_id", "");
                                    b4fVar.g = sharedPreferences.getInt("device_capabilities", 0);
                                    b4fVar.h = sharedPreferences.getString("device_model_name", "");
                                    b4fVar.j = sharedPreferences.getInt("analytics_session_start_type", 0);
                                    szeVar.g = b4fVar;
                                    if (szeVar.g(str)) {
                                        mf6Var.b("The restored ApplicationAnalyticsSession is not valid, create a new one.", new Object[0]);
                                        b4f b4fVar2 = new b4f(fedVar);
                                        b4f.l++;
                                        szeVar.g = b4fVar2;
                                        od1 od1Var = szeVar.h;
                                        if (od1Var != null && od1Var.g.f) {
                                            z = true;
                                        }
                                        b4fVar2.i = z;
                                        mf6 mf6Var3 = kd1.l;
                                        vye.e("Must be called from the main thread.");
                                        kd1 kd1Var = kd1.n;
                                        vye.h(kd1Var);
                                        vye.e("Must be called from the main thread.");
                                        b4fVar2.b = kd1Var.e.a;
                                        b4f b4fVar3 = szeVar.g;
                                        vye.h(b4fVar3);
                                        b4fVar3.f = str;
                                    } else {
                                        mf6Var.b("Use the restored ApplicationAnalyticsSession if it is valid.", new Object[0]);
                                        vye.h(szeVar.g);
                                        b4f.l = szeVar.g.d + 1;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            b4fVar = null;
            szeVar.g = b4fVar;
            if (szeVar.g(str)) {
            }
        }
        vye.h(szeVar.g);
        kbf b = szeVar.c.b(szeVar.g);
        yaf m = zaf.m(b.d());
        m.c();
        zaf.r((zaf) m.b, 10);
        b.e((zaf) m.a());
        yaf m2 = zaf.m(b.d());
        m2.c();
        zaf.p((zaf) m2.b, true);
        b.c();
        mbf.p((mbf) b.b, (zaf) m2.a());
        szeVar.a.a((mbf) b.a(), ep7.C3);
    }

    @Override // pca
    public final void P(iba ibaVar, String str) {
        sze.j.b("onSessionStarted with sessionId = %s", str);
        sze szeVar = (sze) this.b;
        szeVar.h = (od1) ibaVar;
        szeVar.c();
        b4f b4fVar = szeVar.g;
        b4fVar.f = str;
        szeVar.a.a((mbf) szeVar.c.b(b4fVar).a(), ep7.y3);
        sze.b(szeVar);
        szeVar.e();
    }

    @Override // ac9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                qze qzeVar = new qze((TaskCompletionSource) obj2, (byte) 0);
                dfd dfdVar = (dfd) ((scf) obj).k();
                Parcel R = dfdVar.R();
                xnd.d(R, qzeVar);
                R.writeStringArray((String[]) obj3);
                dfdVar.W(R, 5);
                break;
            case 1:
                gue gueVar = new gue((TaskCompletionSource) obj2, b2);
                c6e c6eVar = (c6e) ((n7f) obj).k();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i = mod.a;
                obtain.writeStrongBinder(gueVar);
                obtain.writeInt(1);
                ((oq5) obj3).writeToParcel(obtain, 0);
                c6eVar.a(obtain, 1);
                break;
            default:
                ss5 ss5Var = new ss5((TaskCompletionSource) obj2, (byte) 1);
                lk5 lk5Var = (lk5) ((bn5) obj).k();
                ho hoVar = new ho(new lq2(-1, -1, 0, true), false);
                hoVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = eod.a;
                obtain2.writeStrongBinder(ss5Var);
                eod.b(obtain2, (GetCredentialRequest) obj3);
                eod.b(obtain2, hoVar);
                ((jk5) lk5Var).a(obtain2, 1);
                break;
        }
    }

    @Override // pca
    public final /* bridge */ /* synthetic */ void m(iba ibaVar, int i) {
        sze szeVar = (sze) this.b;
        szeVar.h = (od1) ibaVar;
        sze.a(szeVar, i);
    }

    @Override // pca
    public final void n(iba ibaVar) {
        mf6 mf6Var = sze.j;
        mf6Var.b("onSessionStarting", new Object[0]);
        sze szeVar = (sze) this.b;
        szeVar.h = (od1) ibaVar;
        if (szeVar.g != null) {
            Log.w(mf6Var.a, mf6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        szeVar.d();
        s7f s7fVar = szeVar.c;
        b4f b4fVar = szeVar.g;
        kbf b = s7fVar.b(b4fVar);
        if (b4fVar.j == 1) {
            yaf m = zaf.m(b.d());
            m.c();
            zaf.r((zaf) m.b, 17);
            b.e((zaf) m.a());
        }
        szeVar.a.a((mbf) b.a(), ep7.x3);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        od1.h((od1) ((hdd) this.b).c, "joinApplication", task);
    }

    @Override // pca
    public final void p(iba ibaVar, int i) {
        sze.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        sze szeVar = (sze) this.b;
        szeVar.h = (od1) ibaVar;
        szeVar.c();
        vye.h(szeVar.g);
        szeVar.a.a(szeVar.c.a(szeVar.g, i), ep7.B3);
        sze.b(szeVar);
        szeVar.e.removeCallbacks(szeVar.d);
    }

    public /* synthetic */ rde(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
