// default package

import android.content.SharedPreferences;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class nsd implements le9, db6, OnCompleteListener, zea {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nsd(oc4 oc4Var, String[] strArr) {
        this.a = (byte) 3;
        this.b = strArr;
    }

    @Override // zea
    public final /* synthetic */ void C(sda sdaVar) {
        ((n2f) this.b).h = (ae1) sdaVar;
    }

    @Override // zea
    public final void E(sda sdaVar, boolean z) {
        n2f.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        n2f n2fVar = (n2f) this.b;
        n2fVar.h = (ae1) sdaVar;
        n2fVar.c();
        w1f.h(n2fVar.g);
        eef b = n2fVar.c.b(n2fVar.g);
        tdf m = udf.m(b.d());
        m.c();
        udf.p((udf) m.b, z);
        b.c();
        gef.p((gef) b.b, (udf) m.a());
        n2fVar.a.a((gef) b.a(), nr7.D3);
        n2f.b(n2fVar);
        n2fVar.e();
    }

    @Override // zea
    public final /* bridge */ /* synthetic */ void F(sda sdaVar, int i) {
        n2f n2fVar = (n2f) this.b;
        n2fVar.h = (ae1) sdaVar;
        n2f.a(n2fVar, i);
    }

    @Override // zea
    public final /* bridge */ /* synthetic */ void L(sda sdaVar, int i) {
        n2f n2fVar = (n2f) this.b;
        n2fVar.h = (ae1) sdaVar;
        n2f.a(n2fVar, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00c1  */
    @Override // zea
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q(sda sdaVar, String str) {
        v6f v6fVar;
        ph6 ph6Var = n2f.j;
        boolean z = false;
        ph6Var.b("onSessionResuming with sessionId = %s", str);
        n2f n2fVar = (n2f) this.b;
        n2fVar.h = (ae1) sdaVar;
        SharedPreferences sharedPreferences = n2fVar.f;
        boolean g = n2fVar.g(str);
        ahd ahdVar = n2fVar.b;
        if (g) {
            ph6Var.b("Use the existing ApplicationAnalyticsSession if it is available and valid.", new Object[0]);
            w1f.h(n2fVar.g);
        } else {
            if (sharedPreferences == null) {
                ph6 ph6Var2 = v6f.k;
            } else {
                v6fVar = new v6f(ahdVar);
                v6fVar.i = sharedPreferences.getBoolean("is_output_switcher_enabled", false);
                if (sharedPreferences.contains("application_id")) {
                    v6fVar.b = sharedPreferences.getString("application_id", "");
                    if (sharedPreferences.contains("receiver_metrics_id")) {
                        v6fVar.c = sharedPreferences.getString("receiver_metrics_id", "");
                        if (sharedPreferences.contains("analytics_session_id")) {
                            v6fVar.d = sharedPreferences.getLong("analytics_session_id", 0L);
                            if (sharedPreferences.contains("event_sequence_number")) {
                                v6fVar.e = sharedPreferences.getInt("event_sequence_number", 0);
                                if (sharedPreferences.contains("receiver_session_id")) {
                                    v6fVar.f = sharedPreferences.getString("receiver_session_id", "");
                                    v6fVar.g = sharedPreferences.getInt("device_capabilities", 0);
                                    v6fVar.h = sharedPreferences.getString("device_model_name", "");
                                    v6fVar.j = sharedPreferences.getInt("analytics_session_start_type", 0);
                                    n2fVar.g = v6fVar;
                                    if (n2fVar.g(str)) {
                                        ph6Var.b("The restored ApplicationAnalyticsSession is not valid, create a new one.", new Object[0]);
                                        v6f v6fVar2 = new v6f(ahdVar);
                                        v6f.l++;
                                        n2fVar.g = v6fVar2;
                                        ae1 ae1Var = n2fVar.h;
                                        if (ae1Var != null && ae1Var.g.f) {
                                            z = true;
                                        }
                                        v6fVar2.i = z;
                                        ph6 ph6Var3 = wd1.l;
                                        w1f.e("Must be called from the main thread.");
                                        wd1 wd1Var = wd1.n;
                                        w1f.h(wd1Var);
                                        w1f.e("Must be called from the main thread.");
                                        v6fVar2.b = wd1Var.e.a;
                                        v6f v6fVar3 = n2fVar.g;
                                        w1f.h(v6fVar3);
                                        v6fVar3.f = str;
                                    } else {
                                        ph6Var.b("Use the restored ApplicationAnalyticsSession if it is valid.", new Object[0]);
                                        w1f.h(n2fVar.g);
                                        v6f.l = n2fVar.g.d + 1;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            v6fVar = null;
            n2fVar.g = v6fVar;
            if (n2fVar.g(str)) {
            }
        }
        w1f.h(n2fVar.g);
        eef b = n2fVar.c.b(n2fVar.g);
        tdf m = udf.m(b.d());
        m.c();
        udf.r((udf) m.b, 10);
        b.e((udf) m.a());
        tdf m2 = udf.m(b.d());
        m2.c();
        udf.p((udf) m2.b, true);
        b.c();
        gef.p((gef) b.b, (udf) m2.a());
        n2fVar.a.a((gef) b.a(), nr7.C3);
    }

    @Override // zea
    public final void S(sda sdaVar, String str) {
        n2f.j.b("onSessionStarted with sessionId = %s", str);
        n2f n2fVar = (n2f) this.b;
        n2fVar.h = (ae1) sdaVar;
        n2fVar.c();
        v6f v6fVar = n2fVar.g;
        v6fVar.f = str;
        n2fVar.a.a((gef) n2fVar.c.b(v6fVar).a(), nr7.y3);
        n2f.b(n2fVar);
        n2fVar.e();
    }

    @Override // db6
    public final void a(Object obj) {
        cb6 cb6Var;
        px pxVar = ((nwd) this.b).b;
        synchronized (pxVar) {
            pxVar.b = false;
            cb6Var = ((eb6) pxVar.c).b;
        }
        if (cb6Var != null) {
            ((oc4) pxVar.d).c(cb6Var, 2441);
        }
    }

    @Override // le9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                hdf hdfVar = (hdf) ((ayd) obj).k();
                rud rudVar = new rud((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = hdfVar.R();
                int i = ard.a;
                R.writeInt(1);
                ((ug6) obj3).writeToParcel(R, 0);
                ard.c(R, rudVar);
                R.writeString(null);
                hdfVar.V(R, 63);
                break;
            case 1:
            case 2:
            default:
                tu5 tu5Var = new tu5((TaskCompletionSource) obj2, (byte) 1);
                nm5 nm5Var = (nm5) ((cp5) obj).k();
                ho hoVar = new ho(new fr2(-1, -1, 0, true), false);
                hoVar.c = false;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = zqd.a;
                obtain.writeStrongBinder(tu5Var);
                zqd.b(obtain, (GetCredentialRequest) obj3);
                zqd.b(obtain, hoVar);
                ((lm5) nm5Var).a(obtain, 1);
                break;
            case 3:
                l2f l2fVar = new l2f((TaskCompletionSource) obj2, (byte) 0);
                yhd yhdVar = (yhd) ((mff) obj).k();
                Parcel R2 = yhdVar.R();
                sqd.d(R2, l2fVar);
                R2.writeStringArray((String[]) obj3);
                yhdVar.W(R2, 5);
                break;
            case 4:
                bxe bxeVar = new bxe((TaskCompletionSource) obj2, b2);
                y8e y8eVar = (y8e) ((haf) obj).k();
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i3 = hrd.a;
                obtain2.writeStrongBinder(bxeVar);
                obtain2.writeInt(1);
                ((ps5) obj3).writeToParcel(obtain2, 0);
                y8eVar.a(obtain2, 1);
                break;
        }
    }

    @Override // zea
    public final /* bridge */ /* synthetic */ void o(sda sdaVar, int i) {
        n2f n2fVar = (n2f) this.b;
        n2fVar.h = (ae1) sdaVar;
        n2f.a(n2fVar, i);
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
                ae1.h((ae1) ((cgd) obj).c, "joinApplication", task);
                break;
        }
    }

    @Override // zea
    public final void q(sda sdaVar) {
        ph6 ph6Var = n2f.j;
        ph6Var.b("onSessionStarting", new Object[0]);
        n2f n2fVar = (n2f) this.b;
        n2fVar.h = (ae1) sdaVar;
        if (n2fVar.g != null) {
            Log.w(ph6Var.a, ph6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        n2fVar.d();
        maf mafVar = n2fVar.c;
        v6f v6fVar = n2fVar.g;
        eef b = mafVar.b(v6fVar);
        if (v6fVar.j == 1) {
            tdf m = udf.m(b.d());
            m.c();
            udf.r((udf) m.b, 17);
            b.e((udf) m.a());
        }
        n2fVar.a.a((gef) b.a(), nr7.x3);
    }

    @Override // zea
    public final void r(sda sdaVar, int i) {
        n2f.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        n2f n2fVar = (n2f) this.b;
        n2fVar.h = (ae1) sdaVar;
        n2fVar.c();
        w1f.h(n2fVar.g);
        n2fVar.a.a(n2fVar.c.a(n2fVar.g, i), nr7.B3);
        n2f.b(n2fVar);
        n2fVar.e.removeCallbacks(n2fVar.d);
    }

    public /* synthetic */ nsd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
