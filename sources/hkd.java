// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class hkd implements hg9, gmd, ic6, OnCompleteListener, wga {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hkd(sd4 sd4Var, String[] strArr) {
        this.a = (byte) 5;
        this.b = strArr;
    }

    @Override // wga
    public final /* bridge */ /* synthetic */ void a(pfa pfaVar, int i) {
        c5f c5fVar = (c5f) this.b;
        c5fVar.h = (ne1) pfaVar;
        c5f.a(c5fVar, i);
    }

    @Override // hg9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        byte b2 = 0;
        byte b3 = 1;
        switch (b) {
            case 0:
                e88 e88Var = (e88) obj3;
                tid tidVar = (tid) obj;
                Bundle B = tidVar.B();
                B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
                kid kidVar = new kid((TaskCompletionSource) obj2, b2);
                try {
                    spf spfVar = (spf) tidVar.k();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i = ztd.a;
                    obtain.writeInt(1);
                    e88Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(kidVar);
                    try {
                        spfVar.a.transact(19, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th) {
                        obtain.recycle();
                        throw th;
                    }
                } catch (RemoteException e) {
                    Log.e("WalletClientImpl", "RemoteException getting payment data", e);
                    Bundle bundle = Bundle.EMPTY;
                    kidVar.R(Status.h, null);
                    return;
                }
            case 1:
            case 3:
            case 4:
            default:
                wv5 wv5Var = new wv5((TaskCompletionSource) obj2, (byte) 1);
                pn5 pn5Var = (pn5) ((eq5) obj).k();
                vo voVar = new vo(new tr2(-1, -1, 0, true), false);
                voVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = ptd.a;
                obtain2.writeStrongBinder(wv5Var);
                ptd.b(obtain2, (GetCredentialRequest) obj3);
                ptd.b(obtain2, voVar);
                ((nn5) pn5Var).a(obtain2, 1);
                return;
            case 2:
                wff wffVar = (wff) ((q0e) obj).k();
                gxd gxdVar = new gxd((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = wffVar.R();
                int i3 = qtd.a;
                R.writeInt(1);
                ((zh6) obj3).writeToParcel(R, 0);
                qtd.c(R, gxdVar);
                R.writeString(null);
                wffVar.V(R, 63);
                return;
            case 5:
                a5f a5fVar = new a5f((TaskCompletionSource) obj2, (byte) 0);
                nkd nkdVar = (nkd) ((bif) obj).k();
                Parcel R2 = nkdVar.R();
                itd.d(R2, a5fVar);
                R2.writeStringArray((String[]) obj3);
                nkdVar.W(R2, 5);
                return;
            case 6:
                qze qzeVar = new qze((TaskCompletionSource) obj2, b3);
                nbe nbeVar = (nbe) ((wcf) obj).k();
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i4 = xtd.a;
                obtain3.writeStrongBinder(qzeVar);
                obtain3.writeInt(1);
                ((rt5) obj3).writeToParcel(obtain3, 0);
                nbeVar.a(obtain3, 1);
                return;
        }
    }

    @Override // wga
    public final void b(pfa pfaVar) {
        ui6 ui6Var = c5f.j;
        ui6Var.b("onSessionStarting", new Object[0]);
        c5f c5fVar = (c5f) this.b;
        c5fVar.h = (ne1) pfaVar;
        if (c5fVar.g != null) {
            Log.w(ui6Var.a, ui6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        c5fVar.d();
        bdf bdfVar = c5fVar.c;
        k9f k9fVar = c5fVar.g;
        ugf b = bdfVar.b(k9fVar);
        if (k9fVar.j == 1) {
            igf m = jgf.m(b.d());
            m.c();
            jgf.r((jgf) m.b, 17);
            b.e((jgf) m.a());
        }
        c5fVar.a.a((wgf) b.a(), rt7.x3);
    }

    @Override // wga
    public final void c(pfa pfaVar, int i) {
        c5f.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        c5f c5fVar = (c5f) this.b;
        c5fVar.h = (ne1) pfaVar;
        c5fVar.c();
        n4f.h(c5fVar.g);
        c5fVar.a.a(c5fVar.c.a(c5fVar.g, i), rt7.B3);
        c5f.b(c5fVar);
        c5fVar.e.removeCallbacks(c5fVar.d);
    }

    @Override // ic6
    public final void d(Object obj) {
        hc6 hc6Var;
        ey eyVar = ((dzd) this.b).b;
        synchronized (eyVar) {
            eyVar.b = false;
            hc6Var = ((jc6) eyVar.c).b;
        }
        if (hc6Var != null) {
            ((sd4) eyVar.d).c(hc6Var, 2441);
        }
    }

    @Override // wga
    public final /* synthetic */ void e(pfa pfaVar) {
        ((c5f) this.b).h = (ne1) pfaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0039 A[LOOP:0: B:8:0x0033->B:10:0x0039, LOOP_END] */
    @Override // gmd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(String str, long j, int i, rld rldVar, long j2, long j3) {
        int i2;
        Iterator it;
        oqd oqdVar = (oqd) this.b;
        try {
            i2 = i;
            try {
                oqdVar.a(new xpd(new Status(i2, null, null, null), (byte) 2));
            } catch (IllegalStateException e) {
                e = e;
                ui6 ui6Var = kg9.k;
                Log.e(ui6Var.a, ui6Var.d("Result already set when calling onRequestCompleted", new Object[0]), e);
                it = oqdVar.q.i.iterator();
                while (it.hasNext()) {
                }
            }
        } catch (IllegalStateException e2) {
            e = e2;
            i2 = i;
        }
        it = oqdVar.q.i.iterator();
        while (it.hasNext()) {
            ((jg9) it.next()).h(str, j, i2, j2, j3);
            i2 = i;
        }
    }

    @Override // wga
    public final void h(pfa pfaVar, boolean z) {
        c5f.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        c5f c5fVar = (c5f) this.b;
        c5fVar.h = (ne1) pfaVar;
        c5fVar.c();
        n4f.h(c5fVar.g);
        ugf b = c5fVar.c.b(c5fVar.g);
        igf m = jgf.m(b.d());
        m.c();
        jgf.p((jgf) m.b, z);
        b.c();
        wgf.p((wgf) b.b, (jgf) m.a());
        c5fVar.a.a((wgf) b.a(), rt7.D3);
        c5f.b(c5fVar);
        c5fVar.e();
    }

    @Override // gmd
    public final void i(String str, long j, long j2, long j3) {
        oqd oqdVar = (oqd) this.b;
        try {
            oqdVar.a(new xpd(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            ui6 ui6Var = kg9.k;
            Log.e(ui6Var.a, ui6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = oqdVar.q.i.iterator();
        while (it.hasNext()) {
            ((jg9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    @Override // wga
    public final /* bridge */ /* synthetic */ void j(pfa pfaVar, int i) {
        c5f c5fVar = (c5f) this.b;
        c5fVar.h = (ne1) pfaVar;
        c5f.a(c5fVar, i);
    }

    @Override // wga
    public final /* bridge */ /* synthetic */ void m(pfa pfaVar, int i) {
        c5f c5fVar = (c5f) this.b;
        c5fVar.h = (ne1) pfaVar;
        c5f.a(c5fVar, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00c1  */
    @Override // wga
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(pfa pfaVar, String str) {
        k9f k9fVar;
        ui6 ui6Var = c5f.j;
        boolean z = false;
        ui6Var.b("onSessionResuming with sessionId = %s", str);
        c5f c5fVar = (c5f) this.b;
        c5fVar.h = (ne1) pfaVar;
        SharedPreferences sharedPreferences = c5fVar.f;
        boolean g = c5fVar.g(str);
        ojd ojdVar = c5fVar.b;
        if (g) {
            ui6Var.b("Use the existing ApplicationAnalyticsSession if it is available and valid.", new Object[0]);
            n4f.h(c5fVar.g);
        } else {
            if (sharedPreferences == null) {
                ui6 ui6Var2 = k9f.k;
            } else {
                k9fVar = new k9f(ojdVar);
                k9fVar.i = sharedPreferences.getBoolean("is_output_switcher_enabled", false);
                if (sharedPreferences.contains("application_id")) {
                    k9fVar.b = sharedPreferences.getString("application_id", "");
                    if (sharedPreferences.contains("receiver_metrics_id")) {
                        k9fVar.c = sharedPreferences.getString("receiver_metrics_id", "");
                        if (sharedPreferences.contains("analytics_session_id")) {
                            k9fVar.d = sharedPreferences.getLong("analytics_session_id", 0L);
                            if (sharedPreferences.contains("event_sequence_number")) {
                                k9fVar.e = sharedPreferences.getInt("event_sequence_number", 0);
                                if (sharedPreferences.contains("receiver_session_id")) {
                                    k9fVar.f = sharedPreferences.getString("receiver_session_id", "");
                                    k9fVar.g = sharedPreferences.getInt("device_capabilities", 0);
                                    k9fVar.h = sharedPreferences.getString("device_model_name", "");
                                    k9fVar.j = sharedPreferences.getInt("analytics_session_start_type", 0);
                                    c5fVar.g = k9fVar;
                                    if (c5fVar.g(str)) {
                                        ui6Var.b("The restored ApplicationAnalyticsSession is not valid, create a new one.", new Object[0]);
                                        k9f k9fVar2 = new k9f(ojdVar);
                                        k9f.l++;
                                        c5fVar.g = k9fVar2;
                                        ne1 ne1Var = c5fVar.h;
                                        if (ne1Var != null && ne1Var.g.f) {
                                            z = true;
                                        }
                                        k9fVar2.i = z;
                                        ui6 ui6Var3 = je1.l;
                                        n4f.e("Must be called from the main thread.");
                                        je1 je1Var = je1.n;
                                        n4f.h(je1Var);
                                        n4f.e("Must be called from the main thread.");
                                        k9fVar2.b = je1Var.e.a;
                                        k9f k9fVar3 = c5fVar.g;
                                        n4f.h(k9fVar3);
                                        k9fVar3.f = str;
                                    } else {
                                        ui6Var.b("Use the restored ApplicationAnalyticsSession if it is valid.", new Object[0]);
                                        n4f.h(c5fVar.g);
                                        k9f.l = c5fVar.g.d + 1;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            k9fVar = null;
            c5fVar.g = k9fVar;
            if (c5fVar.g(str)) {
            }
        }
        n4f.h(c5fVar.g);
        ugf b = c5fVar.c.b(c5fVar.g);
        igf m = jgf.m(b.d());
        m.c();
        jgf.r((jgf) m.b, 10);
        b.e((jgf) m.a());
        igf m2 = jgf.m(b.d());
        m2.c();
        jgf.p((jgf) m2.b, true);
        b.c();
        wgf.p((wgf) b.b, (jgf) m2.a());
        c5fVar.a.a((wgf) b.a(), rt7.C3);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                ((CountDownLatch) obj).countDown();
                break;
            default:
                ne1.h((ne1) ((qid) obj).c, "joinApplication", task);
                break;
        }
    }

    @Override // wga
    public final void p(pfa pfaVar, String str) {
        c5f.j.b("onSessionStarted with sessionId = %s", str);
        c5f c5fVar = (c5f) this.b;
        c5fVar.h = (ne1) pfaVar;
        c5fVar.c();
        k9f k9fVar = c5fVar.g;
        k9fVar.f = str;
        c5fVar.a.a((wgf) c5fVar.c.b(k9fVar).a(), rt7.y3);
        c5f.b(c5fVar);
        c5fVar.e();
    }

    public /* synthetic */ hkd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
