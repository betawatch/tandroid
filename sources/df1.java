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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class df1 extends aja {
    public static final zl6 m = new zl6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final ieg e;
    public final cf1 f;
    public final oig g;
    public final emi h;
    public alg i;
    public sj9 j;
    public CastDevice k;
    public q8b l;

    public df1(Context context, String str, String str2, cf1 cf1Var, oig oigVar, emi emiVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = cf1Var;
        this.g = oigVar;
        this.h = emiVar;
        pr5 f = f();
        xbg xbgVar = new xbg(this);
        zl6 zl6Var = wcg.a;
        ieg iegVar = null;
        if (f != null) {
            try {
                iegVar = wcg.b(context).Z(cf1Var, f, xbgVar);
            } catch (RemoteException | so7 e) {
                wcg.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", rdg.class.getSimpleName());
            }
        }
        this.e = iegVar;
    }

    public static void g(df1 df1Var, int i) {
        emi emiVar = df1Var.h;
        if (emiVar.q) {
            emiVar.q = false;
            sj9 sj9Var = emiVar.n;
            if (sj9Var != null) {
                wgi wgiVar = emiVar.m;
                ryh.e("Must be called from the main thread.");
                if (wgiVar != null) {
                    sj9Var.i.remove(wgiVar);
                }
            }
            emiVar.c.T(null);
            vn2 vn2Var = emiVar.h;
            if (vn2Var != null) {
                vn2Var.N();
                vn2Var.f = null;
            }
            vn2 vn2Var2 = emiVar.i;
            if (vn2Var2 != null) {
                vn2Var2.N();
                vn2Var2.f = null;
            }
            d57 d57Var = emiVar.p;
            if (d57Var != null) {
                d57Var.h0(null, null);
                emiVar.p.j0(new MediaMetadataCompat(new Bundle()));
                emiVar.j(0, null);
            }
            d57 d57Var2 = emiVar.p;
            if (d57Var2 != null) {
                d57Var2.f0(false);
                q47 q47Var = (q47) emiVar.p.b;
                MediaSession mediaSession = q47Var.a;
                q47Var.e.kill();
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
                q47Var.b.a.set(null);
                mediaSession.release();
                emiVar.p = null;
            }
            emiVar.n = null;
            emiVar.o = null;
            emiVar.h();
            if (i == 0) {
                emiVar.i();
            }
        }
        alg algVar = df1Var.i;
        if (algVar != null) {
            the b = uhe.b();
            b.a = ach.d;
            b.d = (char) 8403;
            algVar.e(1, b.a());
            algVar.h();
            xe6 xe6Var = zd3.q0(algVar.g, algVar.l, "castDeviceControllerListenerKey").b;
            ryh.i(xe6Var, "Key must not be null");
            algVar.c(xe6Var, 8415);
            df1Var.i = null;
        }
        df1Var.k = null;
        sj9 sj9Var2 = df1Var.j;
        if (sj9Var2 != null) {
            sj9Var2.v(null);
            df1Var.j = null;
        }
    }

    public static void h(df1 df1Var, String str, Task task) {
        zl6 zl6Var = m;
        ieg iegVar = df1Var.e;
        if (iegVar == null) {
            return;
        }
        byte b = 0;
        try {
            if (!task.isSuccessful()) {
                Exception exception = task.getException();
                if (!(exception instanceof np)) {
                    xdg xdgVar = (xdg) iegVar;
                    Parcel R = xdgVar.R();
                    R.writeInt(2476);
                    xdgVar.V(R, 5);
                    return;
                }
                int statusCode = ((np) exception).getStatusCode();
                xdg xdgVar2 = (xdg) iegVar;
                Parcel R2 = xdgVar2.R();
                R2.writeInt(statusCode);
                xdgVar2.V(R2, 5);
                return;
            }
            cfi cfiVar = (cfi) task.getResult();
            Status status = cfiVar.a;
            if (!status.b()) {
                zl6Var.b("%s() -> failure result", str);
                int i = status.a;
                xdg xdgVar3 = (xdg) iegVar;
                Parcel R3 = xdgVar3.R();
                R3.writeInt(i);
                xdgVar3.V(R3, 5);
                return;
            }
            zl6Var.b("%s() -> success result", str);
            sj9 sj9Var = new sj9(new bfg());
            df1Var.j = sj9Var;
            sj9Var.v(df1Var.i);
            df1Var.j.p(new wgi(df1Var, b));
            df1Var.j.u();
            emi emiVar = df1Var.h;
            sj9 sj9Var2 = df1Var.j;
            ryh.e("Must be called from the main thread.");
            emiVar.a(sj9Var2, df1Var.k);
            ht htVar = cfiVar.b;
            ryh.h(htVar);
            String str2 = cfiVar.c;
            String str3 = cfiVar.d;
            ryh.h(str3);
            boolean z = cfiVar.e;
            xdg xdgVar4 = (xdg) iegVar;
            Parcel R4 = xdgVar4.R();
            jmg.c(R4, htVar);
            R4.writeString(str2);
            R4.writeString(str3);
            R4.writeInt(z ? 1 : 0);
            xdgVar4.V(R4, 4);
        } catch (RemoteException e) {
            zl6Var.a(e, "Unable to call %s on %s.", "methods", ieg.class.getSimpleName());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(Bundle bundle) {
        boolean z;
        jgg jggVar = this.a;
        zl6 zl6Var = aja.b;
        CastDevice b = CastDevice.b(bundle);
        this.k = b;
        if (b != null) {
            alg algVar = this.i;
            if (algVar != null) {
                the b2 = uhe.b();
                b2.a = ach.d;
                b2.d = (char) 8403;
                algVar.e(1, b2.a());
                algVar.h();
                xe6 xe6Var = zd3.q0(algVar.g, algVar.l, "castDeviceControllerListenerKey").b;
                ryh.i(xe6Var, "Key must not be null");
                algVar.c(xe6Var, 8415);
                this.i = null;
            }
            m.b("Acquiring a connection to Google Play Services for %s", this.k);
            CastDevice castDevice = this.k;
            ryh.h(castDevice);
            Bundle bundle2 = new Bundle();
            cf1 cf1Var = this.f;
            af1 af1Var = cf1Var == null ? null : cf1Var.f;
            ky7 ky7Var = af1Var != null ? af1Var.d : null;
            boolean z2 = af1Var != null && af1Var.e;
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_FRAMEWORK_NOTIFICATION_ENABLED", ky7Var != null);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_REMOTE_CONTROL_NOTIFICATION_ENABLED", z2);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_ALWAYS_FOLLOW_SESSION_ENABLED", this.g.f);
            d57 d57Var = new d57(castDevice, new oni(this));
            d57Var.d = bundle2;
            xe1 xe1Var = new xe1(d57Var);
            Context context = this.c;
            int i = ye1.a;
            alg algVar2 = new alg(context, xe1Var);
            algVar2.F.add(new obg(this));
            this.i = algVar2;
            ze6 q0 = zd3.q0(algVar2.g, algVar2.l, "castDeviceControllerListenerKey");
            dj9 dj9Var = new dj9();
            dj9Var.e = true;
            h39 h39Var = new h39(algVar2, (byte) 29);
            jbi jbiVar = jbi.f;
            dj9Var.c = q0;
            dj9Var.a = h39Var;
            dj9Var.b = jbiVar;
            dj9Var.d = new tc4[]{pkg.a};
            dj9Var.f = (short) 8428;
            algVar2.b(dj9Var.a());
            return;
        }
        ryh.e("Must be called from the main thread.");
        if (jggVar != null) {
            try {
                wfg wfgVar = (wfg) jggVar;
                Parcel T = wfgVar.T(wfgVar.R(), 9);
                int i2 = jmg.a;
                z = T.readInt() != 0;
                T.recycle();
            } catch (RemoteException e) {
                zl6Var.a(e, "Unable to call %s on %s.", "isResuming", jgg.class.getSimpleName());
            }
            if (z) {
                if (jggVar != null) {
                    try {
                        wfg wfgVar2 = (wfg) jggVar;
                        Parcel R = wfgVar2.R();
                        R.writeInt(2151);
                        wfgVar2.V(R, 12);
                        return;
                    } catch (RemoteException e2) {
                        zl6Var.a(e2, "Unable to call %s on %s.", "notifyFailedToStartSession", jgg.class.getSimpleName());
                        return;
                    }
                }
                return;
            }
            if (jggVar != null) {
                try {
                    wfg wfgVar3 = (wfg) jggVar;
                    Parcel R2 = wfgVar3.R();
                    R2.writeInt(2153);
                    wfgVar3.V(R2, 15);
                    return;
                } catch (RemoteException e3) {
                    zl6Var.a(e3, "Unable to call %s on %s.", "notifyFailedToResumeSession", jgg.class.getSimpleName());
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
