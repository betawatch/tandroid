// default package

import android.content.SharedPreferences;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class awd implements vh9, sd6, OnCompleteListener, cia {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ awd(ae4 ae4Var, String[] strArr) {
        this.a = (byte) 3;
        this.b = strArr;
    }

    @Override // cia
    public final /* synthetic */ void B(vga vgaVar) {
        ((a6f) this.b).h = (xe1) vgaVar;
    }

    @Override // cia
    public final void C(vga vgaVar, boolean z) {
        a6f.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        a6f a6fVar = (a6f) this.b;
        a6fVar.h = (xe1) vgaVar;
        a6fVar.c();
        o5f.h(a6fVar.g);
        thf b = a6fVar.c.b(a6fVar.g);
        hhf m = ihf.m(b.d());
        m.c();
        ihf.p((ihf) m.b, z);
        b.c();
        vhf.p((vhf) b.b, (ihf) m.a());
        a6fVar.a.a((vhf) b.a(), dv7.D3);
        a6f.b(a6fVar);
        a6fVar.e();
    }

    @Override // cia
    public final /* bridge */ /* synthetic */ void D(vga vgaVar, int i) {
        a6f a6fVar = (a6f) this.b;
        a6fVar.h = (xe1) vgaVar;
        a6f.a(a6fVar, i);
    }

    @Override // cia
    public final /* bridge */ /* synthetic */ void K(vga vgaVar, int i) {
        a6f a6fVar = (a6f) this.b;
        a6fVar.h = (xe1) vgaVar;
        a6f.a(a6fVar, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00c1  */
    @Override // cia
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O(vga vgaVar, String str) {
        jaf jafVar;
        ek6 ek6Var = a6f.j;
        boolean z = false;
        ek6Var.b("onSessionResuming with sessionId = %s", str);
        a6f a6fVar = (a6f) this.b;
        a6fVar.h = (xe1) vgaVar;
        SharedPreferences sharedPreferences = a6fVar.f;
        boolean g = a6fVar.g(str);
        nkd nkdVar = a6fVar.b;
        if (g) {
            ek6Var.b("Use the existing ApplicationAnalyticsSession if it is available and valid.", new Object[0]);
            o5f.h(a6fVar.g);
        } else {
            if (sharedPreferences == null) {
                ek6 ek6Var2 = jaf.k;
            } else {
                jafVar = new jaf(nkdVar);
                jafVar.i = sharedPreferences.getBoolean("is_output_switcher_enabled", false);
                if (sharedPreferences.contains("application_id")) {
                    jafVar.b = sharedPreferences.getString("application_id", "");
                    if (sharedPreferences.contains("receiver_metrics_id")) {
                        jafVar.c = sharedPreferences.getString("receiver_metrics_id", "");
                        if (sharedPreferences.contains("analytics_session_id")) {
                            jafVar.d = sharedPreferences.getLong("analytics_session_id", 0L);
                            if (sharedPreferences.contains("event_sequence_number")) {
                                jafVar.e = sharedPreferences.getInt("event_sequence_number", 0);
                                if (sharedPreferences.contains("receiver_session_id")) {
                                    jafVar.f = sharedPreferences.getString("receiver_session_id", "");
                                    jafVar.g = sharedPreferences.getInt("device_capabilities", 0);
                                    jafVar.h = sharedPreferences.getString("device_model_name", "");
                                    jafVar.j = sharedPreferences.getInt("analytics_session_start_type", 0);
                                    a6fVar.g = jafVar;
                                    if (a6fVar.g(str)) {
                                        ek6Var.b("The restored ApplicationAnalyticsSession is not valid, create a new one.", new Object[0]);
                                        jaf jafVar2 = new jaf(nkdVar);
                                        jaf.l++;
                                        a6fVar.g = jafVar2;
                                        xe1 xe1Var = a6fVar.h;
                                        if (xe1Var != null && xe1Var.g.f) {
                                            z = true;
                                        }
                                        jafVar2.i = z;
                                        ek6 ek6Var3 = te1.l;
                                        o5f.e("Must be called from the main thread.");
                                        te1 te1Var = te1.n;
                                        o5f.h(te1Var);
                                        o5f.e("Must be called from the main thread.");
                                        jafVar2.b = te1Var.e.a;
                                        jaf jafVar3 = a6fVar.g;
                                        o5f.h(jafVar3);
                                        jafVar3.f = str;
                                    } else {
                                        ek6Var.b("Use the restored ApplicationAnalyticsSession if it is valid.", new Object[0]);
                                        o5f.h(a6fVar.g);
                                        jaf.l = a6fVar.g.d + 1;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            jafVar = null;
            a6fVar.g = jafVar;
            if (a6fVar.g(str)) {
            }
        }
        o5f.h(a6fVar.g);
        thf b = a6fVar.c.b(a6fVar.g);
        hhf m = ihf.m(b.d());
        m.c();
        ihf.r((ihf) m.b, 10);
        b.e((ihf) m.a());
        hhf m2 = ihf.m(b.d());
        m2.c();
        ihf.p((ihf) m2.b, true);
        b.c();
        vhf.p((vhf) b.b, (ihf) m2.a());
        a6fVar.a.a((vhf) b.a(), dv7.C3);
    }

    @Override // cia
    public final void P(vga vgaVar, String str) {
        a6f.j.b("onSessionStarted with sessionId = %s", str);
        a6f a6fVar = (a6f) this.b;
        a6fVar.h = (xe1) vgaVar;
        a6fVar.c();
        jaf jafVar = a6fVar.g;
        jafVar.f = str;
        a6fVar.a.a((vhf) a6fVar.c.b(jafVar).a(), dv7.y3);
        a6f.b(a6fVar);
        a6fVar.e();
    }

    @Override // vh9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                vgf vgfVar = (vgf) ((n1e) obj).k();
                eyd eydVar = new eyd((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = vgfVar.R();
                int i = nud.a;
                R.writeInt(1);
                ((jj6) obj3).writeToParcel(R, 0);
                nud.c(R, eydVar);
                R.writeString(null);
                vgfVar.V(R, 63);
                break;
            case 1:
            case 2:
            default:
                fx5 fx5Var = new fx5((TaskCompletionSource) obj2, (byte) 1);
                zo5 zo5Var = (zo5) ((pr5) obj).k();
                hp hpVar = new hp(new cs2(-1, -1, 0, true), false);
                hpVar.c = false;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = mud.a;
                obtain.writeStrongBinder(fx5Var);
                mud.b(obtain, (GetCredentialRequest) obj3);
                mud.b(obtain, hpVar);
                ((xo5) zo5Var).a(obtain, 1);
                break;
            case 3:
                y5f y5fVar = new y5f((TaskCompletionSource) obj2, (byte) 0);
                lld lldVar = (lld) ((ajf) obj).k();
                Parcel R2 = lldVar.R();
                fud.d(R2, y5fVar);
                R2.writeStringArray((String[]) obj3);
                lldVar.W(R2, 5);
                break;
            case 4:
                o0f o0fVar = new o0f((TaskCompletionSource) obj2, b2);
                lce lceVar = (lce) ((vdf) obj).k();
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i3 = uud.a;
                obtain2.writeStrongBinder(o0fVar);
                obtain2.writeInt(1);
                ((cv5) obj3).writeToParcel(obtain2, 0);
                lceVar.a(obtain2, 1);
                break;
        }
    }

    @Override // sd6
    public final void c(Object obj) {
        rd6 rd6Var;
        oy oyVar = ((a0e) this.b).b;
        synchronized (oyVar) {
            oyVar.b = false;
            rd6Var = ((td6) oyVar.c).b;
        }
        if (rd6Var != null) {
            ((ae4) oyVar.d).c(rd6Var, 2441);
        }
    }

    @Override // cia
    public final /* bridge */ /* synthetic */ void l(vga vgaVar, int i) {
        a6f a6fVar = (a6f) this.b;
        a6fVar.h = (xe1) vgaVar;
        a6f.a(a6fVar, i);
    }

    @Override // cia
    public final void m(vga vgaVar) {
        ek6 ek6Var = a6f.j;
        ek6Var.b("onSessionStarting", new Object[0]);
        a6f a6fVar = (a6f) this.b;
        a6fVar.h = (xe1) vgaVar;
        if (a6fVar.g != null) {
            Log.w(ek6Var.a, ek6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        a6fVar.d();
        aef aefVar = a6fVar.c;
        jaf jafVar = a6fVar.g;
        thf b = aefVar.b(jafVar);
        if (jafVar.j == 1) {
            hhf m = ihf.m(b.d());
            m.c();
            ihf.r((ihf) m.b, 17);
            b.e((ihf) m.a());
        }
        a6fVar.a.a((vhf) b.a(), dv7.x3);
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
                xe1.h((xe1) ((pjd) obj).c, "joinApplication", task);
                break;
        }
    }

    @Override // cia
    public final void p(vga vgaVar, int i) {
        a6f.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        a6f a6fVar = (a6f) this.b;
        a6fVar.h = (xe1) vgaVar;
        a6fVar.c();
        o5f.h(a6fVar.g);
        a6fVar.a.a(a6fVar.c.a(a6fVar.g, i), dv7.B3);
        a6f.b(a6fVar);
        a6fVar.e.removeCallbacks(a6fVar.d);
    }

    public /* synthetic */ awd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
