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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class me1 extends hea {
    public static final ii6 m = new ii6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final pjd e;
    public final le1 f;
    public final aod g;
    public final rrf h;
    public kqd i;
    public ef9 j;
    public CastDevice k;
    public mhe l;

    public me1(Context context, String str, String str2, le1 le1Var, aod aodVar, rrf rrfVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = le1Var;
        this.g = aodVar;
        this.h = rrfVar;
        uo5 f = f();
        bhd bhdVar = new bhd(this);
        ii6 ii6Var = did.a;
        pjd pjdVar = null;
        if (f != null) {
            try {
                pjdVar = did.b(context).Z(le1Var, f, bhdVar);
            } catch (RemoteException | dl7 e) {
                did.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", yid.class.getSimpleName());
            }
        }
        this.e = pjdVar;
    }

    public static void g(me1 me1Var, int i) {
        rrf rrfVar = me1Var.h;
        if (rrfVar.q) {
            rrfVar.q = false;
            ef9 ef9Var = rrfVar.n;
            if (ef9Var != null) {
                jmf jmfVar = rrfVar.m;
                u2f.e("Must be called from the main thread.");
                if (jmfVar != null) {
                    ef9Var.i.remove(jmfVar);
                }
            }
            rrfVar.c.T(null);
            rn2 rn2Var = rrfVar.h;
            if (rn2Var != null) {
                rn2Var.K();
                rn2Var.f = null;
            }
            rn2 rn2Var2 = rrfVar.i;
            if (rn2Var2 != null) {
                rn2Var2.K();
                rn2Var2.f = null;
            }
            n17 n17Var = rrfVar.p;
            if (n17Var != null) {
                n17Var.q0(null, null);
                rrfVar.p.s0(new MediaMetadataCompat(new Bundle()));
                rrfVar.j(0, null);
            }
            n17 n17Var2 = rrfVar.p;
            if (n17Var2 != null) {
                n17Var2.n0(false);
                a17 a17Var = (a17) rrfVar.p.b;
                MediaSession mediaSession = a17Var.a;
                a17Var.e.kill();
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
                a17Var.b.a.set(null);
                mediaSession.release();
                rrfVar.p = null;
            }
            rrfVar.n = null;
            rrfVar.o = null;
            rrfVar.h();
            if (i == 0) {
                rrfVar.i();
            }
        }
        kqd kqdVar = me1Var.i;
        if (kqdVar != null) {
            spb b = tpb.b();
            b.a = jj5.e;
            b.d = (char) 8403;
            kqdVar.e(1, b.a());
            kqdVar.h();
            vb6 vb6Var = zo3.C(kqdVar.g, kqdVar.l, "castDeviceControllerListenerKey").b;
            u2f.i(vb6Var, "Key must not be null");
            kqdVar.c(vb6Var, 8415);
            me1Var.i = null;
        }
        me1Var.k = null;
        ef9 ef9Var2 = me1Var.j;
        if (ef9Var2 != null) {
            ef9Var2.v(null);
            me1Var.j = null;
        }
    }

    public static void h(me1 me1Var, String str, Task task) {
        ii6 ii6Var = m;
        pjd pjdVar = me1Var.e;
        if (pjdVar == null) {
            return;
        }
        byte b = 0;
        try {
            if (!task.isSuccessful()) {
                Exception exception = task.getException();
                if (!(exception instanceof no)) {
                    ejd ejdVar = (ejd) pjdVar;
                    Parcel R = ejdVar.R();
                    R.writeInt(2476);
                    ejdVar.V(R, 5);
                    return;
                }
                int statusCode = ((no) exception).getStatusCode();
                ejd ejdVar2 = (ejd) pjdVar;
                Parcel R2 = ejdVar2.R();
                R2.writeInt(statusCode);
                ejdVar2.V(R2, 5);
                return;
            }
            qkf qkfVar = (qkf) task.getResult();
            Status status = qkfVar.a;
            if (!status.b()) {
                ii6Var.b("%s() -> failure result", str);
                int i = status.a;
                ejd ejdVar3 = (ejd) pjdVar;
                Parcel R3 = ejdVar3.R();
                R3.writeInt(i);
                ejdVar3.V(R3, 5);
                return;
            }
            ii6Var.b("%s() -> success result", str);
            ef9 ef9Var = new ef9(new jkd());
            me1Var.j = ef9Var;
            ef9Var.v(me1Var.i);
            me1Var.j.p(new jmf(me1Var, b));
            me1Var.j.u();
            rrf rrfVar = me1Var.h;
            ef9 ef9Var2 = me1Var.j;
            u2f.e("Must be called from the main thread.");
            rrfVar.a(ef9Var2, me1Var.k);
            is isVar = qkfVar.b;
            u2f.h(isVar);
            String str2 = qkfVar.c;
            String str3 = qkfVar.d;
            u2f.h(str3);
            boolean z = qkfVar.e;
            ejd ejdVar4 = (ejd) pjdVar;
            Parcel R4 = ejdVar4.R();
            srd.c(R4, isVar);
            R4.writeString(str2);
            R4.writeString(str3);
            R4.writeInt(z ? 1 : 0);
            ejdVar4.V(R4, 4);
        } catch (RemoteException e) {
            ii6Var.a(e, "Unable to call %s on %s.", "methods", pjd.class.getSimpleName());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(Bundle bundle) {
        boolean z;
        rld rldVar = this.a;
        ii6 ii6Var = hea.b;
        CastDevice b = CastDevice.b(bundle);
        this.k = b;
        byte b2 = 2;
        if (b != null) {
            kqd kqdVar = this.i;
            if (kqdVar != null) {
                spb b3 = tpb.b();
                b3.a = jj5.e;
                b3.d = (char) 8403;
                kqdVar.e(1, b3.a());
                kqdVar.h();
                vb6 vb6Var = zo3.C(kqdVar.g, kqdVar.l, "castDeviceControllerListenerKey").b;
                u2f.i(vb6Var, "Key must not be null");
                kqdVar.c(vb6Var, 8415);
                this.i = null;
            }
            m.b("Acquiring a connection to Google Play Services for %s", this.k);
            CastDevice castDevice = this.k;
            u2f.h(castDevice);
            Bundle bundle2 = new Bundle();
            le1 le1Var = this.f;
            je1 je1Var = le1Var == null ? null : le1Var.f;
            jt7 jt7Var = je1Var != null ? je1Var.d : null;
            boolean z2 = je1Var != null && je1Var.e;
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_FRAMEWORK_NOTIFICATION_ENABLED", jt7Var != null);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_REMOTE_CONTROL_NOTIFICATION_ENABLED", z2);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_ALWAYS_FOLLOW_SESSION_ENABLED", this.g.f);
            n17 n17Var = new n17(castDevice, new btf(this));
            n17Var.d = bundle2;
            ge1 ge1Var = new ge1(n17Var);
            Context context = this.c;
            int i = he1.a;
            kqd kqdVar2 = new kqd(context, ge1Var);
            kqdVar2.F.add(new tgd(this));
            this.i = kqdVar2;
            xb6 C = zo3.C(kqdVar2.g, kqdVar2.l, "castDeviceControllerListenerKey");
            pe9 pe9Var = new pe9();
            pe9Var.e = true;
            wed wedVar = new wed(kqdVar2, b2);
            qaf qafVar = qaf.f;
            pe9Var.c = C;
            pe9Var.a = wedVar;
            pe9Var.b = qafVar;
            pe9Var.d = new ab4[]{vpd.a};
            pe9Var.f = (short) 8428;
            kqdVar2.b(pe9Var.a());
            return;
        }
        u2f.e("Must be called from the main thread.");
        if (rldVar != null) {
            try {
                eld eldVar = (eld) rldVar;
                Parcel T = eldVar.T(eldVar.R(), 9);
                int i2 = srd.a;
                z = T.readInt() != 0;
                T.recycle();
            } catch (RemoteException e) {
                ii6Var.a(e, "Unable to call %s on %s.", "isResuming", rld.class.getSimpleName());
            }
            if (z) {
                if (rldVar != null) {
                    try {
                        eld eldVar2 = (eld) rldVar;
                        Parcel R = eldVar2.R();
                        R.writeInt(2151);
                        eldVar2.V(R, 12);
                        return;
                    } catch (RemoteException e2) {
                        ii6Var.a(e2, "Unable to call %s on %s.", "notifyFailedToStartSession", rld.class.getSimpleName());
                        return;
                    }
                }
                return;
            }
            if (rldVar != null) {
                try {
                    eld eldVar3 = (eld) rldVar;
                    Parcel R2 = eldVar3.R();
                    R2.writeInt(2153);
                    eldVar3.V(R2, 15);
                    return;
                } catch (RemoteException e3) {
                    ii6Var.a(e3, "Unable to call %s on %s.", "notifyFailedToResumeSession", rld.class.getSimpleName());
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
