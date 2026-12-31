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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class oe1 extends tca {
    public static final ii6 m = new ii6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final xlg e;
    public final ne1 f;
    public final eqg g;
    public final pti h;
    public psg i;
    public ie9 j;
    public CastDevice k;
    public ina l;

    public oe1(Context context, String str, String str2, ne1 ne1Var, eqg eqgVar, pti ptiVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = ne1Var;
        this.g = eqgVar;
        this.h = ptiVar;
        jo5 f = f();
        mjg mjgVar = new mjg(this);
        ii6 ii6Var = lkg.a;
        xlg xlgVar = null;
        if (f != null) {
            try {
                xlgVar = lkg.b(context).Z(ne1Var, f, mjgVar);
            } catch (RemoteException | mk7 e) {
                lkg.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", glg.class.getSimpleName());
            }
        }
        this.e = xlgVar;
    }

    public static void g(oe1 oe1Var, int i) {
        pti ptiVar = oe1Var.h;
        if (ptiVar.q) {
            ptiVar.q = false;
            ie9 ie9Var = ptiVar.n;
            if (ie9Var != null) {
                hoi hoiVar = ptiVar.m;
                z6i.e("Must be called from the main thread.");
                if (hoiVar != null) {
                    ie9Var.i.remove(hoiVar);
                }
            }
            ptiVar.c.T(null);
            hm2 hm2Var = ptiVar.h;
            if (hm2Var != null) {
                hm2Var.P();
                hm2Var.f = null;
            }
            hm2 hm2Var2 = ptiVar.i;
            if (hm2Var2 != null) {
                hm2Var2.P();
                hm2Var2.f = null;
            }
            f17 f17Var = ptiVar.p;
            if (f17Var != null) {
                f17Var.m0(null, null);
                ptiVar.p.q0(new MediaMetadataCompat(new Bundle()));
                ptiVar.j(0, null);
            }
            f17 f17Var2 = ptiVar.p;
            if (f17Var2 != null) {
                f17Var2.k0(false);
                s07 s07Var = (s07) ptiVar.p.b;
                MediaSession mediaSession = s07Var.a;
                s07Var.e.kill();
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
                s07Var.b.a.set(null);
                mediaSession.release();
                ptiVar.p = null;
            }
            ptiVar.n = null;
            ptiVar.o = null;
            ptiVar.h();
            if (i == 0) {
                ptiVar.i();
            }
        }
        psg psgVar = oe1Var.i;
        if (psgVar != null) {
            wqe b = xqe.b();
            b.a = ojh.e;
            b.d = (char) 8403;
            psgVar.e(1, b.a());
            psgVar.h();
            jb6 jb6Var = bn3.j(psgVar.g, psgVar.l, "castDeviceControllerListenerKey").b;
            z6i.i(jb6Var, "Key must not be null");
            psgVar.c(jb6Var, 8415);
            oe1Var.i = null;
        }
        oe1Var.k = null;
        ie9 ie9Var2 = oe1Var.j;
        if (ie9Var2 != null) {
            ie9Var2.v(null);
            oe1Var.j = null;
        }
    }

    public static void h(oe1 oe1Var, String str, Task task) {
        ii6 ii6Var = m;
        xlg xlgVar = oe1Var.e;
        if (xlgVar == null) {
            return;
        }
        byte b = 0;
        try {
            if (!task.isSuccessful()) {
                Exception exception = task.getException();
                if (!(exception instanceof pp)) {
                    mlg mlgVar = (mlg) xlgVar;
                    Parcel R = mlgVar.R();
                    R.writeInt(2476);
                    mlgVar.V(R, 5);
                    return;
                }
                int statusCode = ((pp) exception).getStatusCode();
                mlg mlgVar2 = (mlg) xlgVar;
                Parcel R2 = mlgVar2.R();
                R2.writeInt(statusCode);
                mlgVar2.V(R2, 5);
                return;
            }
            omi omiVar = (omi) task.getResult();
            Status status = omiVar.a;
            if (!status.b()) {
                ii6Var.b("%s() -> failure result", str);
                int i = status.a;
                mlg mlgVar3 = (mlg) xlgVar;
                Parcel R3 = mlgVar3.R();
                R3.writeInt(i);
                mlgVar3.V(R3, 5);
                return;
            }
            ii6Var.b("%s() -> success result", str);
            ie9 ie9Var = new ie9(new qmg());
            oe1Var.j = ie9Var;
            ie9Var.v(oe1Var.i);
            oe1Var.j.p(new hoi(oe1Var, b));
            oe1Var.j.u();
            pti ptiVar = oe1Var.h;
            ie9 ie9Var2 = oe1Var.j;
            z6i.e("Must be called from the main thread.");
            ptiVar.a(ie9Var2, oe1Var.k);
            kt ktVar = omiVar.b;
            z6i.h(ktVar);
            String str2 = omiVar.c;
            String str3 = omiVar.d;
            z6i.h(str3);
            boolean z = omiVar.e;
            mlg mlgVar4 = (mlg) xlgVar;
            Parcel R4 = mlgVar4.R();
            ytg.c(R4, ktVar);
            R4.writeString(str2);
            R4.writeString(str3);
            R4.writeInt(z ? 1 : 0);
            mlgVar4.V(R4, 4);
        } catch (RemoteException e) {
            ii6Var.a(e, "Unable to call %s on %s.", "methods", xlg.class.getSimpleName());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(Bundle bundle) {
        boolean z;
        yng yngVar = this.a;
        ii6 ii6Var = tca.b;
        CastDevice b = CastDevice.b(bundle);
        this.k = b;
        if (b != null) {
            psg psgVar = this.i;
            if (psgVar != null) {
                wqe b2 = xqe.b();
                b2.a = ojh.e;
                b2.d = (char) 8403;
                psgVar.e(1, b2.a());
                psgVar.h();
                jb6 jb6Var = bn3.j(psgVar.g, psgVar.l, "castDeviceControllerListenerKey").b;
                z6i.i(jb6Var, "Key must not be null");
                psgVar.c(jb6Var, 8415);
                this.i = null;
            }
            m.b("Acquiring a connection to Google Play Services for %s", this.k);
            CastDevice castDevice = this.k;
            z6i.h(castDevice);
            Bundle bundle2 = new Bundle();
            ne1 ne1Var = this.f;
            le1 le1Var = ne1Var == null ? null : ne1Var.f;
            cu7 cu7Var = le1Var != null ? le1Var.d : null;
            boolean z2 = le1Var != null && le1Var.e;
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_FRAMEWORK_NOTIFICATION_ENABLED", cu7Var != null);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_REMOTE_CONTROL_NOTIFICATION_ENABLED", z2);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_ALWAYS_FOLLOW_SESSION_ENABLED", this.g.f);
            f17 f17Var = new f17(castDevice, new zui(this));
            f17Var.d = bundle2;
            ie1 ie1Var = new ie1(f17Var);
            Context context = this.c;
            int i = je1.a;
            psg psgVar2 = new psg(context, ie1Var);
            psgVar2.F.add(new ejg(this));
            this.i = psgVar2;
            lb6 j = bn3.j(psgVar2.g, psgVar2.l, "castDeviceControllerListenerKey");
            td9 td9Var = new td9();
            td9Var.e = true;
            y6g y6gVar = new y6g((Object) psgVar2, (byte) 5);
            wii wiiVar = wii.f;
            td9Var.c = j;
            td9Var.a = y6gVar;
            td9Var.b = wiiVar;
            td9Var.d = new sa4[]{lsg.a};
            td9Var.f = (short) 8428;
            psgVar2.b(td9Var.a());
            return;
        }
        z6i.e("Must be called from the main thread.");
        if (yngVar != null) {
            try {
                lng lngVar = (lng) yngVar;
                Parcel T = lngVar.T(lngVar.R(), 9);
                int i2 = ytg.a;
                z = T.readInt() != 0;
                T.recycle();
            } catch (RemoteException e) {
                ii6Var.a(e, "Unable to call %s on %s.", "isResuming", yng.class.getSimpleName());
            }
            if (z) {
                if (yngVar != null) {
                    try {
                        lng lngVar2 = (lng) yngVar;
                        Parcel R = lngVar2.R();
                        R.writeInt(2151);
                        lngVar2.V(R, 12);
                        return;
                    } catch (RemoteException e2) {
                        ii6Var.a(e2, "Unable to call %s on %s.", "notifyFailedToStartSession", yng.class.getSimpleName());
                        return;
                    }
                }
                return;
            }
            if (yngVar != null) {
                try {
                    lng lngVar3 = (lng) yngVar;
                    Parcel R2 = lngVar3.R();
                    R2.writeInt(2153);
                    lngVar3.V(R2, 15);
                    return;
                } catch (RemoteException e3) {
                    ii6Var.a(e3, "Unable to call %s on %s.", "notifyFailedToResumeSession", yng.class.getSimpleName());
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
