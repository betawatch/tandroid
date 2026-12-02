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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class me1 extends iea {
    public static final ji6 m = new ji6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final qjd e;
    public final le1 f;
    public final bod g;
    public final srf h;
    public lqd i;
    public ff9 j;
    public CastDevice k;
    public nhe l;

    public me1(Context context, String str, String str2, le1 le1Var, bod bodVar, srf srfVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = le1Var;
        this.g = bodVar;
        this.h = srfVar;
        vo5 f = f();
        chd chdVar = new chd(this);
        ji6 ji6Var = eid.a;
        qjd qjdVar = null;
        if (f != null) {
            try {
                qjdVar = eid.b(context).Z(le1Var, f, chdVar);
            } catch (RemoteException | el7 e) {
                eid.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", zid.class.getSimpleName());
            }
        }
        this.e = qjdVar;
    }

    public static void g(me1 me1Var, int i) {
        srf srfVar = me1Var.h;
        if (srfVar.q) {
            srfVar.q = false;
            ff9 ff9Var = srfVar.n;
            if (ff9Var != null) {
                kmf kmfVar = srfVar.m;
                v2f.e("Must be called from the main thread.");
                if (kmfVar != null) {
                    ff9Var.i.remove(kmfVar);
                }
            }
            srfVar.c.T(null);
            rn2 rn2Var = srfVar.h;
            if (rn2Var != null) {
                rn2Var.K();
                rn2Var.f = null;
            }
            rn2 rn2Var2 = srfVar.i;
            if (rn2Var2 != null) {
                rn2Var2.K();
                rn2Var2.f = null;
            }
            o17 o17Var = srfVar.p;
            if (o17Var != null) {
                o17Var.q0(null, null);
                srfVar.p.s0(new MediaMetadataCompat(new Bundle()));
                srfVar.j(0, null);
            }
            o17 o17Var2 = srfVar.p;
            if (o17Var2 != null) {
                o17Var2.n0(false);
                b17 b17Var = (b17) srfVar.p.b;
                MediaSession mediaSession = b17Var.a;
                b17Var.e.kill();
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
                b17Var.b.a.set(null);
                mediaSession.release();
                srfVar.p = null;
            }
            srfVar.n = null;
            srfVar.o = null;
            srfVar.h();
            if (i == 0) {
                srfVar.i();
            }
        }
        lqd lqdVar = me1Var.i;
        if (lqdVar != null) {
            tpb b = upb.b();
            b.a = kj5.e;
            b.d = (char) 8403;
            lqdVar.e(1, b.a());
            lqdVar.h();
            wb6 wb6Var = zo3.C(lqdVar.g, lqdVar.l, "castDeviceControllerListenerKey").b;
            v2f.i(wb6Var, "Key must not be null");
            lqdVar.c(wb6Var, 8415);
            me1Var.i = null;
        }
        me1Var.k = null;
        ff9 ff9Var2 = me1Var.j;
        if (ff9Var2 != null) {
            ff9Var2.v(null);
            me1Var.j = null;
        }
    }

    public static void h(me1 me1Var, String str, Task task) {
        ji6 ji6Var = m;
        qjd qjdVar = me1Var.e;
        if (qjdVar == null) {
            return;
        }
        byte b = 0;
        try {
            if (!task.isSuccessful()) {
                Exception exception = task.getException();
                if (!(exception instanceof no)) {
                    fjd fjdVar = (fjd) qjdVar;
                    Parcel R = fjdVar.R();
                    R.writeInt(2476);
                    fjdVar.V(R, 5);
                    return;
                }
                int statusCode = ((no) exception).getStatusCode();
                fjd fjdVar2 = (fjd) qjdVar;
                Parcel R2 = fjdVar2.R();
                R2.writeInt(statusCode);
                fjdVar2.V(R2, 5);
                return;
            }
            rkf rkfVar = (rkf) task.getResult();
            Status status = rkfVar.a;
            if (!status.b()) {
                ji6Var.b("%s() -> failure result", str);
                int i = status.a;
                fjd fjdVar3 = (fjd) qjdVar;
                Parcel R3 = fjdVar3.R();
                R3.writeInt(i);
                fjdVar3.V(R3, 5);
                return;
            }
            ji6Var.b("%s() -> success result", str);
            ff9 ff9Var = new ff9(new kkd());
            me1Var.j = ff9Var;
            ff9Var.v(me1Var.i);
            me1Var.j.p(new kmf(me1Var, b));
            me1Var.j.u();
            srf srfVar = me1Var.h;
            ff9 ff9Var2 = me1Var.j;
            v2f.e("Must be called from the main thread.");
            srfVar.a(ff9Var2, me1Var.k);
            is isVar = rkfVar.b;
            v2f.h(isVar);
            String str2 = rkfVar.c;
            String str3 = rkfVar.d;
            v2f.h(str3);
            boolean z = rkfVar.e;
            fjd fjdVar4 = (fjd) qjdVar;
            Parcel R4 = fjdVar4.R();
            trd.c(R4, isVar);
            R4.writeString(str2);
            R4.writeString(str3);
            R4.writeInt(z ? 1 : 0);
            fjdVar4.V(R4, 4);
        } catch (RemoteException e) {
            ji6Var.a(e, "Unable to call %s on %s.", "methods", qjd.class.getSimpleName());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(Bundle bundle) {
        boolean z;
        sld sldVar = this.a;
        ji6 ji6Var = iea.b;
        CastDevice b = CastDevice.b(bundle);
        this.k = b;
        byte b2 = 2;
        if (b != null) {
            lqd lqdVar = this.i;
            if (lqdVar != null) {
                tpb b3 = upb.b();
                b3.a = kj5.e;
                b3.d = (char) 8403;
                lqdVar.e(1, b3.a());
                lqdVar.h();
                wb6 wb6Var = zo3.C(lqdVar.g, lqdVar.l, "castDeviceControllerListenerKey").b;
                v2f.i(wb6Var, "Key must not be null");
                lqdVar.c(wb6Var, 8415);
                this.i = null;
            }
            m.b("Acquiring a connection to Google Play Services for %s", this.k);
            CastDevice castDevice = this.k;
            v2f.h(castDevice);
            Bundle bundle2 = new Bundle();
            le1 le1Var = this.f;
            je1 je1Var = le1Var == null ? null : le1Var.f;
            kt7 kt7Var = je1Var != null ? je1Var.d : null;
            boolean z2 = je1Var != null && je1Var.e;
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_FRAMEWORK_NOTIFICATION_ENABLED", kt7Var != null);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_REMOTE_CONTROL_NOTIFICATION_ENABLED", z2);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_ALWAYS_FOLLOW_SESSION_ENABLED", this.g.f);
            o17 o17Var = new o17(castDevice, new ctf(this));
            o17Var.d = bundle2;
            ge1 ge1Var = new ge1(o17Var);
            Context context = this.c;
            int i = he1.a;
            lqd lqdVar2 = new lqd(context, ge1Var);
            lqdVar2.F.add(new ugd(this));
            this.i = lqdVar2;
            yb6 C = zo3.C(lqdVar2.g, lqdVar2.l, "castDeviceControllerListenerKey");
            qe9 qe9Var = new qe9();
            qe9Var.e = true;
            xed xedVar = new xed(lqdVar2, b2);
            raf rafVar = raf.f;
            qe9Var.c = C;
            qe9Var.a = xedVar;
            qe9Var.b = rafVar;
            qe9Var.d = new bb4[]{wpd.a};
            qe9Var.f = (short) 8428;
            lqdVar2.b(qe9Var.a());
            return;
        }
        v2f.e("Must be called from the main thread.");
        if (sldVar != null) {
            try {
                fld fldVar = (fld) sldVar;
                Parcel T = fldVar.T(fldVar.R(), 9);
                int i2 = trd.a;
                z = T.readInt() != 0;
                T.recycle();
            } catch (RemoteException e) {
                ji6Var.a(e, "Unable to call %s on %s.", "isResuming", sld.class.getSimpleName());
            }
            if (z) {
                if (sldVar != null) {
                    try {
                        fld fldVar2 = (fld) sldVar;
                        Parcel R = fldVar2.R();
                        R.writeInt(2151);
                        fldVar2.V(R, 12);
                        return;
                    } catch (RemoteException e2) {
                        ji6Var.a(e2, "Unable to call %s on %s.", "notifyFailedToStartSession", sld.class.getSimpleName());
                        return;
                    }
                }
                return;
            }
            if (sldVar != null) {
                try {
                    fld fldVar3 = (fld) sldVar;
                    Parcel R2 = fldVar3.R();
                    R2.writeInt(2153);
                    fldVar3.V(R2, 15);
                    return;
                } catch (RemoteException e3) {
                    ji6Var.a(e3, "Unable to call %s on %s.", "notifyFailedToResumeSession", sld.class.getSimpleName());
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
