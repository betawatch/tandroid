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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class lg1 extends jra {
    public static final lr6 m = new lr6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final hkf e;
    public final kg1 f;
    public final oof g;
    public final dsh h;
    public yqf i;
    public fr9 j;
    public CastDevice k;
    public tee l;

    public lg1(Context context, String str, String str2, kg1 kg1Var, oof oofVar, dsh dshVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = kg1Var;
        this.g = oofVar;
        this.h = dshVar;
        cx5 f = f();
        whf whfVar = new whf(this);
        lr6 lr6Var = vif.a;
        hkf hkfVar = null;
        if (f != null) {
            try {
                hkfVar = vif.b(context).Z(kg1Var, f, whfVar);
            } catch (RemoteException | qu7 e) {
                vif.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", qjf.class.getSimpleName());
            }
        }
        this.e = hkfVar;
    }

    public static void g(lg1 lg1Var, int i) {
        dsh dshVar = lg1Var.h;
        if (dshVar.q) {
            dshVar.q = false;
            fr9 fr9Var = dshVar.n;
            if (fr9Var != null) {
                umh umhVar = dshVar.m;
                g4h.e("Must be called from the main thread.");
                if (umhVar != null) {
                    fr9Var.i.remove(umhVar);
                }
            }
            dshVar.c.T(null);
            jq2 jq2Var = dshVar.h;
            if (jq2Var != null) {
                jq2Var.J();
                jq2Var.f = null;
            }
            jq2 jq2Var2 = dshVar.i;
            if (jq2Var2 != null) {
                jq2Var2.J();
                jq2Var2.f = null;
            }
            ta7 ta7Var = dshVar.p;
            if (ta7Var != null) {
                ta7Var.q0(null, null);
                dshVar.p.t0(new MediaMetadataCompat(new Bundle()));
                dshVar.j(0, null);
            }
            ta7 ta7Var2 = dshVar.p;
            if (ta7Var2 != null) {
                ta7Var2.o0(false);
                ga7 ga7Var = (ga7) dshVar.p.b;
                MediaSession mediaSession = ga7Var.a;
                ga7Var.e.kill();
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
                ga7Var.b.a.set(null);
                mediaSession.release();
                dshVar.p = null;
            }
            dshVar.n = null;
            dshVar.o = null;
            dshVar.h();
            if (i == 0) {
                dshVar.i();
            }
        }
        yqf yqfVar = lg1Var.i;
        if (yqfVar != null) {
            knd b = lnd.b();
            b.a = yhg.d;
            b.d = (char) 8403;
            yqfVar.e(1, b.a());
            yqfVar.h();
            yk6 yk6Var = hk3.z(yqfVar.g, yqfVar.l, "castDeviceControllerListenerKey").b;
            g4h.i(yk6Var, "Key must not be null");
            yqfVar.c(yk6Var, 8415);
            lg1Var.i = null;
        }
        lg1Var.k = null;
        fr9 fr9Var2 = lg1Var.j;
        if (fr9Var2 != null) {
            fr9Var2.v(null);
            lg1Var.j = null;
        }
    }

    public static void h(lg1 lg1Var, String str, Task task) {
        lr6 lr6Var = m;
        hkf hkfVar = lg1Var.e;
        if (hkfVar == null) {
            return;
        }
        byte b = 0;
        try {
            if (!task.isSuccessful()) {
                Exception exception = task.getException();
                if (!(exception instanceof aq)) {
                    wjf wjfVar = (wjf) hkfVar;
                    Parcel R = wjfVar.R();
                    R.writeInt(2476);
                    wjfVar.V(R, 5);
                    return;
                }
                int statusCode = ((aq) exception).getStatusCode();
                wjf wjfVar2 = (wjf) hkfVar;
                Parcel R2 = wjfVar2.R();
                R2.writeInt(statusCode);
                wjfVar2.V(R2, 5);
                return;
            }
            blh blhVar = (blh) task.getResult();
            Status status = blhVar.a;
            if (!status.b()) {
                lr6Var.b("%s() -> failure result", str);
                int i = status.a;
                wjf wjfVar3 = (wjf) hkfVar;
                Parcel R3 = wjfVar3.R();
                R3.writeInt(i);
                wjfVar3.V(R3, 5);
                return;
            }
            lr6Var.b("%s() -> success result", str);
            fr9 fr9Var = new fr9(new zkf());
            lg1Var.j = fr9Var;
            fr9Var.v(lg1Var.i);
            lg1Var.j.p(new umh(lg1Var, b));
            lg1Var.j.u();
            dsh dshVar = lg1Var.h;
            fr9 fr9Var2 = lg1Var.j;
            g4h.e("Must be called from the main thread.");
            dshVar.a(fr9Var2, lg1Var.k);
            vt vtVar = blhVar.b;
            g4h.h(vtVar);
            String str2 = blhVar.c;
            String str3 = blhVar.d;
            g4h.h(str3);
            boolean z = blhVar.e;
            wjf wjfVar4 = (wjf) hkfVar;
            Parcel R4 = wjfVar4.R();
            hsf.c(R4, vtVar);
            R4.writeString(str2);
            R4.writeString(str3);
            R4.writeInt(z ? 1 : 0);
            wjfVar4.V(R4, 4);
        } catch (RemoteException e) {
            lr6Var.a(e, "Unable to call %s on %s.", "methods", hkf.class.getSimpleName());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(Bundle bundle) {
        boolean z;
        hmf hmfVar = this.a;
        lr6 lr6Var = jra.b;
        CastDevice b = CastDevice.b(bundle);
        this.k = b;
        byte b2 = 2;
        if (b != null) {
            yqf yqfVar = this.i;
            if (yqfVar != null) {
                knd b3 = lnd.b();
                b3.a = yhg.d;
                b3.d = (char) 8403;
                yqfVar.e(1, b3.a());
                yqfVar.h();
                yk6 yk6Var = hk3.z(yqfVar.g, yqfVar.l, "castDeviceControllerListenerKey").b;
                g4h.i(yk6Var, "Key must not be null");
                yqfVar.c(yk6Var, 8415);
                this.i = null;
            }
            m.b("Acquiring a connection to Google Play Services for %s", this.k);
            CastDevice castDevice = this.k;
            g4h.h(castDevice);
            Bundle bundle2 = new Bundle();
            kg1 kg1Var = this.f;
            ig1 ig1Var = kg1Var == null ? null : kg1Var.f;
            k48 k48Var = ig1Var != null ? ig1Var.d : null;
            boolean z2 = ig1Var != null && ig1Var.e;
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_FRAMEWORK_NOTIFICATION_ENABLED", k48Var != null);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_REMOTE_CONTROL_NOTIFICATION_ENABLED", z2);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_ALWAYS_FOLLOW_SESSION_ENABLED", this.g.f);
            ta7 ta7Var = new ta7(castDevice, new nth(this));
            ta7Var.d = bundle2;
            fg1 fg1Var = new fg1(ta7Var);
            Context context = this.c;
            int i = gg1.a;
            yqf yqfVar2 = new yqf(context, fg1Var);
            yqfVar2.F.add(new ohf(this));
            this.i = yqfVar2;
            al6 z3 = hk3.z(yqfVar2.g, yqfVar2.l, "castDeviceControllerListenerKey");
            qq9 qq9Var = new qq9();
            qq9Var.e = true;
            rff rffVar = new rff(yqfVar2, b2);
            ihh ihhVar = ihh.f;
            qq9Var.c = z3;
            qq9Var.a = rffVar;
            qq9Var.b = ihhVar;
            qq9Var.d = new ig4[]{oqf.a};
            qq9Var.f = (short) 8428;
            yqfVar2.b(qq9Var.a());
            return;
        }
        g4h.e("Must be called from the main thread.");
        if (hmfVar != null) {
            try {
                ulf ulfVar = (ulf) hmfVar;
                Parcel T = ulfVar.T(ulfVar.R(), 9);
                int i2 = hsf.a;
                z = T.readInt() != 0;
                T.recycle();
            } catch (RemoteException e) {
                lr6Var.a(e, "Unable to call %s on %s.", "isResuming", hmf.class.getSimpleName());
            }
            if (z) {
                if (hmfVar != null) {
                    try {
                        ulf ulfVar2 = (ulf) hmfVar;
                        Parcel R = ulfVar2.R();
                        R.writeInt(2151);
                        ulfVar2.V(R, 12);
                        return;
                    } catch (RemoteException e2) {
                        lr6Var.a(e2, "Unable to call %s on %s.", "notifyFailedToStartSession", hmf.class.getSimpleName());
                        return;
                    }
                }
                return;
            }
            if (hmfVar != null) {
                try {
                    ulf ulfVar3 = (ulf) hmfVar;
                    Parcel R2 = ulfVar3.R();
                    R2.writeInt(2153);
                    ulfVar3.V(R2, 15);
                    return;
                } catch (RemoteException e3) {
                    lr6Var.a(e3, "Unable to call %s on %s.", "notifyFailedToResumeSession", hmf.class.getSimpleName());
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
