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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class cf1 extends gha {
    public static final el6 m = new el6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final oag e;
    public final bf1 f;
    public final ueg g;
    public final kii h;
    public ghg i;
    public ai9 j;
    public CastDevice k;
    public x6b l;

    public cf1(Context context, String str, String str2, bf1 bf1Var, ueg uegVar, kii kiiVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = bf1Var;
        this.g = uegVar;
        this.h = kiiVar;
        nr5 f = f();
        d8g d8gVar = new d8g(this);
        el6 el6Var = c9g.a;
        oag oagVar = null;
        if (f != null) {
            try {
                oagVar = c9g.b(context).Z(bf1Var, f, d8gVar);
            } catch (RemoteException | nn7 e) {
                c9g.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", x9g.class.getSimpleName());
            }
        }
        this.e = oagVar;
    }

    public static void g(cf1 cf1Var, int i) {
        kii kiiVar = cf1Var.h;
        if (kiiVar.q) {
            kiiVar.q = false;
            ai9 ai9Var = kiiVar.n;
            if (ai9Var != null) {
                cdi cdiVar = kiiVar.m;
                dvh.e("Must be called from the main thread.");
                if (cdiVar != null) {
                    ai9Var.i.remove(cdiVar);
                }
            }
            kiiVar.c.T(null);
            un2 un2Var = kiiVar.h;
            if (un2Var != null) {
                un2Var.N();
                un2Var.f = null;
            }
            un2 un2Var2 = kiiVar.i;
            if (un2Var2 != null) {
                un2Var2.N();
                un2Var2.f = null;
            }
            w37 w37Var = kiiVar.p;
            if (w37Var != null) {
                w37Var.h0(null, null);
                kiiVar.p.j0(new MediaMetadataCompat(new Bundle()));
                kiiVar.j(0, null);
            }
            w37 w37Var2 = kiiVar.p;
            if (w37Var2 != null) {
                w37Var2.f0(false);
                j37 j37Var = (j37) kiiVar.p.b;
                MediaSession mediaSession = j37Var.a;
                j37Var.e.kill();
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
                j37Var.b.a.set(null);
                mediaSession.release();
                kiiVar.p = null;
            }
            kiiVar.n = null;
            kiiVar.o = null;
            kiiVar.h();
            if (i == 0) {
                kiiVar.i();
            }
        }
        ghg ghgVar = cf1Var.i;
        if (ghgVar != null) {
            xee b = yee.b();
            b.a = g8h.d;
            b.d = (char) 8403;
            ghgVar.e(1, b.a());
            ghgVar.h();
            te6 te6Var = yd3.s0(ghgVar.g, ghgVar.l, "castDeviceControllerListenerKey").b;
            dvh.i(te6Var, "Key must not be null");
            ghgVar.c(te6Var, 8415);
            cf1Var.i = null;
        }
        cf1Var.k = null;
        ai9 ai9Var2 = cf1Var.j;
        if (ai9Var2 != null) {
            ai9Var2.v(null);
            cf1Var.j = null;
        }
    }

    public static void h(cf1 cf1Var, String str, Task task) {
        el6 el6Var = m;
        oag oagVar = cf1Var.e;
        if (oagVar == null) {
            return;
        }
        byte b = 0;
        try {
            if (!task.isSuccessful()) {
                Exception exception = task.getException();
                if (!(exception instanceof np)) {
                    dag dagVar = (dag) oagVar;
                    Parcel R = dagVar.R();
                    R.writeInt(2476);
                    dagVar.V(R, 5);
                    return;
                }
                int statusCode = ((np) exception).getStatusCode();
                dag dagVar2 = (dag) oagVar;
                Parcel R2 = dagVar2.R();
                R2.writeInt(statusCode);
                dagVar2.V(R2, 5);
                return;
            }
            jbi jbiVar = (jbi) task.getResult();
            Status status = jbiVar.a;
            if (!status.b()) {
                el6Var.b("%s() -> failure result", str);
                int i = status.a;
                dag dagVar3 = (dag) oagVar;
                Parcel R3 = dagVar3.R();
                R3.writeInt(i);
                dagVar3.V(R3, 5);
                return;
            }
            el6Var.b("%s() -> success result", str);
            ai9 ai9Var = new ai9(new hbg());
            cf1Var.j = ai9Var;
            ai9Var.v(cf1Var.i);
            cf1Var.j.p(new cdi(cf1Var, b));
            cf1Var.j.u();
            kii kiiVar = cf1Var.h;
            ai9 ai9Var2 = cf1Var.j;
            dvh.e("Must be called from the main thread.");
            kiiVar.a(ai9Var2, cf1Var.k);
            ht htVar = jbiVar.b;
            dvh.h(htVar);
            String str2 = jbiVar.c;
            String str3 = jbiVar.d;
            dvh.h(str3);
            boolean z = jbiVar.e;
            dag dagVar4 = (dag) oagVar;
            Parcel R4 = dagVar4.R();
            pig.c(R4, htVar);
            R4.writeString(str2);
            R4.writeString(str3);
            R4.writeInt(z ? 1 : 0);
            dagVar4.V(R4, 4);
        } catch (RemoteException e) {
            el6Var.a(e, "Unable to call %s on %s.", "methods", oag.class.getSimpleName());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(Bundle bundle) {
        boolean z;
        pcg pcgVar = this.a;
        el6 el6Var = gha.b;
        CastDevice b = CastDevice.b(bundle);
        this.k = b;
        if (b != null) {
            ghg ghgVar = this.i;
            if (ghgVar != null) {
                xee b2 = yee.b();
                b2.a = g8h.d;
                b2.d = (char) 8403;
                ghgVar.e(1, b2.a());
                ghgVar.h();
                te6 te6Var = yd3.s0(ghgVar.g, ghgVar.l, "castDeviceControllerListenerKey").b;
                dvh.i(te6Var, "Key must not be null");
                ghgVar.c(te6Var, 8415);
                this.i = null;
            }
            m.b("Acquiring a connection to Google Play Services for %s", this.k);
            CastDevice castDevice = this.k;
            dvh.h(castDevice);
            Bundle bundle2 = new Bundle();
            bf1 bf1Var = this.f;
            ze1 ze1Var = bf1Var == null ? null : bf1Var.f;
            ex7 ex7Var = ze1Var != null ? ze1Var.d : null;
            boolean z2 = ze1Var != null && ze1Var.e;
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_FRAMEWORK_NOTIFICATION_ENABLED", ex7Var != null);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_REMOTE_CONTROL_NOTIFICATION_ENABLED", z2);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_ALWAYS_FOLLOW_SESSION_ENABLED", this.g.f);
            w37 w37Var = new w37(castDevice, new uji(this));
            w37Var.d = bundle2;
            we1 we1Var = new we1(w37Var);
            Context context = this.c;
            int i = xe1.a;
            ghg ghgVar2 = new ghg(context, we1Var);
            ghgVar2.F.add(new u7g(this));
            this.i = ghgVar2;
            ve6 s0 = yd3.s0(ghgVar2.g, ghgVar2.l, "castDeviceControllerListenerKey");
            lh9 lh9Var = new lh9();
            lh9Var.e = true;
            q19 q19Var = new q19(ghgVar2, (byte) 29);
            q7i q7iVar = q7i.f;
            lh9Var.c = s0;
            lh9Var.a = q19Var;
            lh9Var.b = q7iVar;
            lh9Var.d = new sc4[]{bhg.a};
            lh9Var.f = (short) 8428;
            ghgVar2.b(lh9Var.a());
            return;
        }
        dvh.e("Must be called from the main thread.");
        if (pcgVar != null) {
            try {
                ccg ccgVar = (ccg) pcgVar;
                Parcel T = ccgVar.T(ccgVar.R(), 9);
                int i2 = pig.a;
                z = T.readInt() != 0;
                T.recycle();
            } catch (RemoteException e) {
                el6Var.a(e, "Unable to call %s on %s.", "isResuming", pcg.class.getSimpleName());
            }
            if (z) {
                if (pcgVar != null) {
                    try {
                        ccg ccgVar2 = (ccg) pcgVar;
                        Parcel R = ccgVar2.R();
                        R.writeInt(2151);
                        ccgVar2.V(R, 12);
                        return;
                    } catch (RemoteException e2) {
                        el6Var.a(e2, "Unable to call %s on %s.", "notifyFailedToStartSession", pcg.class.getSimpleName());
                        return;
                    }
                }
                return;
            }
            if (pcgVar != null) {
                try {
                    ccg ccgVar3 = (ccg) pcgVar;
                    Parcel R2 = ccgVar3.R();
                    R2.writeInt(2153);
                    ccgVar3.V(R2, 15);
                    return;
                } catch (RemoteException e3) {
                    el6Var.a(e3, "Unable to call %s on %s.", "notifyFailedToResumeSession", pcg.class.getSimpleName());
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
