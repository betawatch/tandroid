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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class kg1 extends kqa {
    public static final jr6 m = new jr6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final sif e;
    public final jg1 f;
    public final zmf g;
    public final oqh h;
    public jpf i;
    public gq9 j;
    public CastDevice k;
    public hde l;

    public kg1(Context context, String str, String str2, jg1 jg1Var, zmf zmfVar, oqh oqhVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = jg1Var;
        this.g = zmfVar;
        this.h = oqhVar;
        ax5 f = f();
        hgf hgfVar = new hgf(this);
        jr6 jr6Var = ghf.a;
        sif sifVar = null;
        if (f != null) {
            try {
                sifVar = ghf.b(context).Z(jg1Var, f, hgfVar);
            } catch (RemoteException | cu7 e) {
                ghf.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", bif.class.getSimpleName());
            }
        }
        this.e = sifVar;
    }

    public static void g(kg1 kg1Var, int i) {
        oqh oqhVar = kg1Var.h;
        if (oqhVar.q) {
            oqhVar.q = false;
            gq9 gq9Var = oqhVar.n;
            if (gq9Var != null) {
                flh flhVar = oqhVar.m;
                t2h.e("Must be called from the main thread.");
                if (flhVar != null) {
                    gq9Var.i.remove(flhVar);
                }
            }
            oqhVar.c.T(null);
            iq2 iq2Var = oqhVar.h;
            if (iq2Var != null) {
                iq2Var.J();
                iq2Var.f = null;
            }
            iq2 iq2Var2 = oqhVar.i;
            if (iq2Var2 != null) {
                iq2Var2.J();
                iq2Var2.f = null;
            }
            fa7 fa7Var = oqhVar.p;
            if (fa7Var != null) {
                fa7Var.q0(null, null);
                oqhVar.p.t0(new MediaMetadataCompat(new Bundle()));
                oqhVar.j(0, null);
            }
            fa7 fa7Var2 = oqhVar.p;
            if (fa7Var2 != null) {
                fa7Var2.o0(false);
                s97 s97Var = (s97) oqhVar.p.b;
                MediaSession mediaSession = s97Var.a;
                s97Var.e.kill();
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
                s97Var.b.a.set(null);
                mediaSession.release();
                oqhVar.p = null;
            }
            oqhVar.n = null;
            oqhVar.o = null;
            oqhVar.h();
            if (i == 0) {
                oqhVar.i();
            }
        }
        jpf jpfVar = kg1Var.i;
        if (jpfVar != null) {
            bmd b = cmd.b();
            b.a = jgg.d;
            b.d = (char) 8403;
            jpfVar.e(1, b.a());
            jpfVar.h();
            wk6 wk6Var = gk3.z(jpfVar.g, jpfVar.l, "castDeviceControllerListenerKey").b;
            t2h.i(wk6Var, "Key must not be null");
            jpfVar.c(wk6Var, 8415);
            kg1Var.i = null;
        }
        kg1Var.k = null;
        gq9 gq9Var2 = kg1Var.j;
        if (gq9Var2 != null) {
            gq9Var2.v(null);
            kg1Var.j = null;
        }
    }

    public static void h(kg1 kg1Var, String str, Task task) {
        jr6 jr6Var = m;
        sif sifVar = kg1Var.e;
        if (sifVar == null) {
            return;
        }
        byte b = 0;
        try {
            if (!task.isSuccessful()) {
                Exception exception = task.getException();
                if (!(exception instanceof aq)) {
                    hif hifVar = (hif) sifVar;
                    Parcel R = hifVar.R();
                    R.writeInt(2476);
                    hifVar.V(R, 5);
                    return;
                }
                int statusCode = ((aq) exception).getStatusCode();
                hif hifVar2 = (hif) sifVar;
                Parcel R2 = hifVar2.R();
                R2.writeInt(statusCode);
                hifVar2.V(R2, 5);
                return;
            }
            mjh mjhVar = (mjh) task.getResult();
            Status status = mjhVar.a;
            if (!status.b()) {
                jr6Var.b("%s() -> failure result", str);
                int i = status.a;
                hif hifVar3 = (hif) sifVar;
                Parcel R3 = hifVar3.R();
                R3.writeInt(i);
                hifVar3.V(R3, 5);
                return;
            }
            jr6Var.b("%s() -> success result", str);
            gq9 gq9Var = new gq9(new kjf());
            kg1Var.j = gq9Var;
            gq9Var.v(kg1Var.i);
            kg1Var.j.p(new flh(kg1Var, b));
            kg1Var.j.u();
            oqh oqhVar = kg1Var.h;
            gq9 gq9Var2 = kg1Var.j;
            t2h.e("Must be called from the main thread.");
            oqhVar.a(gq9Var2, kg1Var.k);
            vt vtVar = mjhVar.b;
            t2h.h(vtVar);
            String str2 = mjhVar.c;
            String str3 = mjhVar.d;
            t2h.h(str3);
            boolean z = mjhVar.e;
            hif hifVar4 = (hif) sifVar;
            Parcel R4 = hifVar4.R();
            sqf.c(R4, vtVar);
            R4.writeString(str2);
            R4.writeString(str3);
            R4.writeInt(z ? 1 : 0);
            hifVar4.V(R4, 4);
        } catch (RemoteException e) {
            jr6Var.a(e, "Unable to call %s on %s.", "methods", sif.class.getSimpleName());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(Bundle bundle) {
        boolean z;
        skf skfVar = this.a;
        jr6 jr6Var = kqa.b;
        CastDevice b = CastDevice.b(bundle);
        this.k = b;
        byte b2 = 2;
        if (b != null) {
            jpf jpfVar = this.i;
            if (jpfVar != null) {
                bmd b3 = cmd.b();
                b3.a = jgg.d;
                b3.d = (char) 8403;
                jpfVar.e(1, b3.a());
                jpfVar.h();
                wk6 wk6Var = gk3.z(jpfVar.g, jpfVar.l, "castDeviceControllerListenerKey").b;
                t2h.i(wk6Var, "Key must not be null");
                jpfVar.c(wk6Var, 8415);
                this.i = null;
            }
            m.b("Acquiring a connection to Google Play Services for %s", this.k);
            CastDevice castDevice = this.k;
            t2h.h(castDevice);
            Bundle bundle2 = new Bundle();
            jg1 jg1Var = this.f;
            hg1 hg1Var = jg1Var == null ? null : jg1Var.f;
            w38 w38Var = hg1Var != null ? hg1Var.d : null;
            boolean z2 = hg1Var != null && hg1Var.e;
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_FRAMEWORK_NOTIFICATION_ENABLED", w38Var != null);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_REMOTE_CONTROL_NOTIFICATION_ENABLED", z2);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_ALWAYS_FOLLOW_SESSION_ENABLED", this.g.f);
            fa7 fa7Var = new fa7(castDevice, new yrh(this));
            fa7Var.d = bundle2;
            eg1 eg1Var = new eg1(fa7Var);
            Context context = this.c;
            int i = fg1.a;
            jpf jpfVar2 = new jpf(context, eg1Var);
            jpfVar2.F.add(new zff(this));
            this.i = jpfVar2;
            yk6 z3 = gk3.z(jpfVar2.g, jpfVar2.l, "castDeviceControllerListenerKey");
            rp9 rp9Var = new rp9();
            rp9Var.e = true;
            cef cefVar = new cef(jpfVar2, b2);
            tfh tfhVar = tfh.f;
            rp9Var.c = z3;
            rp9Var.a = cefVar;
            rp9Var.b = tfhVar;
            rp9Var.d = new hg4[]{fpf.a};
            rp9Var.f = (short) 8428;
            jpfVar2.b(rp9Var.a());
            return;
        }
        t2h.e("Must be called from the main thread.");
        if (skfVar != null) {
            try {
                fkf fkfVar = (fkf) skfVar;
                Parcel T = fkfVar.T(fkfVar.R(), 9);
                int i2 = sqf.a;
                z = T.readInt() != 0;
                T.recycle();
            } catch (RemoteException e) {
                jr6Var.a(e, "Unable to call %s on %s.", "isResuming", skf.class.getSimpleName());
            }
            if (z) {
                if (skfVar != null) {
                    try {
                        fkf fkfVar2 = (fkf) skfVar;
                        Parcel R = fkfVar2.R();
                        R.writeInt(2151);
                        fkfVar2.V(R, 12);
                        return;
                    } catch (RemoteException e2) {
                        jr6Var.a(e2, "Unable to call %s on %s.", "notifyFailedToStartSession", skf.class.getSimpleName());
                        return;
                    }
                }
                return;
            }
            if (skfVar != null) {
                try {
                    fkf fkfVar3 = (fkf) skfVar;
                    Parcel R2 = fkfVar3.R();
                    R2.writeInt(2153);
                    fkfVar3.V(R2, 15);
                    return;
                } catch (RemoteException e3) {
                    jr6Var.a(e3, "Unable to call %s on %s.", "notifyFailedToResumeSession", skf.class.getSimpleName());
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
