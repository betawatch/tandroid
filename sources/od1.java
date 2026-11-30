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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class od1 extends oca {
    public static final rg6 m = new rg6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final nhd e;
    public final nd1 f;
    public final wld g;
    public final ppf h;
    public god i;
    public kd9 j;
    public CastDevice k;
    public a8e l;

    public od1(Context context, String str, String str2, nd1 nd1Var, wld wldVar, ppf ppfVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = nd1Var;
        this.g = wldVar;
        this.h = ppfVar;
        dn5 f = f();
        zed zedVar = new zed(this);
        rg6 rg6Var = bgd.a;
        nhd nhdVar = null;
        if (f != null) {
            try {
                nhdVar = bgd.b(context).Z(nd1Var, f, zedVar);
            } catch (RemoteException | kj7 e) {
                bgd.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", wgd.class.getSimpleName());
            }
        }
        this.e = nhdVar;
    }

    public static void g(od1 od1Var, int i) {
        ppf ppfVar = od1Var.h;
        if (ppfVar.q) {
            ppfVar.q = false;
            kd9 kd9Var = ppfVar.n;
            if (kd9Var != null) {
                hkf hkfVar = ppfVar.m;
                r0f.e("Must be called from the main thread.");
                if (hkfVar != null) {
                    kd9Var.i.remove(hkfVar);
                }
            }
            ppfVar.c.T(null);
            km2 km2Var = ppfVar.h;
            if (km2Var != null) {
                km2Var.J();
                km2Var.f = null;
            }
            km2 km2Var2 = ppfVar.i;
            if (km2Var2 != null) {
                km2Var2.J();
                km2Var2.f = null;
            }
            wz6 wz6Var = ppfVar.p;
            if (wz6Var != null) {
                wz6Var.l0(null, null);
                ppfVar.p.o0(new MediaMetadataCompat(new Bundle()));
                ppfVar.j(0, null);
            }
            wz6 wz6Var2 = ppfVar.p;
            if (wz6Var2 != null) {
                wz6Var2.j0(false);
                jz6 jz6Var = (jz6) ppfVar.p.b;
                MediaSession mediaSession = jz6Var.a;
                jz6Var.e.kill();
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
                jz6Var.b.a.set(null);
                mediaSession.release();
                ppfVar.p = null;
            }
            ppfVar.n = null;
            ppfVar.o = null;
            ppfVar.h();
            if (i == 0) {
                ppfVar.i();
            }
        }
        god godVar = od1Var.i;
        if (godVar != null) {
            tnb b = unb.b();
            b.a = sh5.e;
            b.d = (char) 8403;
            godVar.e(1, b.a());
            godVar.h();
            ea6 ea6Var = h44.I(godVar.g, godVar.l, "castDeviceControllerListenerKey").b;
            r0f.i(ea6Var, "Key must not be null");
            godVar.c(ea6Var, 8415);
            od1Var.i = null;
        }
        od1Var.k = null;
        kd9 kd9Var2 = od1Var.j;
        if (kd9Var2 != null) {
            kd9Var2.v(null);
            od1Var.j = null;
        }
    }

    public static void h(od1 od1Var, String str, Task task) {
        rg6 rg6Var = m;
        nhd nhdVar = od1Var.e;
        if (nhdVar == null) {
            return;
        }
        byte b = 0;
        try {
            if (!task.isSuccessful()) {
                Exception exception = task.getException();
                if (!(exception instanceof ao)) {
                    chd chdVar = (chd) nhdVar;
                    Parcel R = chdVar.R();
                    R.writeInt(2476);
                    chdVar.V(R, 5);
                    return;
                }
                int statusCode = ((ao) exception).getStatusCode();
                chd chdVar2 = (chd) nhdVar;
                Parcel R2 = chdVar2.R();
                R2.writeInt(statusCode);
                chdVar2.V(R2, 5);
                return;
            }
            oif oifVar = (oif) task.getResult();
            Status status = oifVar.a;
            if (!status.b()) {
                rg6Var.b("%s() -> failure result", str);
                int i = status.a;
                chd chdVar3 = (chd) nhdVar;
                Parcel R3 = chdVar3.R();
                R3.writeInt(i);
                chdVar3.V(R3, 5);
                return;
            }
            rg6Var.b("%s() -> success result", str);
            kd9 kd9Var = new kd9(new gid());
            od1Var.j = kd9Var;
            kd9Var.v(od1Var.i);
            od1Var.j.p(new hkf(od1Var, b));
            od1Var.j.u();
            ppf ppfVar = od1Var.h;
            kd9 kd9Var2 = od1Var.j;
            r0f.e("Must be called from the main thread.");
            ppfVar.a(kd9Var2, od1Var.k);
            wr wrVar = oifVar.b;
            r0f.h(wrVar);
            String str2 = oifVar.c;
            String str3 = oifVar.d;
            r0f.h(str3);
            boolean z = oifVar.e;
            chd chdVar4 = (chd) nhdVar;
            Parcel R4 = chdVar4.R();
            ppd.c(R4, wrVar);
            R4.writeString(str2);
            R4.writeString(str3);
            R4.writeInt(z ? 1 : 0);
            chdVar4.V(R4, 4);
        } catch (RemoteException e) {
            rg6Var.a(e, "Unable to call %s on %s.", "methods", nhd.class.getSimpleName());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(Bundle bundle) {
        boolean z;
        ojd ojdVar = this.a;
        rg6 rg6Var = oca.b;
        CastDevice b = CastDevice.b(bundle);
        this.k = b;
        byte b2 = 2;
        if (b != null) {
            god godVar = this.i;
            if (godVar != null) {
                tnb b3 = unb.b();
                b3.a = sh5.e;
                b3.d = (char) 8403;
                godVar.e(1, b3.a());
                godVar.h();
                ea6 ea6Var = h44.I(godVar.g, godVar.l, "castDeviceControllerListenerKey").b;
                r0f.i(ea6Var, "Key must not be null");
                godVar.c(ea6Var, 8415);
                this.i = null;
            }
            m.b("Acquiring a connection to Google Play Services for %s", this.k);
            CastDevice castDevice = this.k;
            r0f.h(castDevice);
            Bundle bundle2 = new Bundle();
            nd1 nd1Var = this.f;
            ld1 ld1Var = nd1Var == null ? null : nd1Var.f;
            rr7 rr7Var = ld1Var != null ? ld1Var.d : null;
            boolean z2 = ld1Var != null && ld1Var.e;
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_FRAMEWORK_NOTIFICATION_ENABLED", rr7Var != null);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_REMOTE_CONTROL_NOTIFICATION_ENABLED", z2);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_ALWAYS_FOLLOW_SESSION_ENABLED", this.g.f);
            wz6 wz6Var = new wz6(castDevice, new zqf(this));
            wz6Var.d = bundle2;
            id1 id1Var = new id1(wz6Var);
            Context context = this.c;
            int i = jd1.a;
            god godVar2 = new god(context, id1Var);
            godVar2.F.add(new red(this));
            this.i = godVar2;
            ga6 I = h44.I(godVar2.g, godVar2.l, "castDeviceControllerListenerKey");
            vc9 vc9Var = new vc9();
            vc9Var.e = true;
            ucd ucdVar = new ucd(godVar2, b2);
            o8f o8fVar = o8f.f;
            vc9Var.c = I;
            vc9Var.a = ucdVar;
            vc9Var.b = o8fVar;
            vc9Var.d = new l94[]{rnd.a};
            vc9Var.f = (short) 8428;
            godVar2.b(vc9Var.a());
            return;
        }
        r0f.e("Must be called from the main thread.");
        if (ojdVar != null) {
            try {
                bjd bjdVar = (bjd) ojdVar;
                Parcel T = bjdVar.T(bjdVar.R(), 9);
                int i2 = ppd.a;
                z = T.readInt() != 0;
                T.recycle();
            } catch (RemoteException e) {
                rg6Var.a(e, "Unable to call %s on %s.", "isResuming", ojd.class.getSimpleName());
            }
            if (z) {
                if (ojdVar != null) {
                    try {
                        bjd bjdVar2 = (bjd) ojdVar;
                        Parcel R = bjdVar2.R();
                        R.writeInt(2151);
                        bjdVar2.V(R, 12);
                        return;
                    } catch (RemoteException e2) {
                        rg6Var.a(e2, "Unable to call %s on %s.", "notifyFailedToStartSession", ojd.class.getSimpleName());
                        return;
                    }
                }
                return;
            }
            if (ojdVar != null) {
                try {
                    bjd bjdVar3 = (bjd) ojdVar;
                    Parcel R2 = bjdVar3.R();
                    R2.writeInt(2153);
                    bjdVar3.V(R2, 15);
                    return;
                } catch (RemoteException e3) {
                    rg6Var.a(e3, "Unable to call %s on %s.", "notifyFailedToResumeSession", ojd.class.getSimpleName());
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
