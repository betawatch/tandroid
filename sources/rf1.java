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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class rf1 extends aqa {
    public static final jq6 m = new jq6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final myd e;
    public final qf1 f;
    public final s2e g;
    public final k6g h;
    public c5e i;
    public tp9 j;
    public CastDevice k;
    public zzb l;

    public rf1(Context context, String str, String str2, qf1 qf1Var, s2e s2eVar, k6g k6gVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = qf1Var;
        this.g = s2eVar;
        this.h = k6gVar;
        ew5 f = f();
        bwd bwdVar = new bwd(this);
        jq6 jq6Var = axd.a;
        myd mydVar = null;
        if (f != null) {
            try {
                mydVar = axd.b(context).Z(qf1Var, f, bwdVar);
            } catch (RemoteException | it7 e) {
                axd.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", vxd.class.getSimpleName());
            }
        }
        this.e = mydVar;
    }

    public static void g(rf1 rf1Var, int i) {
        k6g k6gVar = rf1Var.h;
        if (k6gVar.q) {
            k6gVar.q = false;
            tp9 tp9Var = k6gVar.n;
            if (tp9Var != null) {
                c1g c1gVar = k6gVar.m;
                mif.e("Must be called from the main thread.");
                if (c1gVar != null) {
                    tp9Var.i.remove(c1gVar);
                }
            }
            k6gVar.c.T(null);
            pp2 pp2Var = k6gVar.h;
            if (pp2Var != null) {
                pp2Var.K();
                pp2Var.f = null;
            }
            pp2 pp2Var2 = k6gVar.i;
            if (pp2Var2 != null) {
                pp2Var2.K();
                pp2Var2.f = null;
            }
            p97 p97Var = k6gVar.p;
            if (p97Var != null) {
                p97Var.q0(null, null);
                k6gVar.p.t0(new MediaMetadataCompat(new Bundle()));
                k6gVar.j(0, null);
            }
            p97 p97Var2 = k6gVar.p;
            if (p97Var2 != null) {
                p97Var2.o0(false);
                c97 c97Var = (c97) k6gVar.p.b;
                MediaSession mediaSession = c97Var.a;
                c97Var.e.kill();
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
                c97Var.b.a.set(null);
                mediaSession.release();
                k6gVar.p = null;
            }
            k6gVar.n = null;
            k6gVar.o = null;
            k6gVar.h();
            if (i == 0) {
                k6gVar.i();
            }
        }
        c5e c5eVar = rf1Var.i;
        if (c5eVar != null) {
            e2c b = f2c.b();
            b.a = ewe.d;
            b.d = (char) 8403;
            c5eVar.e(1, b.a());
            c5eVar.h();
            vj6 vj6Var = kn4.o(c5eVar.g, c5eVar.l, "castDeviceControllerListenerKey").b;
            mif.i(vj6Var, "Key must not be null");
            c5eVar.c(vj6Var, 8415);
            rf1Var.i = null;
        }
        rf1Var.k = null;
        tp9 tp9Var2 = rf1Var.j;
        if (tp9Var2 != null) {
            tp9Var2.v(null);
            rf1Var.j = null;
        }
    }

    public static void h(rf1 rf1Var, String str, Task task) {
        jq6 jq6Var = m;
        myd mydVar = rf1Var.e;
        if (mydVar == null) {
            return;
        }
        byte b = 0;
        try {
            if (!task.isSuccessful()) {
                Exception exception = task.getException();
                if (!(exception instanceof cp)) {
                    byd bydVar = (byd) mydVar;
                    Parcel R = bydVar.R();
                    R.writeInt(2476);
                    bydVar.V(R, 5);
                    return;
                }
                int statusCode = ((cp) exception).getStatusCode();
                byd bydVar2 = (byd) mydVar;
                Parcel R2 = bydVar2.R();
                R2.writeInt(statusCode);
                bydVar2.V(R2, 5);
                return;
            }
            izf izfVar = (izf) task.getResult();
            Status status = izfVar.a;
            if (!status.b()) {
                jq6Var.b("%s() -> failure result", str);
                int i = status.a;
                byd bydVar3 = (byd) mydVar;
                Parcel R3 = bydVar3.R();
                R3.writeInt(i);
                bydVar3.V(R3, 5);
                return;
            }
            jq6Var.b("%s() -> success result", str);
            tp9 tp9Var = new tp9(new ezd());
            rf1Var.j = tp9Var;
            tp9Var.v(rf1Var.i);
            rf1Var.j.p(new c1g(rf1Var, b));
            rf1Var.j.u();
            k6g k6gVar = rf1Var.h;
            tp9 tp9Var2 = rf1Var.j;
            mif.e("Must be called from the main thread.");
            k6gVar.a(tp9Var2, rf1Var.k);
            ws wsVar = izfVar.b;
            mif.h(wsVar);
            String str2 = izfVar.c;
            String str3 = izfVar.d;
            mif.h(str3);
            boolean z = izfVar.e;
            byd bydVar4 = (byd) mydVar;
            Parcel R4 = bydVar4.R();
            l6e.c(R4, wsVar);
            R4.writeString(str2);
            R4.writeString(str3);
            R4.writeInt(z ? 1 : 0);
            bydVar4.V(R4, 4);
        } catch (RemoteException e) {
            jq6Var.a(e, "Unable to call %s on %s.", "methods", myd.class.getSimpleName());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(Bundle bundle) {
        boolean z;
        m0e m0eVar = this.a;
        jq6 jq6Var = aqa.b;
        CastDevice b = CastDevice.b(bundle);
        this.k = b;
        if (b != null) {
            c5e c5eVar = this.i;
            if (c5eVar != null) {
                e2c b2 = f2c.b();
                b2.a = ewe.d;
                b2.d = (char) 8403;
                c5eVar.e(1, b2.a());
                c5eVar.h();
                vj6 vj6Var = kn4.o(c5eVar.g, c5eVar.l, "castDeviceControllerListenerKey").b;
                mif.i(vj6Var, "Key must not be null");
                c5eVar.c(vj6Var, 8415);
                this.i = null;
            }
            m.b("Acquiring a connection to Google Play Services for %s", this.k);
            CastDevice castDevice = this.k;
            mif.h(castDevice);
            Bundle bundle2 = new Bundle();
            qf1 qf1Var = this.f;
            of1 of1Var = qf1Var == null ? null : qf1Var.f;
            b38 b38Var = of1Var != null ? of1Var.d : null;
            boolean z2 = of1Var != null && of1Var.e;
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_FRAMEWORK_NOTIFICATION_ENABLED", b38Var != null);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_REMOTE_CONTROL_NOTIFICATION_ENABLED", z2);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_ALWAYS_FOLLOW_SESSION_ENABLED", this.g.f);
            p97 p97Var = new p97(castDevice, new u7g(this));
            p97Var.d = bundle2;
            lf1 lf1Var = new lf1(p97Var);
            Context context = this.c;
            int i = mf1.a;
            c5e c5eVar2 = new c5e(context, lf1Var);
            c5eVar2.F.add(new tvd(this));
            this.i = c5eVar2;
            xj6 o = kn4.o(c5eVar2.g, c5eVar2.l, "castDeviceControllerListenerKey");
            ep9 ep9Var = new ep9();
            ep9Var.e = true;
            pf9 pf9Var = new pf9((Object) c5eVar2, (byte) 26);
            pvf pvfVar = pvf.f;
            ep9Var.c = o;
            ep9Var.a = pf9Var;
            ep9Var.b = pvfVar;
            ep9Var.d = new lf4[]{r4e.a};
            ep9Var.f = (short) 8428;
            c5eVar2.b(ep9Var.a());
            return;
        }
        mif.e("Must be called from the main thread.");
        if (m0eVar != null) {
            try {
                zzd zzdVar = (zzd) m0eVar;
                Parcel T = zzdVar.T(zzdVar.R(), 9);
                int i2 = l6e.a;
                z = T.readInt() != 0;
                T.recycle();
            } catch (RemoteException e) {
                jq6Var.a(e, "Unable to call %s on %s.", "isResuming", m0e.class.getSimpleName());
            }
            if (z) {
                if (m0eVar != null) {
                    try {
                        zzd zzdVar2 = (zzd) m0eVar;
                        Parcel R = zzdVar2.R();
                        R.writeInt(2151);
                        zzdVar2.V(R, 12);
                        return;
                    } catch (RemoteException e2) {
                        jq6Var.a(e2, "Unable to call %s on %s.", "notifyFailedToStartSession", m0e.class.getSimpleName());
                        return;
                    }
                }
                return;
            }
            if (m0eVar != null) {
                try {
                    zzd zzdVar3 = (zzd) m0eVar;
                    Parcel R2 = zzdVar3.R();
                    R2.writeInt(2153);
                    zzdVar3.V(R2, 15);
                    return;
                } catch (RemoteException e3) {
                    jq6Var.a(e3, "Unable to call %s on %s.", "notifyFailedToResumeSession", m0e.class.getSimpleName());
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
