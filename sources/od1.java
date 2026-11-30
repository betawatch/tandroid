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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class od1 extends iba {
    public static final mf6 m = new mf6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final vfd e;
    public final nd1 f;
    public final ekd g;
    public final xnf h;
    public omd i;
    public dc9 j;
    public CastDevice k;
    public rde l;

    public od1(Context context, String str, String str2, nd1 nd1Var, ekd ekdVar, xnf xnfVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = nd1Var;
        this.g = ekdVar;
        this.h = xnfVar;
        zl5 f = f();
        hdd hddVar = new hdd(this);
        mf6 mf6Var = jed.a;
        vfd vfdVar = null;
        if (f != null) {
            try {
                vfdVar = jed.b(context).Z(nd1Var, f, hddVar);
            } catch (RemoteException | hi7 e) {
                jed.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", efd.class.getSimpleName());
            }
        }
        this.e = vfdVar;
    }

    public static void g(od1 od1Var, int i) {
        xnf xnfVar = od1Var.h;
        if (xnfVar.q) {
            xnfVar.q = false;
            dc9 dc9Var = xnfVar.n;
            if (dc9Var != null) {
                pif pifVar = xnfVar.m;
                vye.e("Must be called from the main thread.");
                if (pifVar != null) {
                    dc9Var.i.remove(pifVar);
                }
            }
            xnfVar.c.T(null);
            jm2 jm2Var = xnfVar.h;
            if (jm2Var != null) {
                jm2Var.J();
                jm2Var.f = null;
            }
            jm2 jm2Var2 = xnfVar.i;
            if (jm2Var2 != null) {
                jm2Var2.J();
                jm2Var2.f = null;
            }
            vy6 vy6Var = xnfVar.p;
            if (vy6Var != null) {
                vy6Var.p0(null, null);
                xnfVar.p.r0(new MediaMetadataCompat(new Bundle()));
                xnfVar.j(0, null);
            }
            vy6 vy6Var2 = xnfVar.p;
            if (vy6Var2 != null) {
                vy6Var2.n0(false);
                iy6 iy6Var = (iy6) xnfVar.p.b;
                MediaSession mediaSession = iy6Var.a;
                iy6Var.e.kill();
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
                iy6Var.b.a.set(null);
                mediaSession.release();
                xnfVar.p = null;
            }
            xnfVar.n = null;
            xnfVar.o = null;
            xnfVar.h();
            if (i == 0) {
                xnfVar.i();
            }
        }
        omd omdVar = od1Var.i;
        if (omdVar != null) {
            lmb b = mmb.b();
            b.a = og5.e;
            b.d = (char) 8403;
            omdVar.e(1, b.a());
            omdVar.h();
            b96 b96Var = jj3.T(omdVar.g, omdVar.l, "castDeviceControllerListenerKey").b;
            vye.i(b96Var, "Key must not be null");
            omdVar.c(b96Var, 8415);
            od1Var.i = null;
        }
        od1Var.k = null;
        dc9 dc9Var2 = od1Var.j;
        if (dc9Var2 != null) {
            dc9Var2.v(null);
            od1Var.j = null;
        }
    }

    public static void h(od1 od1Var, String str, Task task) {
        mf6 mf6Var = m;
        vfd vfdVar = od1Var.e;
        if (vfdVar == null) {
            return;
        }
        byte b = 0;
        try {
            if (!task.isSuccessful()) {
                Exception exception = task.getException();
                if (!(exception instanceof zn)) {
                    kfd kfdVar = (kfd) vfdVar;
                    Parcel R = kfdVar.R();
                    R.writeInt(2476);
                    kfdVar.V(R, 5);
                    return;
                }
                int statusCode = ((zn) exception).getStatusCode();
                kfd kfdVar2 = (kfd) vfdVar;
                Parcel R2 = kfdVar2.R();
                R2.writeInt(statusCode);
                kfdVar2.V(R2, 5);
                return;
            }
            wgf wgfVar = (wgf) task.getResult();
            Status status = wgfVar.a;
            if (!status.b()) {
                mf6Var.b("%s() -> failure result", str);
                int i = status.a;
                kfd kfdVar3 = (kfd) vfdVar;
                Parcel R3 = kfdVar3.R();
                R3.writeInt(i);
                kfdVar3.V(R3, 5);
                return;
            }
            mf6Var.b("%s() -> success result", str);
            dc9 dc9Var = new dc9(new ogd());
            od1Var.j = dc9Var;
            dc9Var.v(od1Var.i);
            od1Var.j.p(new pif(od1Var, b));
            od1Var.j.u();
            xnf xnfVar = od1Var.h;
            dc9 dc9Var2 = od1Var.j;
            vye.e("Must be called from the main thread.");
            xnfVar.a(dc9Var2, od1Var.k);
            wr wrVar = wgfVar.b;
            vye.h(wrVar);
            String str2 = wgfVar.c;
            String str3 = wgfVar.d;
            vye.h(str3);
            boolean z = wgfVar.e;
            kfd kfdVar4 = (kfd) vfdVar;
            Parcel R4 = kfdVar4.R();
            xnd.c(R4, wrVar);
            R4.writeString(str2);
            R4.writeString(str3);
            R4.writeInt(z ? 1 : 0);
            kfdVar4.V(R4, 4);
        } catch (RemoteException e) {
            mf6Var.a(e, "Unable to call %s on %s.", "methods", vfd.class.getSimpleName());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(Bundle bundle) {
        boolean z;
        whd whdVar = this.a;
        mf6 mf6Var = iba.b;
        CastDevice b = CastDevice.b(bundle);
        this.k = b;
        if (b != null) {
            omd omdVar = this.i;
            if (omdVar != null) {
                lmb b2 = mmb.b();
                b2.a = og5.e;
                b2.d = (char) 8403;
                omdVar.e(1, b2.a());
                omdVar.h();
                b96 b96Var = jj3.T(omdVar.g, omdVar.l, "castDeviceControllerListenerKey").b;
                vye.i(b96Var, "Key must not be null");
                omdVar.c(b96Var, 8415);
                this.i = null;
            }
            m.b("Acquiring a connection to Google Play Services for %s", this.k);
            CastDevice castDevice = this.k;
            vye.h(castDevice);
            Bundle bundle2 = new Bundle();
            nd1 nd1Var = this.f;
            ld1 ld1Var = nd1Var == null ? null : nd1Var.f;
            kq7 kq7Var = ld1Var != null ? ld1Var.d : null;
            boolean z2 = ld1Var != null && ld1Var.e;
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_FRAMEWORK_NOTIFICATION_ENABLED", kq7Var != null);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_REMOTE_CONTROL_NOTIFICATION_ENABLED", z2);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_ALWAYS_FOLLOW_SESSION_ENABLED", this.g.f);
            vy6 vy6Var = new vy6(castDevice, new hpf(this));
            vy6Var.d = bundle2;
            id1 id1Var = new id1(vy6Var);
            Context context = this.c;
            int i = jd1.a;
            omd omdVar2 = new omd(context, id1Var);
            omdVar2.F.add(new zcd(this));
            this.i = omdVar2;
            d96 T = jj3.T(omdVar2.g, omdVar2.l, "castDeviceControllerListenerKey");
            ob9 ob9Var = new ob9();
            ob9Var.e = true;
            gh9 gh9Var = new gh9((Object) omdVar2, (byte) 25);
            w6f w6fVar = w6f.f;
            ob9Var.c = T;
            ob9Var.a = gh9Var;
            ob9Var.b = w6fVar;
            ob9Var.d = new j94[]{wld.a};
            ob9Var.f = (short) 8428;
            omdVar2.b(ob9Var.a());
            return;
        }
        vye.e("Must be called from the main thread.");
        if (whdVar != null) {
            try {
                jhd jhdVar = (jhd) whdVar;
                Parcel T2 = jhdVar.T(jhdVar.R(), 9);
                int i2 = xnd.a;
                z = T2.readInt() != 0;
                T2.recycle();
            } catch (RemoteException e) {
                mf6Var.a(e, "Unable to call %s on %s.", "isResuming", whd.class.getSimpleName());
            }
            if (z) {
                if (whdVar != null) {
                    try {
                        jhd jhdVar2 = (jhd) whdVar;
                        Parcel R = jhdVar2.R();
                        R.writeInt(2151);
                        jhdVar2.V(R, 12);
                        return;
                    } catch (RemoteException e2) {
                        mf6Var.a(e2, "Unable to call %s on %s.", "notifyFailedToStartSession", whd.class.getSimpleName());
                        return;
                    }
                }
                return;
            }
            if (whdVar != null) {
                try {
                    jhd jhdVar3 = (jhd) whdVar;
                    Parcel R2 = jhdVar3.R();
                    R2.writeInt(2153);
                    jhdVar3.V(R2, 15);
                    return;
                } catch (RemoteException e3) {
                    mf6Var.a(e3, "Unable to call %s on %s.", "notifyFailedToResumeSession", whd.class.getSimpleName());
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
