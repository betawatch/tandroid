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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class pg1 extends rqa {
    public static final pr6 m = new pr6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final rzd e;
    public final og1 f;
    public final y3e g;
    public final n7g h;
    public i6e i;
    public lq9 j;
    public CastDevice k;
    public awd l;

    public pg1(Context context, String str, String str2, og1 og1Var, y3e y3eVar, n7g n7gVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = og1Var;
        this.g = y3eVar;
        this.h = n7gVar;
        hx5 f = f();
        gxd gxdVar = new gxd(this);
        pr6 pr6Var = fyd.a;
        rzd rzdVar = null;
        if (f != null) {
            try {
                rzdVar = fyd.b(context).Z(og1Var, f, gxdVar);
            } catch (RemoteException | gu7 e) {
                fyd.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", azd.class.getSimpleName());
            }
        }
        this.e = rzdVar;
    }

    public static void g(pg1 pg1Var, int i) {
        n7g n7gVar = pg1Var.h;
        if (n7gVar.q) {
            n7gVar.q = false;
            lq9 lq9Var = n7gVar.n;
            if (lq9Var != null) {
                f2g f2gVar = n7gVar.m;
                rjf.e("Must be called from the main thread.");
                if (f2gVar != null) {
                    lq9Var.i.remove(f2gVar);
                }
            }
            n7gVar.c.T(null);
            pq2 pq2Var = n7gVar.h;
            if (pq2Var != null) {
                pq2Var.K();
                pq2Var.f = null;
            }
            pq2 pq2Var2 = n7gVar.i;
            if (pq2Var2 != null) {
                pq2Var2.K();
                pq2Var2.f = null;
            }
            ma7 ma7Var = n7gVar.p;
            if (ma7Var != null) {
                ma7Var.s0(null, null);
                n7gVar.p.u0(new MediaMetadataCompat(new Bundle()));
                n7gVar.j(0, null);
            }
            ma7 ma7Var2 = n7gVar.p;
            if (ma7Var2 != null) {
                ma7Var2.q0(false);
                z97 z97Var = (z97) n7gVar.p.b;
                MediaSession mediaSession = z97Var.a;
                z97Var.e.kill();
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
                z97Var.b.a.set(null);
                mediaSession.release();
                n7gVar.p = null;
            }
            n7gVar.n = null;
            n7gVar.o = null;
            n7gVar.h();
            if (i == 0) {
                n7gVar.i();
            }
        }
        i6e i6eVar = pg1Var.i;
        if (i6eVar != null) {
            z2c b = a3c.b();
            b.a = jxe.d;
            b.d = (char) 8403;
            i6eVar.e(1, b.a());
            i6eVar.h();
            cl6 cl6Var = mo4.m(i6eVar.g, i6eVar.l, "castDeviceControllerListenerKey").b;
            rjf.i(cl6Var, "Key must not be null");
            i6eVar.c(cl6Var, 8415);
            pg1Var.i = null;
        }
        pg1Var.k = null;
        lq9 lq9Var2 = pg1Var.j;
        if (lq9Var2 != null) {
            lq9Var2.v(null);
            pg1Var.j = null;
        }
    }

    public static void h(pg1 pg1Var, String str, Task task) {
        pr6 pr6Var = m;
        rzd rzdVar = pg1Var.e;
        if (rzdVar == null) {
            return;
        }
        byte b = 0;
        try {
            if (!task.isSuccessful()) {
                Exception exception = task.getException();
                if (!(exception instanceof cq)) {
                    gzd gzdVar = (gzd) rzdVar;
                    Parcel R = gzdVar.R();
                    R.writeInt(2476);
                    gzdVar.V(R, 5);
                    return;
                }
                int statusCode = ((cq) exception).getStatusCode();
                gzd gzdVar2 = (gzd) rzdVar;
                Parcel R2 = gzdVar2.R();
                R2.writeInt(statusCode);
                gzdVar2.V(R2, 5);
                return;
            }
            m0g m0gVar = (m0g) task.getResult();
            Status status = m0gVar.a;
            if (!status.b()) {
                pr6Var.b("%s() -> failure result", str);
                int i = status.a;
                gzd gzdVar3 = (gzd) rzdVar;
                Parcel R3 = gzdVar3.R();
                R3.writeInt(i);
                gzdVar3.V(R3, 5);
                return;
            }
            pr6Var.b("%s() -> success result", str);
            lq9 lq9Var = new lq9(new j0e());
            pg1Var.j = lq9Var;
            lq9Var.v(pg1Var.i);
            pg1Var.j.p(new f2g(pg1Var, b));
            pg1Var.j.u();
            n7g n7gVar = pg1Var.h;
            lq9 lq9Var2 = pg1Var.j;
            rjf.e("Must be called from the main thread.");
            n7gVar.a(lq9Var2, pg1Var.k);
            xt xtVar = m0gVar.b;
            rjf.h(xtVar);
            String str2 = m0gVar.c;
            String str3 = m0gVar.d;
            rjf.h(str3);
            boolean z = m0gVar.e;
            gzd gzdVar4 = (gzd) rzdVar;
            Parcel R4 = gzdVar4.R();
            r7e.c(R4, xtVar);
            R4.writeString(str2);
            R4.writeString(str3);
            R4.writeInt(z ? 1 : 0);
            gzdVar4.V(R4, 4);
        } catch (RemoteException e) {
            pr6Var.a(e, "Unable to call %s on %s.", "methods", rzd.class.getSimpleName());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(Bundle bundle) {
        boolean z;
        r1e r1eVar = this.a;
        pr6 pr6Var = rqa.b;
        CastDevice b = CastDevice.b(bundle);
        this.k = b;
        if (b != null) {
            i6e i6eVar = this.i;
            if (i6eVar != null) {
                z2c b2 = a3c.b();
                b2.a = jxe.d;
                b2.d = (char) 8403;
                i6eVar.e(1, b2.a());
                i6eVar.h();
                cl6 cl6Var = mo4.m(i6eVar.g, i6eVar.l, "castDeviceControllerListenerKey").b;
                rjf.i(cl6Var, "Key must not be null");
                i6eVar.c(cl6Var, 8415);
                this.i = null;
            }
            m.b("Acquiring a connection to Google Play Services for %s", this.k);
            CastDevice castDevice = this.k;
            rjf.h(castDevice);
            Bundle bundle2 = new Bundle();
            og1 og1Var = this.f;
            mg1 mg1Var = og1Var == null ? null : og1Var.f;
            b48 b48Var = mg1Var != null ? mg1Var.d : null;
            boolean z2 = mg1Var != null && mg1Var.e;
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_FRAMEWORK_NOTIFICATION_ENABLED", b48Var != null);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_REMOTE_CONTROL_NOTIFICATION_ENABLED", z2);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_ALWAYS_FOLLOW_SESSION_ENABLED", this.g.f);
            ma7 ma7Var = new ma7(castDevice, new x8g(this));
            ma7Var.d = bundle2;
            jg1 jg1Var = new jg1(ma7Var);
            Context context = this.c;
            int i = kg1.a;
            i6e i6eVar2 = new i6e(context, jg1Var);
            i6eVar2.F.add(new ywd(this));
            this.i = i6eVar2;
            el6 m2 = mo4.m(i6eVar2.g, i6eVar2.l, "castDeviceControllerListenerKey");
            wp9 wp9Var = new wp9();
            wp9Var.e = true;
            kkd kkdVar = new kkd((Object) i6eVar2, (byte) 5);
            twf twfVar = twf.f;
            wp9Var.c = m2;
            wp9Var.a = kkdVar;
            wp9Var.b = twfVar;
            wp9Var.d = new ng4[]{y5e.a};
            wp9Var.f = (short) 8428;
            i6eVar2.b(wp9Var.a());
            return;
        }
        rjf.e("Must be called from the main thread.");
        if (r1eVar != null) {
            try {
                e1e e1eVar = (e1e) r1eVar;
                Parcel T = e1eVar.T(e1eVar.R(), 9);
                int i2 = r7e.a;
                z = T.readInt() != 0;
                T.recycle();
            } catch (RemoteException e) {
                pr6Var.a(e, "Unable to call %s on %s.", "isResuming", r1e.class.getSimpleName());
            }
            if (z) {
                if (r1eVar != null) {
                    try {
                        e1e e1eVar2 = (e1e) r1eVar;
                        Parcel R = e1eVar2.R();
                        R.writeInt(2151);
                        e1eVar2.V(R, 12);
                        return;
                    } catch (RemoteException e2) {
                        pr6Var.a(e2, "Unable to call %s on %s.", "notifyFailedToStartSession", r1e.class.getSimpleName());
                        return;
                    }
                }
                return;
            }
            if (r1eVar != null) {
                try {
                    e1e e1eVar3 = (e1e) r1eVar;
                    Parcel R2 = e1eVar3.R();
                    R2.writeInt(2153);
                    e1eVar3.V(R2, 15);
                    return;
                } catch (RemoteException e3) {
                    pr6Var.a(e3, "Unable to call %s on %s.", "notifyFailedToResumeSession", r1e.class.getSimpleName());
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
