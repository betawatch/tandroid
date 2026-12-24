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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class rg1 extends rra {
    public static final sr6 m = new sr6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final a1e e;
    public final qg1 f;
    public final h5e g;
    public final w8g h;
    public r7e i;
    public lr9 j;
    public CastDevice k;
    public jxd l;

    public rg1(Context context, String str, String str2, qg1 qg1Var, h5e h5eVar, w8g w8gVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = qg1Var;
        this.g = h5eVar;
        this.h = w8gVar;
        lx5 f = f();
        pyd pydVar = new pyd(this);
        sr6 sr6Var = ozd.a;
        a1e a1eVar = null;
        if (f != null) {
            try {
                a1eVar = ozd.b(context).Z(qg1Var, f, pydVar);
            } catch (RemoteException | uu7 e) {
                ozd.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", j0e.class.getSimpleName());
            }
        }
        this.e = a1eVar;
    }

    public static void g(rg1 rg1Var, int i) {
        w8g w8gVar = rg1Var.h;
        if (w8gVar.q) {
            w8gVar.q = false;
            lr9 lr9Var = w8gVar.n;
            if (lr9Var != null) {
                o3g o3gVar = w8gVar.m;
                zkf.e("Must be called from the main thread.");
                if (o3gVar != null) {
                    lr9Var.i.remove(o3gVar);
                }
            }
            w8gVar.c.T(null);
            rq2 rq2Var = w8gVar.h;
            if (rq2Var != null) {
                rq2Var.K();
                rq2Var.f = null;
            }
            rq2 rq2Var2 = w8gVar.i;
            if (rq2Var2 != null) {
                rq2Var2.K();
                rq2Var2.f = null;
            }
            bb7 bb7Var = w8gVar.p;
            if (bb7Var != null) {
                bb7Var.s0(null, null);
                w8gVar.p.u0(new MediaMetadataCompat(new Bundle()));
                w8gVar.j(0, null);
            }
            bb7 bb7Var2 = w8gVar.p;
            if (bb7Var2 != null) {
                bb7Var2.q0(false);
                oa7 oa7Var = (oa7) w8gVar.p.b;
                MediaSession mediaSession = oa7Var.a;
                oa7Var.e.kill();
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
                oa7Var.b.a.set(null);
                mediaSession.release();
                w8gVar.p = null;
            }
            w8gVar.n = null;
            w8gVar.o = null;
            w8gVar.h();
            if (i == 0) {
                w8gVar.i();
            }
        }
        r7e r7eVar = rg1Var.i;
        if (r7eVar != null) {
            f4c b = g4c.b();
            b.a = sye.d;
            b.d = (char) 8403;
            r7eVar.e(1, b.a());
            r7eVar.h();
            el6 el6Var = oo4.m(r7eVar.g, r7eVar.l, "castDeviceControllerListenerKey").b;
            zkf.i(el6Var, "Key must not be null");
            r7eVar.c(el6Var, 8415);
            rg1Var.i = null;
        }
        rg1Var.k = null;
        lr9 lr9Var2 = rg1Var.j;
        if (lr9Var2 != null) {
            lr9Var2.v(null);
            rg1Var.j = null;
        }
    }

    public static void h(rg1 rg1Var, String str, Task task) {
        sr6 sr6Var = m;
        a1e a1eVar = rg1Var.e;
        if (a1eVar == null) {
            return;
        }
        byte b = 0;
        try {
            if (!task.isSuccessful()) {
                Exception exception = task.getException();
                if (!(exception instanceof cq)) {
                    p0e p0eVar = (p0e) a1eVar;
                    Parcel R = p0eVar.R();
                    R.writeInt(2476);
                    p0eVar.V(R, 5);
                    return;
                }
                int statusCode = ((cq) exception).getStatusCode();
                p0e p0eVar2 = (p0e) a1eVar;
                Parcel R2 = p0eVar2.R();
                R2.writeInt(statusCode);
                p0eVar2.V(R2, 5);
                return;
            }
            v1g v1gVar = (v1g) task.getResult();
            Status status = v1gVar.a;
            if (!status.b()) {
                sr6Var.b("%s() -> failure result", str);
                int i = status.a;
                p0e p0eVar3 = (p0e) a1eVar;
                Parcel R3 = p0eVar3.R();
                R3.writeInt(i);
                p0eVar3.V(R3, 5);
                return;
            }
            sr6Var.b("%s() -> success result", str);
            lr9 lr9Var = new lr9(new s1e());
            rg1Var.j = lr9Var;
            lr9Var.v(rg1Var.i);
            rg1Var.j.p(new o3g(rg1Var, b));
            rg1Var.j.u();
            w8g w8gVar = rg1Var.h;
            lr9 lr9Var2 = rg1Var.j;
            zkf.e("Must be called from the main thread.");
            w8gVar.a(lr9Var2, rg1Var.k);
            xt xtVar = v1gVar.b;
            zkf.h(xtVar);
            String str2 = v1gVar.c;
            String str3 = v1gVar.d;
            zkf.h(str3);
            boolean z = v1gVar.e;
            p0e p0eVar4 = (p0e) a1eVar;
            Parcel R4 = p0eVar4.R();
            a9e.c(R4, xtVar);
            R4.writeString(str2);
            R4.writeString(str3);
            R4.writeInt(z ? 1 : 0);
            p0eVar4.V(R4, 4);
        } catch (RemoteException e) {
            sr6Var.a(e, "Unable to call %s on %s.", "methods", a1e.class.getSimpleName());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(Bundle bundle) {
        boolean z;
        a3e a3eVar = this.a;
        sr6 sr6Var = rra.b;
        CastDevice b = CastDevice.b(bundle);
        this.k = b;
        if (b != null) {
            r7e r7eVar = this.i;
            if (r7eVar != null) {
                f4c b2 = g4c.b();
                b2.a = sye.d;
                b2.d = (char) 8403;
                r7eVar.e(1, b2.a());
                r7eVar.h();
                el6 el6Var = oo4.m(r7eVar.g, r7eVar.l, "castDeviceControllerListenerKey").b;
                zkf.i(el6Var, "Key must not be null");
                r7eVar.c(el6Var, 8415);
                this.i = null;
            }
            m.b("Acquiring a connection to Google Play Services for %s", this.k);
            CastDevice castDevice = this.k;
            zkf.h(castDevice);
            Bundle bundle2 = new Bundle();
            qg1 qg1Var = this.f;
            og1 og1Var = qg1Var == null ? null : qg1Var.f;
            p48 p48Var = og1Var != null ? og1Var.d : null;
            boolean z2 = og1Var != null && og1Var.e;
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_FRAMEWORK_NOTIFICATION_ENABLED", p48Var != null);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_REMOTE_CONTROL_NOTIFICATION_ENABLED", z2);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_ALWAYS_FOLLOW_SESSION_ENABLED", this.g.f);
            bb7 bb7Var = new bb7(castDevice, new gag(this));
            bb7Var.d = bundle2;
            lg1 lg1Var = new lg1(bb7Var);
            Context context = this.c;
            int i = mg1.a;
            r7e r7eVar2 = new r7e(context, lg1Var);
            r7eVar2.F.add(new hyd(this));
            this.i = r7eVar2;
            gl6 m2 = oo4.m(r7eVar2.g, r7eVar2.l, "castDeviceControllerListenerKey");
            wq9 wq9Var = new wq9();
            wq9Var.e = true;
            tld tldVar = new tld((Object) r7eVar2, (byte) 5);
            cyf cyfVar = cyf.f;
            wq9Var.c = m2;
            wq9Var.a = tldVar;
            wq9Var.b = cyfVar;
            wq9Var.d = new pg4[]{g7e.a};
            wq9Var.f = (short) 8428;
            r7eVar2.b(wq9Var.a());
            return;
        }
        zkf.e("Must be called from the main thread.");
        if (a3eVar != null) {
            try {
                n2e n2eVar = (n2e) a3eVar;
                Parcel T = n2eVar.T(n2eVar.R(), 9);
                int i2 = a9e.a;
                z = T.readInt() != 0;
                T.recycle();
            } catch (RemoteException e) {
                sr6Var.a(e, "Unable to call %s on %s.", "isResuming", a3e.class.getSimpleName());
            }
            if (z) {
                if (a3eVar != null) {
                    try {
                        n2e n2eVar2 = (n2e) a3eVar;
                        Parcel R = n2eVar2.R();
                        R.writeInt(2151);
                        n2eVar2.V(R, 12);
                        return;
                    } catch (RemoteException e2) {
                        sr6Var.a(e2, "Unable to call %s on %s.", "notifyFailedToStartSession", a3e.class.getSimpleName());
                        return;
                    }
                }
                return;
            }
            if (a3eVar != null) {
                try {
                    n2e n2eVar3 = (n2e) a3eVar;
                    Parcel R2 = n2eVar3.R();
                    R2.writeInt(2153);
                    n2eVar3.V(R2, 15);
                    return;
                } catch (RemoteException e3) {
                    sr6Var.a(e3, "Unable to call %s on %s.", "notifyFailedToResumeSession", a3e.class.getSimpleName());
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
