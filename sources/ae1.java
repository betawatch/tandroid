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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ae1 extends sda {
    public static final ph6 m = new ph6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final qid e;
    public final zd1 f;
    public final and g;
    public final rqf h;
    public kpd i;
    public oe9 j;
    public CastDevice k;
    public nsd l;

    public ae1(Context context, String str, String str2, zd1 zd1Var, and andVar, rqf rqfVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = zd1Var;
        this.g = andVar;
        this.h = rqfVar;
        bo5 f = f();
        cgd cgdVar = new cgd(this);
        ph6 ph6Var = ehd.a;
        qid qidVar = null;
        if (f != null) {
            try {
                qidVar = ehd.b(context).Z(zd1Var, f, cgdVar);
            } catch (RemoteException | lk7 e) {
                ehd.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", zhd.class.getSimpleName());
            }
        }
        this.e = qidVar;
    }

    public static void g(ae1 ae1Var, int i) {
        rqf rqfVar = ae1Var.h;
        if (rqfVar.q) {
            rqfVar.q = false;
            oe9 oe9Var = rqfVar.n;
            if (oe9Var != null) {
                jlf jlfVar = rqfVar.m;
                w1f.e("Must be called from the main thread.");
                if (jlfVar != null) {
                    oe9Var.i.remove(jlfVar);
                }
            }
            rqfVar.c.T(null);
            dn2 dn2Var = rqfVar.h;
            if (dn2Var != null) {
                dn2Var.K();
                dn2Var.f = null;
            }
            dn2 dn2Var2 = rqfVar.i;
            if (dn2Var2 != null) {
                dn2Var2.K();
                dn2Var2.f = null;
            }
            v07 v07Var = rqfVar.p;
            if (v07Var != null) {
                v07Var.p0(null, null);
                rqfVar.p.s0(new MediaMetadataCompat(new Bundle()));
                rqfVar.j(0, null);
            }
            v07 v07Var2 = rqfVar.p;
            if (v07Var2 != null) {
                v07Var2.m0(false);
                i07 i07Var = (i07) rqfVar.p.b;
                MediaSession mediaSession = i07Var.a;
                i07Var.e.kill();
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
                i07Var.b.a.set(null);
                mediaSession.release();
                rqfVar.p = null;
            }
            rqfVar.n = null;
            rqfVar.o = null;
            rqfVar.h();
            if (i == 0) {
                rqfVar.i();
            }
        }
        kpd kpdVar = ae1Var.i;
        if (kpdVar != null) {
            zob b = apb.b();
            b.a = qi5.e;
            b.d = (char) 8403;
            kpdVar.e(1, b.a());
            kpdVar.h();
            cb6 cb6Var = fo3.z(kpdVar.g, kpdVar.l, "castDeviceControllerListenerKey").b;
            w1f.i(cb6Var, "Key must not be null");
            kpdVar.c(cb6Var, 8415);
            ae1Var.i = null;
        }
        ae1Var.k = null;
        oe9 oe9Var2 = ae1Var.j;
        if (oe9Var2 != null) {
            oe9Var2.v(null);
            ae1Var.j = null;
        }
    }

    public static void h(ae1 ae1Var, String str, Task task) {
        ph6 ph6Var = m;
        qid qidVar = ae1Var.e;
        if (qidVar == null) {
            return;
        }
        byte b = 0;
        try {
            if (!task.isSuccessful()) {
                Exception exception = task.getException();
                if (!(exception instanceof zn)) {
                    fid fidVar = (fid) qidVar;
                    Parcel R = fidVar.R();
                    R.writeInt(2476);
                    fidVar.V(R, 5);
                    return;
                }
                int statusCode = ((zn) exception).getStatusCode();
                fid fidVar2 = (fid) qidVar;
                Parcel R2 = fidVar2.R();
                R2.writeInt(statusCode);
                fidVar2.V(R2, 5);
                return;
            }
            qjf qjfVar = (qjf) task.getResult();
            Status status = qjfVar.a;
            if (!status.b()) {
                ph6Var.b("%s() -> failure result", str);
                int i = status.a;
                fid fidVar3 = (fid) qidVar;
                Parcel R3 = fidVar3.R();
                R3.writeInt(i);
                fidVar3.V(R3, 5);
                return;
            }
            ph6Var.b("%s() -> success result", str);
            oe9 oe9Var = new oe9(new jjd());
            ae1Var.j = oe9Var;
            oe9Var.v(ae1Var.i);
            ae1Var.j.p(new jlf(ae1Var, b));
            ae1Var.j.u();
            rqf rqfVar = ae1Var.h;
            oe9 oe9Var2 = ae1Var.j;
            w1f.e("Must be called from the main thread.");
            rqfVar.a(oe9Var2, ae1Var.k);
            vr vrVar = qjfVar.b;
            w1f.h(vrVar);
            String str2 = qjfVar.c;
            String str3 = qjfVar.d;
            w1f.h(str3);
            boolean z = qjfVar.e;
            fid fidVar4 = (fid) qidVar;
            Parcel R4 = fidVar4.R();
            sqd.c(R4, vrVar);
            R4.writeString(str2);
            R4.writeString(str3);
            R4.writeInt(z ? 1 : 0);
            fidVar4.V(R4, 4);
        } catch (RemoteException e) {
            ph6Var.a(e, "Unable to call %s on %s.", "methods", qid.class.getSimpleName());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(Bundle bundle) {
        boolean z;
        rkd rkdVar = this.a;
        ph6 ph6Var = sda.b;
        CastDevice b = CastDevice.b(bundle);
        this.k = b;
        if (b != null) {
            kpd kpdVar = this.i;
            if (kpdVar != null) {
                zob b2 = apb.b();
                b2.a = qi5.e;
                b2.d = (char) 8403;
                kpdVar.e(1, b2.a());
                kpdVar.h();
                cb6 cb6Var = fo3.z(kpdVar.g, kpdVar.l, "castDeviceControllerListenerKey").b;
                w1f.i(cb6Var, "Key must not be null");
                kpdVar.c(cb6Var, 8415);
                this.i = null;
            }
            m.b("Acquiring a connection to Google Play Services for %s", this.k);
            CastDevice castDevice = this.k;
            w1f.h(castDevice);
            Bundle bundle2 = new Bundle();
            zd1 zd1Var = this.f;
            xd1 xd1Var = zd1Var == null ? null : zd1Var.f;
            ts7 ts7Var = xd1Var != null ? xd1Var.d : null;
            boolean z2 = xd1Var != null && xd1Var.e;
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_FRAMEWORK_NOTIFICATION_ENABLED", ts7Var != null);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_REMOTE_CONTROL_NOTIFICATION_ENABLED", z2);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_ALWAYS_FOLLOW_SESSION_ENABLED", this.g.f);
            v07 v07Var = new v07(castDevice, new bsf(this));
            v07Var.d = bundle2;
            ud1 ud1Var = new ud1(v07Var);
            Context context = this.c;
            int i = vd1.a;
            kpd kpdVar2 = new kpd(context, ud1Var);
            kpdVar2.F.add(new ufd(this));
            this.i = kpdVar2;
            eb6 z3 = fo3.z(kpdVar2.g, kpdVar2.l, "castDeviceControllerListenerKey");
            zd9 zd9Var = new zd9();
            zd9Var.e = true;
            ic9 ic9Var = new ic9(kpdVar2, (byte) 27);
            q9f q9fVar = q9f.f;
            zd9Var.c = z3;
            zd9Var.a = ic9Var;
            zd9Var.b = q9fVar;
            zd9Var.d = new ha4[]{vod.a};
            zd9Var.f = (short) 8428;
            kpdVar2.b(zd9Var.a());
            return;
        }
        w1f.e("Must be called from the main thread.");
        if (rkdVar != null) {
            try {
                ekd ekdVar = (ekd) rkdVar;
                Parcel T = ekdVar.T(ekdVar.R(), 9);
                int i2 = sqd.a;
                z = T.readInt() != 0;
                T.recycle();
            } catch (RemoteException e) {
                ph6Var.a(e, "Unable to call %s on %s.", "isResuming", rkd.class.getSimpleName());
            }
            if (z) {
                if (rkdVar != null) {
                    try {
                        ekd ekdVar2 = (ekd) rkdVar;
                        Parcel R = ekdVar2.R();
                        R.writeInt(2151);
                        ekdVar2.V(R, 12);
                        return;
                    } catch (RemoteException e2) {
                        ph6Var.a(e2, "Unable to call %s on %s.", "notifyFailedToStartSession", rkd.class.getSimpleName());
                        return;
                    }
                }
                return;
            }
            if (rkdVar != null) {
                try {
                    ekd ekdVar3 = (ekd) rkdVar;
                    Parcel R2 = ekdVar3.R();
                    R2.writeInt(2153);
                    ekdVar3.V(R2, 15);
                    return;
                } catch (RemoteException e3) {
                    ph6Var.a(e3, "Unable to call %s on %s.", "notifyFailedToResumeSession", rkd.class.getSimpleName());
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
