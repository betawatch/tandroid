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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ne1 extends iea {
    public static final ki6 m = new ki6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final pjd e;
    public final me1 f;
    public final aod g;
    public final rrf h;
    public kqd i;
    public ff9 j;
    public CastDevice k;
    public mhe l;

    public ne1(Context context, String str, String str2, me1 me1Var, aod aodVar, rrf rrfVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = me1Var;
        this.g = aodVar;
        this.h = rrfVar;
        wo5 f = f();
        bhd bhdVar = new bhd(this);
        ki6 ki6Var = did.a;
        pjd pjdVar = null;
        if (f != null) {
            try {
                pjdVar = did.b(context).Z(me1Var, f, bhdVar);
            } catch (RemoteException | el7 e) {
                did.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", yid.class.getSimpleName());
            }
        }
        this.e = pjdVar;
    }

    public static void g(ne1 ne1Var, int i) {
        rrf rrfVar = ne1Var.h;
        if (rrfVar.q) {
            rrfVar.q = false;
            ff9 ff9Var = rrfVar.n;
            if (ff9Var != null) {
                jmf jmfVar = rrfVar.m;
                u2f.e("Must be called from the main thread.");
                if (jmfVar != null) {
                    ff9Var.i.remove(jmfVar);
                }
            }
            rrfVar.c.T(null);
            sn2 sn2Var = rrfVar.h;
            if (sn2Var != null) {
                sn2Var.K();
                sn2Var.f = null;
            }
            sn2 sn2Var2 = rrfVar.i;
            if (sn2Var2 != null) {
                sn2Var2.K();
                sn2Var2.f = null;
            }
            p17 p17Var = rrfVar.p;
            if (p17Var != null) {
                p17Var.q0(null, null);
                rrfVar.p.s0(new MediaMetadataCompat(new Bundle()));
                rrfVar.j(0, null);
            }
            p17 p17Var2 = rrfVar.p;
            if (p17Var2 != null) {
                p17Var2.n0(false);
                c17 c17Var = (c17) rrfVar.p.b;
                MediaSession mediaSession = c17Var.a;
                c17Var.e.kill();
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
                c17Var.b.a.set(null);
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
        kqd kqdVar = ne1Var.i;
        if (kqdVar != null) {
            tpb b = upb.b();
            b.a = lj5.e;
            b.d = (char) 8403;
            kqdVar.e(1, b.a());
            kqdVar.h();
            xb6 xb6Var = ap3.C(kqdVar.g, kqdVar.l, "castDeviceControllerListenerKey").b;
            u2f.i(xb6Var, "Key must not be null");
            kqdVar.c(xb6Var, 8415);
            ne1Var.i = null;
        }
        ne1Var.k = null;
        ff9 ff9Var2 = ne1Var.j;
        if (ff9Var2 != null) {
            ff9Var2.v(null);
            ne1Var.j = null;
        }
    }

    public static void h(ne1 ne1Var, String str, Task task) {
        ki6 ki6Var = m;
        pjd pjdVar = ne1Var.e;
        if (pjdVar == null) {
            return;
        }
        byte b = 0;
        try {
            if (!task.isSuccessful()) {
                Exception exception = task.getException();
                if (!(exception instanceof oo)) {
                    ejd ejdVar = (ejd) pjdVar;
                    Parcel R = ejdVar.R();
                    R.writeInt(2476);
                    ejdVar.V(R, 5);
                    return;
                }
                int statusCode = ((oo) exception).getStatusCode();
                ejd ejdVar2 = (ejd) pjdVar;
                Parcel R2 = ejdVar2.R();
                R2.writeInt(statusCode);
                ejdVar2.V(R2, 5);
                return;
            }
            qkf qkfVar = (qkf) task.getResult();
            Status status = qkfVar.a;
            if (!status.b()) {
                ki6Var.b("%s() -> failure result", str);
                int i = status.a;
                ejd ejdVar3 = (ejd) pjdVar;
                Parcel R3 = ejdVar3.R();
                R3.writeInt(i);
                ejdVar3.V(R3, 5);
                return;
            }
            ki6Var.b("%s() -> success result", str);
            ff9 ff9Var = new ff9(new jkd());
            ne1Var.j = ff9Var;
            ff9Var.v(ne1Var.i);
            ne1Var.j.p(new jmf(ne1Var, b));
            ne1Var.j.u();
            rrf rrfVar = ne1Var.h;
            ff9 ff9Var2 = ne1Var.j;
            u2f.e("Must be called from the main thread.");
            rrfVar.a(ff9Var2, ne1Var.k);
            js jsVar = qkfVar.b;
            u2f.h(jsVar);
            String str2 = qkfVar.c;
            String str3 = qkfVar.d;
            u2f.h(str3);
            boolean z = qkfVar.e;
            ejd ejdVar4 = (ejd) pjdVar;
            Parcel R4 = ejdVar4.R();
            srd.c(R4, jsVar);
            R4.writeString(str2);
            R4.writeString(str3);
            R4.writeInt(z ? 1 : 0);
            ejdVar4.V(R4, 4);
        } catch (RemoteException e) {
            ki6Var.a(e, "Unable to call %s on %s.", "methods", pjd.class.getSimpleName());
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
        ki6 ki6Var = iea.b;
        CastDevice b = CastDevice.b(bundle);
        this.k = b;
        byte b2 = 2;
        if (b != null) {
            kqd kqdVar = this.i;
            if (kqdVar != null) {
                tpb b3 = upb.b();
                b3.a = lj5.e;
                b3.d = (char) 8403;
                kqdVar.e(1, b3.a());
                kqdVar.h();
                xb6 xb6Var = ap3.C(kqdVar.g, kqdVar.l, "castDeviceControllerListenerKey").b;
                u2f.i(xb6Var, "Key must not be null");
                kqdVar.c(xb6Var, 8415);
                this.i = null;
            }
            m.b("Acquiring a connection to Google Play Services for %s", this.k);
            CastDevice castDevice = this.k;
            u2f.h(castDevice);
            Bundle bundle2 = new Bundle();
            me1 me1Var = this.f;
            ke1 ke1Var = me1Var == null ? null : me1Var.f;
            kt7 kt7Var = ke1Var != null ? ke1Var.d : null;
            boolean z2 = ke1Var != null && ke1Var.e;
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_FRAMEWORK_NOTIFICATION_ENABLED", kt7Var != null);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_REMOTE_CONTROL_NOTIFICATION_ENABLED", z2);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_ALWAYS_FOLLOW_SESSION_ENABLED", this.g.f);
            p17 p17Var = new p17(castDevice, new btf(this));
            p17Var.d = bundle2;
            he1 he1Var = new he1(p17Var);
            Context context = this.c;
            int i = ie1.a;
            kqd kqdVar2 = new kqd(context, he1Var);
            kqdVar2.F.add(new tgd(this));
            this.i = kqdVar2;
            zb6 C = ap3.C(kqdVar2.g, kqdVar2.l, "castDeviceControllerListenerKey");
            qe9 qe9Var = new qe9();
            qe9Var.e = true;
            wed wedVar = new wed(kqdVar2, b2);
            qaf qafVar = qaf.f;
            qe9Var.c = C;
            qe9Var.a = wedVar;
            qe9Var.b = qafVar;
            qe9Var.d = new bb4[]{vpd.a};
            qe9Var.f = (short) 8428;
            kqdVar2.b(qe9Var.a());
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
                ki6Var.a(e, "Unable to call %s on %s.", "isResuming", rld.class.getSimpleName());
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
                        ki6Var.a(e2, "Unable to call %s on %s.", "notifyFailedToStartSession", rld.class.getSimpleName());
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
                    ki6Var.a(e3, "Unable to call %s on %s.", "notifyFailedToResumeSession", rld.class.getSimpleName());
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
