// default package

import android.content.SharedPreferences;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class hje implements rg9, hha, OnCompleteListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hje(wd4 wd4Var, String[] strArr) {
        this.a = (byte) 0;
        this.b = strArr;
    }

    @Override // hha
    public final /* bridge */ /* synthetic */ void a(aga agaVar, int i) {
        g5f g5fVar = (g5f) this.b;
        g5fVar.h = (se1) agaVar;
        g5f.a(g5fVar, i);
    }

    @Override // rg9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                e5f e5fVar = new e5f((TaskCompletionSource) obj2, (byte) 0);
                skd skdVar = (skd) ((hif) obj).k();
                Parcel R = skdVar.R();
                ntd.d(R, e5fVar);
                R.writeStringArray((String[]) obj3);
                skdVar.W(R, 5);
                break;
            case 1:
                uze uzeVar = new uze((TaskCompletionSource) obj2, b2);
                sbe sbeVar = (sbe) ((cdf) obj).k();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i = cud.a;
                obtain.writeStrongBinder(uzeVar);
                obtain.writeInt(1);
                ((yt5) obj3).writeToParcel(obtain, 0);
                sbeVar.a(obtain, 1);
                break;
            default:
                bw5 bw5Var = new bw5((TaskCompletionSource) obj2, (byte) 1);
                vn5 vn5Var = (vn5) ((lq5) obj).k();
                ap apVar = new ap(new xr2(-1, -1, 0, true), false);
                apVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = utd.a;
                obtain2.writeStrongBinder(bw5Var);
                utd.b(obtain2, (GetCredentialRequest) obj3);
                utd.b(obtain2, apVar);
                ((tn5) vn5Var).a(obtain2, 1);
                break;
        }
    }

    @Override // hha
    public final void b(aga agaVar) {
        zi6 zi6Var = g5f.j;
        zi6Var.b("onSessionStarting", new Object[0]);
        g5f g5fVar = (g5f) this.b;
        g5fVar.h = (se1) agaVar;
        if (g5fVar.g != null) {
            Log.w(zi6Var.a, zi6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        g5fVar.d();
        hdf hdfVar = g5fVar.c;
        p9f p9fVar = g5fVar.g;
        ahf b = hdfVar.b(p9fVar);
        if (p9fVar.j == 1) {
            ogf m = pgf.m(b.d());
            m.c();
            pgf.r((pgf) m.b, 17);
            b.e((pgf) m.a());
        }
        g5fVar.a.a((chf) b.a(), yt7.x3);
    }

    @Override // hha
    public final void d(aga agaVar, int i) {
        g5f.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        g5f g5fVar = (g5f) this.b;
        g5fVar.h = (se1) agaVar;
        g5fVar.c();
        r4f.h(g5fVar.g);
        g5fVar.a.a(g5fVar.c.a(g5fVar.g, i), yt7.B3);
        g5f.b(g5fVar);
        g5fVar.e.removeCallbacks(g5fVar.d);
    }

    @Override // hha
    public final /* synthetic */ void e(aga agaVar) {
        ((g5f) this.b).h = (se1) agaVar;
    }

    @Override // hha
    public final void f(aga agaVar, boolean z) {
        g5f.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        g5f g5fVar = (g5f) this.b;
        g5fVar.h = (se1) agaVar;
        g5fVar.c();
        r4f.h(g5fVar.g);
        ahf b = g5fVar.c.b(g5fVar.g);
        ogf m = pgf.m(b.d());
        m.c();
        pgf.p((pgf) m.b, z);
        b.c();
        chf.p((chf) b.b, (pgf) m.a());
        g5fVar.a.a((chf) b.a(), yt7.D3);
        g5f.b(g5fVar);
        g5fVar.e();
    }

    @Override // hha
    public final /* bridge */ /* synthetic */ void g(aga agaVar, int i) {
        g5f g5fVar = (g5f) this.b;
        g5fVar.h = (se1) agaVar;
        g5f.a(g5fVar, i);
    }

    @Override // hha
    public final /* bridge */ /* synthetic */ void k(aga agaVar, int i) {
        g5f g5fVar = (g5f) this.b;
        g5fVar.h = (se1) agaVar;
        g5f.a(g5fVar, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00c1  */
    @Override // hha
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(aga agaVar, String str) {
        p9f p9fVar;
        zi6 zi6Var = g5f.j;
        boolean z = false;
        zi6Var.b("onSessionResuming with sessionId = %s", str);
        g5f g5fVar = (g5f) this.b;
        g5fVar.h = (se1) agaVar;
        SharedPreferences sharedPreferences = g5fVar.f;
        boolean g = g5fVar.g(str);
        ujd ujdVar = g5fVar.b;
        if (g) {
            zi6Var.b("Use the existing ApplicationAnalyticsSession if it is available and valid.", new Object[0]);
            r4f.h(g5fVar.g);
        } else {
            if (sharedPreferences == null) {
                zi6 zi6Var2 = p9f.k;
            } else {
                p9fVar = new p9f(ujdVar);
                p9fVar.i = sharedPreferences.getBoolean("is_output_switcher_enabled", false);
                if (sharedPreferences.contains("application_id")) {
                    p9fVar.b = sharedPreferences.getString("application_id", "");
                    if (sharedPreferences.contains("receiver_metrics_id")) {
                        p9fVar.c = sharedPreferences.getString("receiver_metrics_id", "");
                        if (sharedPreferences.contains("analytics_session_id")) {
                            p9fVar.d = sharedPreferences.getLong("analytics_session_id", 0L);
                            if (sharedPreferences.contains("event_sequence_number")) {
                                p9fVar.e = sharedPreferences.getInt("event_sequence_number", 0);
                                if (sharedPreferences.contains("receiver_session_id")) {
                                    p9fVar.f = sharedPreferences.getString("receiver_session_id", "");
                                    p9fVar.g = sharedPreferences.getInt("device_capabilities", 0);
                                    p9fVar.h = sharedPreferences.getString("device_model_name", "");
                                    p9fVar.j = sharedPreferences.getInt("analytics_session_start_type", 0);
                                    g5fVar.g = p9fVar;
                                    if (g5fVar.g(str)) {
                                        zi6Var.b("The restored ApplicationAnalyticsSession is not valid, create a new one.", new Object[0]);
                                        p9f p9fVar2 = new p9f(ujdVar);
                                        p9f.l++;
                                        g5fVar.g = p9fVar2;
                                        se1 se1Var = g5fVar.h;
                                        if (se1Var != null && se1Var.g.f) {
                                            z = true;
                                        }
                                        p9fVar2.i = z;
                                        zi6 zi6Var3 = oe1.l;
                                        r4f.e("Must be called from the main thread.");
                                        oe1 oe1Var = oe1.n;
                                        r4f.h(oe1Var);
                                        r4f.e("Must be called from the main thread.");
                                        p9fVar2.b = oe1Var.e.a;
                                        p9f p9fVar3 = g5fVar.g;
                                        r4f.h(p9fVar3);
                                        p9fVar3.f = str;
                                    } else {
                                        zi6Var.b("Use the restored ApplicationAnalyticsSession if it is valid.", new Object[0]);
                                        r4f.h(g5fVar.g);
                                        p9f.l = g5fVar.g.d + 1;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            p9fVar = null;
            g5fVar.g = p9fVar;
            if (g5fVar.g(str)) {
            }
        }
        r4f.h(g5fVar.g);
        ahf b = g5fVar.c.b(g5fVar.g);
        ogf m = pgf.m(b.d());
        m.c();
        pgf.r((pgf) m.b, 10);
        b.e((pgf) m.a());
        ogf m2 = pgf.m(b.d());
        m2.c();
        pgf.p((pgf) m2.b, true);
        b.c();
        chf.p((chf) b.b, (pgf) m2.a());
        g5fVar.a.a((chf) b.a(), yt7.C3);
    }

    @Override // hha
    public final void m(aga agaVar, String str) {
        g5f.j.b("onSessionStarted with sessionId = %s", str);
        g5f g5fVar = (g5f) this.b;
        g5fVar.h = (se1) agaVar;
        g5fVar.c();
        p9f p9fVar = g5fVar.g;
        p9fVar.f = str;
        g5fVar.a.a((chf) g5fVar.c.b(p9fVar).a(), yt7.y3);
        g5f.b(g5fVar);
        g5fVar.e();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        se1.h((se1) ((wid) this.b).c, "joinApplication", task);
    }

    public /* synthetic */ hje(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
