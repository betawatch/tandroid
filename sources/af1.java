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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class af1 extends xha {
    public static final zk6 m = new zk6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final pnd e;
    public final ze1 f;
    public final yrd g;
    public final qvf h;
    public iud i;
    public ri9 j;
    public CastDevice k;
    public rid l;

    public af1(Context context, String str, String str2, ze1 ze1Var, yrd yrdVar, qvf qvfVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = ze1Var;
        this.g = yrdVar;
        this.h = qvfVar;
        hr5 f = f();
        bld bldVar = new bld(this);
        zk6 zk6Var = dmd.a;
        pnd pndVar = null;
        if (f != null) {
            try {
                pndVar = dmd.b(context).Z(ze1Var, f, bldVar);
            } catch (RemoteException | ln7 e) {
                dmd.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", ymd.class.getSimpleName());
            }
        }
        this.e = pndVar;
    }

    public static void g(af1 af1Var, int i) {
        qvf qvfVar = af1Var.h;
        if (qvfVar.q) {
            qvfVar.q = false;
            ri9 ri9Var = qvfVar.n;
            if (ri9Var != null) {
                iqf iqfVar = qvfVar.m;
                z6f.e("Must be called from the main thread.");
                if (iqfVar != null) {
                    ri9Var.i.remove(iqfVar);
                }
            }
            qvfVar.c.T(null);
            mo2 mo2Var = qvfVar.h;
            if (mo2Var != null) {
                mo2Var.K();
                mo2Var.f = null;
            }
            mo2 mo2Var2 = qvfVar.i;
            if (mo2Var2 != null) {
                mo2Var2.K();
                mo2Var2.f = null;
            }
            s37 s37Var = qvfVar.p;
            if (s37Var != null) {
                s37Var.l0(null, null);
                qvfVar.p.n0(new MediaMetadataCompat(new Bundle()));
                qvfVar.j(0, null);
            }
            s37 s37Var2 = qvfVar.p;
            if (s37Var2 != null) {
                s37Var2.j0(false);
                f37 f37Var = (f37) qvfVar.p.b;
                MediaSession mediaSession = f37Var.a;
                f37Var.e.kill();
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
                f37Var.b.a.set(null);
                mediaSession.release();
                qvfVar.p = null;
            }
            qvfVar.n = null;
            qvfVar.o = null;
            qvfVar.h();
            if (i == 0) {
                qvfVar.i();
            }
        }
        iud iudVar = af1Var.i;
        if (iudVar != null) {
            qtb b = rtb.b();
            b.a = xl5.e;
            b.d = (char) 8403;
            iudVar.e(1, b.a());
            iudVar.h();
            me6 me6Var = t64.j0(iudVar.g, iudVar.l, "castDeviceControllerListenerKey").b;
            z6f.i(me6Var, "Key must not be null");
            iudVar.c(me6Var, 8415);
            af1Var.i = null;
        }
        af1Var.k = null;
        ri9 ri9Var2 = af1Var.j;
        if (ri9Var2 != null) {
            ri9Var2.v(null);
            af1Var.j = null;
        }
    }

    public static void h(af1 af1Var, String str, Task task) {
        zk6 zk6Var = m;
        pnd pndVar = af1Var.e;
        if (pndVar == null) {
            return;
        }
        byte b = 0;
        try {
            if (!task.isSuccessful()) {
                Exception exception = task.getException();
                if (!(exception instanceof bp)) {
                    end endVar = (end) pndVar;
                    Parcel R = endVar.R();
                    R.writeInt(2476);
                    endVar.V(R, 5);
                    return;
                }
                int statusCode = ((bp) exception).getStatusCode();
                end endVar2 = (end) pndVar;
                Parcel R2 = endVar2.R();
                R2.writeInt(statusCode);
                endVar2.V(R2, 5);
                return;
            }
            oof oofVar = (oof) task.getResult();
            Status status = oofVar.a;
            if (!status.b()) {
                zk6Var.b("%s() -> failure result", str);
                int i = status.a;
                end endVar3 = (end) pndVar;
                Parcel R3 = endVar3.R();
                R3.writeInt(i);
                endVar3.V(R3, 5);
                return;
            }
            zk6Var.b("%s() -> success result", str);
            ri9 ri9Var = new ri9(new iod());
            af1Var.j = ri9Var;
            ri9Var.v(af1Var.i);
            af1Var.j.p(new iqf(af1Var, b));
            af1Var.j.u();
            qvf qvfVar = af1Var.h;
            ri9 ri9Var2 = af1Var.j;
            z6f.e("Must be called from the main thread.");
            qvfVar.a(ri9Var2, af1Var.k);
            vs vsVar = oofVar.b;
            z6f.h(vsVar);
            String str2 = oofVar.c;
            String str3 = oofVar.d;
            z6f.h(str3);
            boolean z = oofVar.e;
            end endVar4 = (end) pndVar;
            Parcel R4 = endVar4.R();
            qvd.c(R4, vsVar);
            R4.writeString(str2);
            R4.writeString(str3);
            R4.writeInt(z ? 1 : 0);
            endVar4.V(R4, 4);
        } catch (RemoteException e) {
            zk6Var.a(e, "Unable to call %s on %s.", "methods", pnd.class.getSimpleName());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(Bundle bundle) {
        boolean z;
        qpd qpdVar = this.a;
        zk6 zk6Var = xha.b;
        CastDevice b = CastDevice.b(bundle);
        this.k = b;
        if (b != null) {
            iud iudVar = this.i;
            if (iudVar != null) {
                qtb b2 = rtb.b();
                b2.a = xl5.e;
                b2.d = (char) 8403;
                iudVar.e(1, b2.a());
                iudVar.h();
                me6 me6Var = t64.j0(iudVar.g, iudVar.l, "castDeviceControllerListenerKey").b;
                z6f.i(me6Var, "Key must not be null");
                iudVar.c(me6Var, 8415);
                this.i = null;
            }
            m.b("Acquiring a connection to Google Play Services for %s", this.k);
            CastDevice castDevice = this.k;
            z6f.h(castDevice);
            Bundle bundle2 = new Bundle();
            ze1 ze1Var = this.f;
            xe1 xe1Var = ze1Var == null ? null : ze1Var.f;
            uw7 uw7Var = xe1Var != null ? xe1Var.d : null;
            boolean z2 = xe1Var != null && xe1Var.e;
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_FRAMEWORK_NOTIFICATION_ENABLED", uw7Var != null);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_REMOTE_CONTROL_NOTIFICATION_ENABLED", z2);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_ALWAYS_FOLLOW_SESSION_ENABLED", this.g.f);
            s37 s37Var = new s37(castDevice, new axf(this));
            s37Var.d = bundle2;
            ue1 ue1Var = new ue1(s37Var);
            Context context = this.c;
            int i = ve1.a;
            iud iudVar2 = new iud(context, ue1Var);
            iudVar2.F.add(new tkd(this));
            this.i = iudVar2;
            oe6 j0 = t64.j0(iudVar2.g, iudVar2.l, "castDeviceControllerListenerKey");
            ci9 ci9Var = new ci9();
            ci9Var.e = true;
            uz8 uz8Var = new uz8(iudVar2, (byte) 28);
            oef oefVar = oef.f;
            ci9Var.c = j0;
            ci9Var.a = uz8Var;
            ci9Var.b = oefVar;
            ci9Var.d = new vb4[]{ttd.a};
            ci9Var.f = (short) 8428;
            iudVar2.b(ci9Var.a());
            return;
        }
        z6f.e("Must be called from the main thread.");
        if (qpdVar != null) {
            try {
                dpd dpdVar = (dpd) qpdVar;
                Parcel T = dpdVar.T(dpdVar.R(), 9);
                int i2 = qvd.a;
                z = T.readInt() != 0;
                T.recycle();
            } catch (RemoteException e) {
                zk6Var.a(e, "Unable to call %s on %s.", "isResuming", qpd.class.getSimpleName());
            }
            if (z) {
                if (qpdVar != null) {
                    try {
                        dpd dpdVar2 = (dpd) qpdVar;
                        Parcel R = dpdVar2.R();
                        R.writeInt(2151);
                        dpdVar2.V(R, 12);
                        return;
                    } catch (RemoteException e2) {
                        zk6Var.a(e2, "Unable to call %s on %s.", "notifyFailedToStartSession", qpd.class.getSimpleName());
                        return;
                    }
                }
                return;
            }
            if (qpdVar != null) {
                try {
                    dpd dpdVar3 = (dpd) qpdVar;
                    Parcel R2 = dpdVar3.R();
                    R2.writeInt(2153);
                    dpdVar3.V(R2, 15);
                    return;
                } catch (RemoteException e3) {
                    zk6Var.a(e3, "Unable to call %s on %s.", "notifyFailedToResumeSession", qpd.class.getSimpleName());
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
