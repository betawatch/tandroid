// default package

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.MediaMetadataCompat;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import java.lang.reflect.Field;
import java.util.HashSet;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ne1 extends pfa {
    public static final ui6 m = new ui6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final fld e;
    public final me1 f;
    public final qpd g;
    public final gtf h;
    public asd i;
    public kg9 j;
    public CastDevice k;
    public hkd l;

    public ne1(Context context, String str, String str2, me1 me1Var, qpd qpdVar, gtf gtfVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = me1Var;
        this.g = qpdVar;
        this.h = gtfVar;
        dp5 f = f();
        qid qidVar = new qid(this);
        ui6 ui6Var = sjd.a;
        fld fldVar = null;
        if (f != null) {
            try {
                fldVar = sjd.b(context).Z(me1Var, f, qidVar);
            } catch (RemoteException | pl7 e) {
                sjd.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", okd.class.getSimpleName());
            }
        }
        this.e = fldVar;
    }

    public static void g(ne1 ne1Var, int i) {
        gtf gtfVar = ne1Var.h;
        if (gtfVar.q) {
            gtfVar.q = false;
            kg9 kg9Var = gtfVar.n;
            if (kg9Var != null) {
                ynf ynfVar = gtfVar.m;
                n4f.e("Must be called from the main thread.");
                if (ynfVar != null) {
                    kg9Var.i.remove(ynfVar);
                }
            }
            gtfVar.c.T(null);
            rn2 rn2Var = gtfVar.h;
            if (rn2Var != null) {
                rn2Var.K();
                rn2Var.f = null;
            }
            rn2 rn2Var2 = gtfVar.i;
            if (rn2Var2 != null) {
                rn2Var2.K();
                rn2Var2.f = null;
            }
            z17 z17Var = gtfVar.p;
            if (z17Var != null) {
                z17Var.q0(null, null);
                gtfVar.p.s0(new MediaMetadataCompat(new Bundle()));
                gtfVar.j(0, null);
            }
            z17 z17Var2 = gtfVar.p;
            if (z17Var2 != null) {
                z17Var2.n0(false);
                m17 m17Var = (m17) gtfVar.p.b;
                MediaSession mediaSession = m17Var.a;
                m17Var.e.kill();
                if (Build.VERSION.SDK_INT == 27) {
                    try {
                        Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                        declaredField.setAccessible(true);
                        Handler handler = (Handler) declaredField.get(mediaSession);
                        if (handler != null) {
                            handler.removeCallbacksAndMessages(null);
                        }
                    } catch (Exception e) {
                        Log.w("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
                    }
                }
                mediaSession.setCallback(null);
                m17Var.b.a.set(null);
                mediaSession.release();
                gtfVar.p = null;
            }
            gtfVar.n = null;
            gtfVar.o = null;
            gtfVar.h();
            if (i == 0) {
                gtfVar.i();
            }
        }
        asd asdVar = ne1Var.i;
        if (asdVar != null) {
            grb b = hrb.b();
            b.a = tj5.e;
            b.d = (char) 8403;
            asdVar.e(1, b.a());
            asdVar.h();
            hc6 hc6Var = ap3.u(asdVar.g, asdVar.l, "castDeviceControllerListenerKey").b;
            n4f.i(hc6Var, "Key must not be null");
            asdVar.c(hc6Var, 8415);
            ne1Var.i = null;
        }
        ne1Var.k = null;
        kg9 kg9Var2 = ne1Var.j;
        if (kg9Var2 != null) {
            kg9Var2.v(null);
            ne1Var.j = null;
        }
    }

    public static void h(ne1 ne1Var, String str, Task task) {
        ui6 ui6Var = m;
        fld fldVar = ne1Var.e;
        if (fldVar == null) {
            return;
        }
        byte b = 0;
        try {
            if (!task.isSuccessful()) {
                Exception exception = task.getException();
                if (!(exception instanceof oo)) {
                    ukd ukdVar = (ukd) fldVar;
                    Parcel R = ukdVar.R();
                    R.writeInt(2476);
                    ukdVar.V(R, 5);
                    return;
                }
                int statusCode = ((oo) exception).getStatusCode();
                ukd ukdVar2 = (ukd) fldVar;
                Parcel R2 = ukdVar2.R();
                R2.writeInt(statusCode);
                ukdVar2.V(R2, 5);
                return;
            }
            fmf fmfVar = (fmf) task.getResult();
            Status status = fmfVar.a;
            if (!status.b()) {
                ui6Var.b("%s() -> failure result", str);
                int i = status.a;
                ukd ukdVar3 = (ukd) fldVar;
                Parcel R3 = ukdVar3.R();
                R3.writeInt(i);
                ukdVar3.V(R3, 5);
                return;
            }
            ui6Var.b("%s() -> success result", str);
            kg9 kg9Var = new kg9(new zld());
            ne1Var.j = kg9Var;
            kg9Var.v(ne1Var.i);
            ne1Var.j.p(new ynf(ne1Var, b));
            ne1Var.j.u();
            gtf gtfVar = ne1Var.h;
            kg9 kg9Var2 = ne1Var.j;
            n4f.e("Must be called from the main thread.");
            gtfVar.a(kg9Var2, ne1Var.k);
            js jsVar = fmfVar.b;
            n4f.h(jsVar);
            String str2 = fmfVar.c;
            String str3 = fmfVar.d;
            n4f.h(str3);
            boolean z = fmfVar.e;
            ukd ukdVar4 = (ukd) fldVar;
            Parcel R4 = ukdVar4.R();
            itd.c(R4, jsVar);
            R4.writeString(str2);
            R4.writeString(str3);
            R4.writeInt(z ? 1 : 0);
            ukdVar4.V(R4, 4);
        } catch (RemoteException e) {
            ui6Var.a(e, "Unable to call %s on %s.", "methods", fld.class.getSimpleName());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(Bundle bundle) {
        boolean z;
        hnd hndVar = this.a;
        ui6 ui6Var = pfa.b;
        CastDevice b = CastDevice.b(bundle);
        this.k = b;
        if (b != null) {
            asd asdVar = this.i;
            if (asdVar != null) {
                grb b2 = hrb.b();
                b2.a = tj5.e;
                b2.d = (char) 8403;
                asdVar.e(1, b2.a());
                asdVar.h();
                hc6 hc6Var = ap3.u(asdVar.g, asdVar.l, "castDeviceControllerListenerKey").b;
                n4f.i(hc6Var, "Key must not be null");
                asdVar.c(hc6Var, 8415);
                this.i = null;
            }
            m.b("Acquiring a connection to Google Play Services for %s", this.k);
            CastDevice castDevice = this.k;
            n4f.h(castDevice);
            Bundle bundle2 = new Bundle();
            me1 me1Var = this.f;
            ke1 ke1Var = me1Var == null ? null : me1Var.f;
            xu7 xu7Var = ke1Var != null ? ke1Var.d : null;
            boolean z2 = ke1Var != null && ke1Var.e;
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_FRAMEWORK_NOTIFICATION_ENABLED", xu7Var != null);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_REMOTE_CONTROL_NOTIFICATION_ENABLED", z2);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_ALWAYS_FOLLOW_SESSION_ENABLED", this.g.f);
            z17 z17Var = new z17(castDevice, new ruf(this));
            z17Var.d = bundle2;
            he1 he1Var = new he1(z17Var);
            Context context = this.c;
            int i = ie1.a;
            asd asdVar2 = new asd(context, he1Var);
            asdVar2.F.add(new iid(this));
            this.i = asdVar2;
            jc6 u = ap3.u(asdVar2.g, asdVar2.l, "castDeviceControllerListenerKey");
            vf9 vf9Var = new vf9();
            vf9Var.e = true;
            egd egdVar = new egd((Object) asdVar2, (byte) 3);
            fcf fcfVar = fcf.f;
            vf9Var.c = u;
            vf9Var.a = egdVar;
            vf9Var.b = fcfVar;
            vf9Var.d = new ab4[]{lrd.a};
            vf9Var.f = (short) 8428;
            asdVar2.b(vf9Var.a());
            return;
        }
        n4f.e("Must be called from the main thread.");
        if (hndVar != null) {
            try {
                umd umdVar = (umd) hndVar;
                Parcel T = umdVar.T(umdVar.R(), 9);
                int i2 = itd.a;
                z = T.readInt() != 0;
                T.recycle();
            } catch (RemoteException e) {
                ui6Var.a(e, "Unable to call %s on %s.", "isResuming", hnd.class.getSimpleName());
            }
            if (z) {
                if (hndVar != null) {
                    try {
                        umd umdVar2 = (umd) hndVar;
                        Parcel R = umdVar2.R();
                        R.writeInt(2151);
                        umdVar2.V(R, 12);
                        return;
                    } catch (RemoteException e2) {
                        ui6Var.a(e2, "Unable to call %s on %s.", "notifyFailedToStartSession", hnd.class.getSimpleName());
                        return;
                    }
                }
                return;
            }
            if (hndVar != null) {
                try {
                    umd umdVar3 = (umd) hndVar;
                    Parcel R2 = umdVar3.R();
                    R2.writeInt(2153);
                    umdVar3.V(R2, 15);
                    return;
                } catch (RemoteException e3) {
                    ui6Var.a(e3, "Unable to call %s on %s.", "notifyFailedToResumeSession", hnd.class.getSimpleName());
                    return;
                }
            }
            return;
        }
        z = false;
        if (z) {
        }
    }
}
