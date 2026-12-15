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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class af1 extends bia {
    public static final cl6 m = new cl6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final aod e;
    public final ze1 f;
    public final ksd g;
    public final cwf h;
    public uud i;
    public vi9 j;
    public CastDevice k;
    public cjd l;

    public af1(Context context, String str, String str2, ze1 ze1Var, ksd ksdVar, cwf cwfVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = ze1Var;
        this.g = ksdVar;
        this.h = cwfVar;
        kr5 f = f();
        mld mldVar = new mld(this);
        cl6 cl6Var = omd.a;
        aod aodVar = null;
        if (f != null) {
            try {
                aodVar = omd.b(context).Z(ze1Var, f, mldVar);
            } catch (RemoteException | pn7 e) {
                omd.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", jnd.class.getSimpleName());
            }
        }
        this.e = aodVar;
    }

    public static void g(af1 af1Var, int i) {
        cwf cwfVar = af1Var.h;
        if (cwfVar.q) {
            cwfVar.q = false;
            vi9 vi9Var = cwfVar.n;
            if (vi9Var != null) {
                uqf uqfVar = cwfVar.m;
                l7f.e("Must be called from the main thread.");
                if (uqfVar != null) {
                    vi9Var.i.remove(uqfVar);
                }
            }
            cwfVar.c.T(null);
            mo2 mo2Var = cwfVar.h;
            if (mo2Var != null) {
                mo2Var.K();
                mo2Var.f = null;
            }
            mo2 mo2Var2 = cwfVar.i;
            if (mo2Var2 != null) {
                mo2Var2.K();
                mo2Var2.f = null;
            }
            w37 w37Var = cwfVar.p;
            if (w37Var != null) {
                w37Var.l0(null, null);
                cwfVar.p.n0(new MediaMetadataCompat(new Bundle()));
                cwfVar.j(0, null);
            }
            w37 w37Var2 = cwfVar.p;
            if (w37Var2 != null) {
                w37Var2.j0(false);
                j37 j37Var = (j37) cwfVar.p.b;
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
                cwfVar.p = null;
            }
            cwfVar.n = null;
            cwfVar.o = null;
            cwfVar.h();
            if (i == 0) {
                cwfVar.i();
            }
        }
        uud uudVar = af1Var.i;
        if (uudVar != null) {
            aub b = bub.b();
            b.a = am5.e;
            b.d = (char) 8403;
            uudVar.e(1, b.a());
            uudVar.h();
            pe6 pe6Var = w64.j0(uudVar.g, uudVar.l, "castDeviceControllerListenerKey").b;
            l7f.i(pe6Var, "Key must not be null");
            uudVar.c(pe6Var, 8415);
            af1Var.i = null;
        }
        af1Var.k = null;
        vi9 vi9Var2 = af1Var.j;
        if (vi9Var2 != null) {
            vi9Var2.v(null);
            af1Var.j = null;
        }
    }

    public static void h(af1 af1Var, String str, Task task) {
        cl6 cl6Var = m;
        aod aodVar = af1Var.e;
        if (aodVar == null) {
            return;
        }
        byte b = 0;
        try {
            if (!task.isSuccessful()) {
                Exception exception = task.getException();
                if (!(exception instanceof bp)) {
                    pnd pndVar = (pnd) aodVar;
                    Parcel R = pndVar.R();
                    R.writeInt(2476);
                    pndVar.V(R, 5);
                    return;
                }
                int statusCode = ((bp) exception).getStatusCode();
                pnd pndVar2 = (pnd) aodVar;
                Parcel R2 = pndVar2.R();
                R2.writeInt(statusCode);
                pndVar2.V(R2, 5);
                return;
            }
            apf apfVar = (apf) task.getResult();
            Status status = apfVar.a;
            if (!status.b()) {
                cl6Var.b("%s() -> failure result", str);
                int i = status.a;
                pnd pndVar3 = (pnd) aodVar;
                Parcel R3 = pndVar3.R();
                R3.writeInt(i);
                pndVar3.V(R3, 5);
                return;
            }
            cl6Var.b("%s() -> success result", str);
            vi9 vi9Var = new vi9(new uod());
            af1Var.j = vi9Var;
            vi9Var.v(af1Var.i);
            af1Var.j.p(new uqf(af1Var, b));
            af1Var.j.u();
            cwf cwfVar = af1Var.h;
            vi9 vi9Var2 = af1Var.j;
            l7f.e("Must be called from the main thread.");
            cwfVar.a(vi9Var2, af1Var.k);
            vs vsVar = apfVar.b;
            l7f.h(vsVar);
            String str2 = apfVar.c;
            String str3 = apfVar.d;
            l7f.h(str3);
            boolean z = apfVar.e;
            pnd pndVar4 = (pnd) aodVar;
            Parcel R4 = pndVar4.R();
            cwd.c(R4, vsVar);
            R4.writeString(str2);
            R4.writeString(str3);
            R4.writeInt(z ? 1 : 0);
            pndVar4.V(R4, 4);
        } catch (RemoteException e) {
            cl6Var.a(e, "Unable to call %s on %s.", "methods", aod.class.getSimpleName());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(Bundle bundle) {
        boolean z;
        cqd cqdVar = this.a;
        cl6 cl6Var = bia.b;
        CastDevice b = CastDevice.b(bundle);
        this.k = b;
        if (b != null) {
            uud uudVar = this.i;
            if (uudVar != null) {
                aub b2 = bub.b();
                b2.a = am5.e;
                b2.d = (char) 8403;
                uudVar.e(1, b2.a());
                uudVar.h();
                pe6 pe6Var = w64.j0(uudVar.g, uudVar.l, "castDeviceControllerListenerKey").b;
                l7f.i(pe6Var, "Key must not be null");
                uudVar.c(pe6Var, 8415);
                this.i = null;
            }
            m.b("Acquiring a connection to Google Play Services for %s", this.k);
            CastDevice castDevice = this.k;
            l7f.h(castDevice);
            Bundle bundle2 = new Bundle();
            ze1 ze1Var = this.f;
            xe1 xe1Var = ze1Var == null ? null : ze1Var.f;
            yw7 yw7Var = xe1Var != null ? xe1Var.d : null;
            boolean z2 = xe1Var != null && xe1Var.e;
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_FRAMEWORK_NOTIFICATION_ENABLED", yw7Var != null);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_REMOTE_CONTROL_NOTIFICATION_ENABLED", z2);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_ALWAYS_FOLLOW_SESSION_ENABLED", this.g.f);
            w37 w37Var = new w37(castDevice, new mxf(this));
            w37Var.d = bundle2;
            ue1 ue1Var = new ue1(w37Var);
            Context context = this.c;
            int i = ve1.a;
            uud uudVar2 = new uud(context, ue1Var);
            uudVar2.F.add(new eld(this));
            this.i = uudVar2;
            re6 j0 = w64.j0(uudVar2.g, uudVar2.l, "castDeviceControllerListenerKey");
            gi9 gi9Var = new gi9();
            gi9Var.e = true;
            a09 a09Var = new a09(uudVar2, (byte) 28);
            aff affVar = aff.f;
            gi9Var.c = j0;
            gi9Var.a = a09Var;
            gi9Var.b = affVar;
            gi9Var.d = new yb4[]{fud.a};
            gi9Var.f = (short) 8428;
            uudVar2.b(gi9Var.a());
            return;
        }
        l7f.e("Must be called from the main thread.");
        if (cqdVar != null) {
            try {
                ppd ppdVar = (ppd) cqdVar;
                Parcel T = ppdVar.T(ppdVar.R(), 9);
                int i2 = cwd.a;
                z = T.readInt() != 0;
                T.recycle();
            } catch (RemoteException e) {
                cl6Var.a(e, "Unable to call %s on %s.", "isResuming", cqd.class.getSimpleName());
            }
            if (z) {
                if (cqdVar != null) {
                    try {
                        ppd ppdVar2 = (ppd) cqdVar;
                        Parcel R = ppdVar2.R();
                        R.writeInt(2151);
                        ppdVar2.V(R, 12);
                        return;
                    } catch (RemoteException e2) {
                        cl6Var.a(e2, "Unable to call %s on %s.", "notifyFailedToStartSession", cqd.class.getSimpleName());
                        return;
                    }
                }
                return;
            }
            if (cqdVar != null) {
                try {
                    ppd ppdVar3 = (ppd) cqdVar;
                    Parcel R2 = ppdVar3.R();
                    R2.writeInt(2153);
                    ppdVar3.V(R2, 15);
                    return;
                } catch (RemoteException e3) {
                    cl6Var.a(e3, "Unable to call %s on %s.", "notifyFailedToResumeSession", cqd.class.getSimpleName());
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
