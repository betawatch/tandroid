// default package

import android.content.SharedPreferences;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class osd implements me9, db6, OnCompleteListener, afa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ osd(nc4 nc4Var, String[] strArr) {
        this.a = (byte) 3;
        this.b = strArr;
    }

    @Override // afa
    public final /* synthetic */ void C(tda tdaVar) {
        ((o2f) this.b).h = (ae1) tdaVar;
    }

    @Override // afa
    public final void E(tda tdaVar, boolean z) {
        o2f.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        o2f o2fVar = (o2f) this.b;
        o2fVar.h = (ae1) tdaVar;
        o2fVar.c();
        x1f.h(o2fVar.g);
        fef b = o2fVar.c.b(o2fVar.g);
        udf m = vdf.m(b.d());
        m.c();
        vdf.p((vdf) m.b, z);
        b.c();
        hef.p((hef) b.b, (vdf) m.a());
        o2fVar.a.a((hef) b.a(), or7.D3);
        o2f.b(o2fVar);
        o2fVar.e();
    }

    @Override // afa
    public final /* bridge */ /* synthetic */ void F(tda tdaVar, int i) {
        o2f o2fVar = (o2f) this.b;
        o2fVar.h = (ae1) tdaVar;
        o2f.a(o2fVar, i);
    }

    @Override // afa
    public final /* bridge */ /* synthetic */ void L(tda tdaVar, int i) {
        o2f o2fVar = (o2f) this.b;
        o2fVar.h = (ae1) tdaVar;
        o2f.a(o2fVar, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00c1  */
    @Override // afa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q(tda tdaVar, String str) {
        w6f w6fVar;
        oh6 oh6Var = o2f.j;
        boolean z = false;
        oh6Var.b("onSessionResuming with sessionId = %s", str);
        o2f o2fVar = (o2f) this.b;
        o2fVar.h = (ae1) tdaVar;
        SharedPreferences sharedPreferences = o2fVar.f;
        boolean g = o2fVar.g(str);
        bhd bhdVar = o2fVar.b;
        if (g) {
            oh6Var.b("Use the existing ApplicationAnalyticsSession if it is available and valid.", new Object[0]);
            x1f.h(o2fVar.g);
        } else {
            if (sharedPreferences == null) {
                oh6 oh6Var2 = w6f.k;
            } else {
                w6fVar = new w6f(bhdVar);
                w6fVar.i = sharedPreferences.getBoolean("is_output_switcher_enabled", false);
                if (sharedPreferences.contains("application_id")) {
                    w6fVar.b = sharedPreferences.getString("application_id", "");
                    if (sharedPreferences.contains("receiver_metrics_id")) {
                        w6fVar.c = sharedPreferences.getString("receiver_metrics_id", "");
                        if (sharedPreferences.contains("analytics_session_id")) {
                            w6fVar.d = sharedPreferences.getLong("analytics_session_id", 0L);
                            if (sharedPreferences.contains("event_sequence_number")) {
                                w6fVar.e = sharedPreferences.getInt("event_sequence_number", 0);
                                if (sharedPreferences.contains("receiver_session_id")) {
                                    w6fVar.f = sharedPreferences.getString("receiver_session_id", "");
                                    w6fVar.g = sharedPreferences.getInt("device_capabilities", 0);
                                    w6fVar.h = sharedPreferences.getString("device_model_name", "");
                                    w6fVar.j = sharedPreferences.getInt("analytics_session_start_type", 0);
                                    o2fVar.g = w6fVar;
                                    if (o2fVar.g(str)) {
                                        oh6Var.b("The restored ApplicationAnalyticsSession is not valid, create a new one.", new Object[0]);
                                        w6f w6fVar2 = new w6f(bhdVar);
                                        w6f.l++;
                                        o2fVar.g = w6fVar2;
                                        ae1 ae1Var = o2fVar.h;
                                        if (ae1Var != null && ae1Var.g.f) {
                                            z = true;
                                        }
                                        w6fVar2.i = z;
                                        oh6 oh6Var3 = wd1.l;
                                        x1f.e("Must be called from the main thread.");
                                        wd1 wd1Var = wd1.n;
                                        x1f.h(wd1Var);
                                        x1f.e("Must be called from the main thread.");
                                        w6fVar2.b = wd1Var.e.a;
                                        w6f w6fVar3 = o2fVar.g;
                                        x1f.h(w6fVar3);
                                        w6fVar3.f = str;
                                    } else {
                                        oh6Var.b("Use the restored ApplicationAnalyticsSession if it is valid.", new Object[0]);
                                        x1f.h(o2fVar.g);
                                        w6f.l = o2fVar.g.d + 1;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            w6fVar = null;
            o2fVar.g = w6fVar;
            if (o2fVar.g(str)) {
            }
        }
        x1f.h(o2fVar.g);
        fef b = o2fVar.c.b(o2fVar.g);
        udf m = vdf.m(b.d());
        m.c();
        vdf.r((vdf) m.b, 10);
        b.e((vdf) m.a());
        udf m2 = vdf.m(b.d());
        m2.c();
        vdf.p((vdf) m2.b, true);
        b.c();
        hef.p((hef) b.b, (vdf) m2.a());
        o2fVar.a.a((hef) b.a(), or7.C3);
    }

    @Override // afa
    public final void S(tda tdaVar, String str) {
        o2f.j.b("onSessionStarted with sessionId = %s", str);
        o2f o2fVar = (o2f) this.b;
        o2fVar.h = (ae1) tdaVar;
        o2fVar.c();
        w6f w6fVar = o2fVar.g;
        w6fVar.f = str;
        o2fVar.a.a((hef) o2fVar.c.b(w6fVar).a(), or7.y3);
        o2f.b(o2fVar);
        o2fVar.e();
    }

    @Override // db6
    public final void a(Object obj) {
        cb6 cb6Var;
        px pxVar = ((owd) this.b).b;
        synchronized (pxVar) {
            pxVar.b = false;
            cb6Var = ((eb6) pxVar.c).b;
        }
        if (cb6Var != null) {
            ((nc4) pxVar.d).c(cb6Var, 2441);
        }
    }

    @Override // me9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                idf idfVar = (idf) ((byd) obj).k();
                sud sudVar = new sud((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = idfVar.R();
                int i = brd.a;
                R.writeInt(1);
                ((tg6) obj3).writeToParcel(R, 0);
                brd.c(R, sudVar);
                R.writeString(null);
                idfVar.V(R, 63);
                break;
            case 1:
            case 2:
            default:
                su5 su5Var = new su5((TaskCompletionSource) obj2, (byte) 1);
                mm5 mm5Var = (mm5) ((bp5) obj).k();
                ho hoVar = new ho(new fr2(-1, -1, 0, true), false);
                hoVar.c = false;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = ard.a;
                obtain.writeStrongBinder(su5Var);
                ard.b(obtain, (GetCredentialRequest) obj3);
                ard.b(obtain, hoVar);
                ((km5) mm5Var).a(obtain, 1);
                break;
            case 3:
                m2f m2fVar = new m2f((TaskCompletionSource) obj2, (byte) 0);
                zhd zhdVar = (zhd) ((nff) obj).k();
                Parcel R2 = zhdVar.R();
                tqd.d(R2, m2fVar);
                R2.writeStringArray((String[]) obj3);
                zhdVar.W(R2, 5);
                break;
            case 4:
                cxe cxeVar = new cxe((TaskCompletionSource) obj2, b2);
                z8e z8eVar = (z8e) ((iaf) obj).k();
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i3 = ird.a;
                obtain2.writeStrongBinder(cxeVar);
                obtain2.writeInt(1);
                ((os5) obj3).writeToParcel(obtain2, 0);
                z8eVar.a(obtain2, 1);
                break;
        }
    }

    @Override // afa
    public final /* bridge */ /* synthetic */ void o(tda tdaVar, int i) {
        o2f o2fVar = (o2f) this.b;
        o2fVar.h = (ae1) tdaVar;
        o2f.a(o2fVar, i);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ((CountDownLatch) obj).countDown();
                break;
            default:
                ae1.h((ae1) ((dgd) obj).c, "joinApplication", task);
                break;
        }
    }

    @Override // afa
    public final void q(tda tdaVar) {
        oh6 oh6Var = o2f.j;
        oh6Var.b("onSessionStarting", new Object[0]);
        o2f o2fVar = (o2f) this.b;
        o2fVar.h = (ae1) tdaVar;
        if (o2fVar.g != null) {
            Log.w(oh6Var.a, oh6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        o2fVar.d();
        naf nafVar = o2fVar.c;
        w6f w6fVar = o2fVar.g;
        fef b = nafVar.b(w6fVar);
        if (w6fVar.j == 1) {
            udf m = vdf.m(b.d());
            m.c();
            vdf.r((vdf) m.b, 17);
            b.e((vdf) m.a());
        }
        o2fVar.a.a((hef) b.a(), or7.x3);
    }

    @Override // afa
    public final void r(tda tdaVar, int i) {
        o2f.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        o2f o2fVar = (o2f) this.b;
        o2fVar.h = (ae1) tdaVar;
        o2fVar.c();
        x1f.h(o2fVar.g);
        o2fVar.a.a(o2fVar.c.a(o2fVar.g, i), or7.B3);
        o2f.b(o2fVar);
        o2fVar.e.removeCallbacks(o2fVar.d);
    }

    public /* synthetic */ osd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
