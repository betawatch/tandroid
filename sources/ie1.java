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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ie1 extends g8a {
    public static final dg6 m = new dg6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final rlg e;
    public final he1 f;
    public final ypg g;
    public final iti h;
    public isg i;
    public pa9 j;
    public CastDevice k;
    public abb l;

    public ie1(Context context, String str, String str2, he1 he1Var, ypg ypgVar, iti itiVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = he1Var;
        this.g = ypgVar;
        this.h = itiVar;
        lm5 f = f();
        gjg gjgVar = new gjg(this);
        dg6 dg6Var = fkg.a;
        rlg rlgVar = null;
        if (f != null) {
            try {
                rlgVar = fkg.b(context).Z(he1Var, f, gjgVar);
            } catch (RemoteException | xh7 e) {
                fkg.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", alg.class.getSimpleName());
            }
        }
        this.e = rlgVar;
    }

    public static void g(ie1 ie1Var, int i) {
        iti itiVar = ie1Var.h;
        if (itiVar.q) {
            itiVar.q = false;
            pa9 pa9Var = itiVar.n;
            if (pa9Var != null) {
                aoi aoiVar = itiVar.m;
                c7i.e("Must be called from the main thread.");
                if (aoiVar != null) {
                    pa9Var.i.remove(aoiVar);
                }
            }
            itiVar.c.T(null);
            ll2 ll2Var = itiVar.h;
            if (ll2Var != null) {
                ll2Var.O();
                ll2Var.f = null;
            }
            ll2 ll2Var2 = itiVar.i;
            if (ll2Var2 != null) {
                ll2Var2.O();
                ll2Var2.f = null;
            }
            yy6 yy6Var = itiVar.p;
            if (yy6Var != null) {
                yy6Var.o0(null, null);
                itiVar.p.p0(new MediaMetadataCompat(new Bundle()));
                itiVar.j(0, null);
            }
            yy6 yy6Var2 = itiVar.p;
            if (yy6Var2 != null) {
                yy6Var2.m0(false);
                ly6 ly6Var = (ly6) itiVar.p.b;
                MediaSession mediaSession = ly6Var.a;
                ly6Var.e.kill();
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
                ly6Var.b.a.set(null);
                mediaSession.release();
                itiVar.p = null;
            }
            itiVar.n = null;
            itiVar.o = null;
            itiVar.h();
            if (i == 0) {
                itiVar.i();
            }
        }
        isg isgVar = ie1Var.i;
        if (isgVar != null) {
            bre b = cre.b();
            b.a = hjh.e;
            b.d = (char) 8403;
            isgVar.e(1, b.a());
            isgVar.h();
            g96 g96Var = ya3.F(isgVar.g, isgVar.l, "castDeviceControllerListenerKey").b;
            c7i.i(g96Var, "Key must not be null");
            isgVar.c(g96Var, 8415);
            ie1Var.i = null;
        }
        ie1Var.k = null;
        pa9 pa9Var2 = ie1Var.j;
        if (pa9Var2 != null) {
            pa9Var2.v(null);
            ie1Var.j = null;
        }
    }

    public static void h(ie1 ie1Var, String str, Task task) {
        dg6 dg6Var = m;
        rlg rlgVar = ie1Var.e;
        if (rlgVar == null) {
            return;
        }
        byte b = 0;
        try {
            if (!task.isSuccessful()) {
                Exception exception = task.getException();
                if (!(exception instanceof pp)) {
                    glg glgVar = (glg) rlgVar;
                    Parcel R = glgVar.R();
                    R.writeInt(2476);
                    glgVar.V(R, 5);
                    return;
                }
                int statusCode = ((pp) exception).getStatusCode();
                glg glgVar2 = (glg) rlgVar;
                Parcel R2 = glgVar2.R();
                R2.writeInt(statusCode);
                glgVar2.V(R2, 5);
                return;
            }
            imi imiVar = (imi) task.getResult();
            Status status = imiVar.a;
            if (!status.b()) {
                dg6Var.b("%s() -> failure result", str);
                int i = status.a;
                glg glgVar3 = (glg) rlgVar;
                Parcel R3 = glgVar3.R();
                R3.writeInt(i);
                glgVar3.V(R3, 5);
                return;
            }
            dg6Var.b("%s() -> success result", str);
            pa9 pa9Var = new pa9(new lmg());
            ie1Var.j = pa9Var;
            pa9Var.v(ie1Var.i);
            ie1Var.j.p(new aoi(ie1Var, b));
            ie1Var.j.u();
            iti itiVar = ie1Var.h;
            pa9 pa9Var2 = ie1Var.j;
            c7i.e("Must be called from the main thread.");
            itiVar.a(pa9Var2, ie1Var.k);
            kt ktVar = imiVar.b;
            c7i.h(ktVar);
            String str2 = imiVar.c;
            String str3 = imiVar.d;
            c7i.h(str3);
            boolean z = imiVar.e;
            glg glgVar4 = (glg) rlgVar;
            Parcel R4 = glgVar4.R();
            rtg.c(R4, ktVar);
            R4.writeString(str2);
            R4.writeString(str3);
            R4.writeInt(z ? 1 : 0);
            glgVar4.V(R4, 4);
        } catch (RemoteException e) {
            dg6Var.a(e, "Unable to call %s on %s.", "methods", rlg.class.getSimpleName());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(Bundle bundle) {
        boolean z;
        tng tngVar = this.a;
        dg6 dg6Var = g8a.b;
        CastDevice b = CastDevice.b(bundle);
        this.k = b;
        byte b2 = 12;
        if (b != null) {
            isg isgVar = this.i;
            if (isgVar != null) {
                bre b3 = cre.b();
                b3.a = hjh.e;
                b3.d = (char) 8403;
                isgVar.e(1, b3.a());
                isgVar.h();
                g96 g96Var = ya3.F(isgVar.g, isgVar.l, "castDeviceControllerListenerKey").b;
                c7i.i(g96Var, "Key must not be null");
                isgVar.c(g96Var, 8415);
                this.i = null;
            }
            m.b("Acquiring a connection to Google Play Services for %s", this.k);
            CastDevice castDevice = this.k;
            c7i.h(castDevice);
            Bundle bundle2 = new Bundle();
            he1 he1Var = this.f;
            fe1 fe1Var = he1Var == null ? null : he1Var.f;
            pr7 pr7Var = fe1Var != null ? fe1Var.d : null;
            boolean z2 = fe1Var != null && fe1Var.e;
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_FRAMEWORK_NOTIFICATION_ENABLED", pr7Var != null);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_REMOTE_CONTROL_NOTIFICATION_ENABLED", z2);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_ALWAYS_FOLLOW_SESSION_ENABLED", this.g.f);
            yy6 yy6Var = new yy6(castDevice, new sui(this));
            yy6Var.d = bundle2;
            ce1 ce1Var = new ce1(yy6Var);
            Context context = this.c;
            int i = de1.a;
            isg isgVar2 = new isg(context, ce1Var);
            isgVar2.F.add(new yig(this));
            this.i = isgVar2;
            i96 F = ya3.F(isgVar2.g, isgVar2.l, "castDeviceControllerListenerKey");
            aa9 aa9Var = new aa9();
            aa9Var.e = true;
            pcb pcbVar = new pcb(isgVar2, b2);
            qii qiiVar = qii.f;
            aa9Var.c = F;
            aa9Var.a = pcbVar;
            aa9Var.b = qiiVar;
            aa9Var.d = new a94[]{esg.a};
            aa9Var.f = (short) 8428;
            isgVar2.b(aa9Var.a());
            return;
        }
        c7i.e("Must be called from the main thread.");
        if (tngVar != null) {
            try {
                gng gngVar = (gng) tngVar;
                Parcel T = gngVar.T(gngVar.R(), 9);
                int i2 = rtg.a;
                z = T.readInt() != 0;
                T.recycle();
            } catch (RemoteException e) {
                dg6Var.a(e, "Unable to call %s on %s.", "isResuming", tng.class.getSimpleName());
            }
            if (z) {
                if (tngVar != null) {
                    try {
                        gng gngVar2 = (gng) tngVar;
                        Parcel R = gngVar2.R();
                        R.writeInt(2151);
                        gngVar2.V(R, 12);
                        return;
                    } catch (RemoteException e2) {
                        dg6Var.a(e2, "Unable to call %s on %s.", "notifyFailedToStartSession", tng.class.getSimpleName());
                        return;
                    }
                }
                return;
            }
            if (tngVar != null) {
                try {
                    gng gngVar3 = (gng) tngVar;
                    Parcel R2 = gngVar3.R();
                    R2.writeInt(2153);
                    gngVar3.V(R2, 15);
                    return;
                } catch (RemoteException e3) {
                    dg6Var.a(e3, "Unable to call %s on %s.", "notifyFailedToResumeSession", tng.class.getSimpleName());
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
