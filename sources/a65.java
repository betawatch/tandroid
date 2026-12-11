// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.HashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class a65 {
    public it4 a;
    public HashMap b;
    public HashMap c;

    public final z55 a(fj4 fj4Var) {
        yid fvfVar;
        it4 it4Var = this.a;
        ar6 ar6Var = (ar6) fj4Var.b;
        it4Var.getClass();
        try {
            f5f.i(ar6Var, "MarkerOptions must not be null.");
            pje pjeVar = (pje) it4Var.b;
            Parcel R = pjeVar.R();
            iud.b(R, ar6Var);
            Parcel Q = pjeVar.Q(R, 11);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i = mvf.b;
            if (readStrongBinder == null) {
                fvfVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                fvfVar = queryLocalInterface instanceof yid ? (yid) queryLocalInterface : new fvf(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
            }
            Q.recycle();
            zq6 zq6Var = fvfVar != null ? new zq6(fvfVar) : null;
            z55 z55Var = new z55(zq6Var);
            this.b.put(zq6Var, z55Var);
            return z55Var;
        } catch (RemoteException e) {
            t8d.j(e);
            return null;
        }
    }

    public final void b(ep5 ep5Var) {
        it4 it4Var = this.a;
        el0 el0Var = ((x55) ep5Var).a;
        it4Var.getClass();
        try {
            f5f.i(el0Var, "CameraUpdate must not be null.");
            pje pjeVar = (pje) it4Var.b;
            mq5 mq5Var = el0Var.a;
            Parcel R = pjeVar.R();
            iud.c(R, mq5Var);
            pjeVar.V(R, 5);
        } catch (RemoteException e) {
            t8d.j(e);
        }
    }

    public final void c(ep5 ep5Var) {
        it4 it4Var = this.a;
        el0 el0Var = ((x55) ep5Var).a;
        it4Var.getClass();
        try {
            f5f.i(el0Var, "CameraUpdate must not be null.");
            pje pjeVar = (pje) it4Var.b;
            mq5 mq5Var = el0Var.a;
            Parcel R = pjeVar.R();
            iud.c(R, mq5Var);
            R.writeInt(500);
            iud.c(R, null);
            pjeVar.V(R, 7);
        } catch (RemoteException e) {
            t8d.j(e);
        }
    }

    public final p05 d() {
        it4 it4Var = this.a;
        it4Var.getClass();
        try {
            pje pjeVar = (pje) it4Var.b;
            Parcel Q = pjeVar.Q(pjeVar.R(), 1);
            Parcelable.Creator<CameraPosition> creator = CameraPosition.CREATOR;
            int i = iud.a;
            CameraPosition createFromParcel = Q.readInt() == 0 ? null : creator.createFromParcel(Q);
            Q.recycle();
            LatLng latLng = createFromParcel.a;
            return new p05(new mp5(latLng.a, latLng.b), createFromParcel.b);
        } catch (RemoteException e) {
            t8d.j(e);
            return null;
        }
    }

    public final float e() {
        it4 it4Var = this.a;
        it4Var.getClass();
        try {
            pje pjeVar = (pje) it4Var.b;
            Parcel Q = pjeVar.Q(pjeVar.R(), 2);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            t8d.j(e);
            return 0.0f;
        }
    }

    public final float f() {
        it4 it4Var = this.a;
        it4Var.getClass();
        try {
            pje pjeVar = (pje) it4Var.b;
            Parcel Q = pjeVar.Q(pjeVar.R(), 3);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            t8d.j(e);
            return 0.0f;
        }
    }

    public final av4 g() {
        xtd xtdVar;
        it4 it4Var = this.a;
        it4Var.getClass();
        try {
            tf8 tf8Var = (tf8) it4Var.c;
            if (tf8Var == null) {
                pje pjeVar = (pje) it4Var.b;
                Parcel Q = pjeVar.Q(pjeVar.R(), 25);
                IBinder readStrongBinder = Q.readStrongBinder();
                if (readStrongBinder == null) {
                    xtdVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    xtdVar = queryLocalInterface instanceof xtd ? (xtd) queryLocalInterface : new xtd(readStrongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", (byte) 6);
                }
                Q.recycle();
                tf8Var = new tf8(xtdVar, (byte) 28);
                it4Var.c = tf8Var;
            }
            av4 av4Var = new av4();
            av4Var.a = tf8Var;
            return av4Var;
        } catch (RemoteException e) {
            t8d.j(e);
            return null;
        }
    }

    public final void h(ep5 ep5Var) {
        it4 it4Var = this.a;
        el0 el0Var = ((x55) ep5Var).a;
        it4Var.getClass();
        try {
            f5f.i(el0Var, "CameraUpdate must not be null.");
            pje pjeVar = (pje) it4Var.b;
            mq5 mq5Var = el0Var.a;
            Parcel R = pjeVar.R();
            iud.c(R, mq5Var);
            pjeVar.V(R, 4);
        } catch (RemoteException e) {
            t8d.j(e);
        }
    }

    public final void i(ip5 ip5Var) {
        it4 it4Var = this.a;
        hq6 hq6Var = ip5Var == null ? null : ((b65) ip5Var).a;
        it4Var.getClass();
        try {
            pje pjeVar = (pje) it4Var.b;
            Parcel R = pjeVar.R();
            iud.b(R, hq6Var);
            Parcel Q = pjeVar.Q(R, 91);
            Q.readInt();
            Q.recycle();
        } catch (RemoteException e) {
            t8d.j(e);
        }
    }

    public final void j(int i) {
        it4 it4Var = this.a;
        if (i == 0) {
            it4Var.S(1);
        } else if (i == 1) {
            it4Var.S(2);
        } else {
            if (i != 2) {
                return;
            }
            it4Var.S(4);
        }
    }

    public final void k(boolean z) {
        it4 it4Var = this.a;
        it4Var.getClass();
        try {
            pje pjeVar = (pje) it4Var.b;
            Parcel R = pjeVar.R();
            int i = iud.a;
            R.writeInt(z ? 1 : 0);
            pjeVar.V(R, 22);
        } catch (RemoteException e) {
            t8d.j(e);
        }
    }

    public final void l(np5 np5Var) {
        it4 it4Var = this.a;
        c35 c35Var = new c35((Object) np5Var, (byte) 7);
        it4Var.getClass();
        try {
            pje pjeVar = (pje) it4Var.b;
            hid hidVar = new hid(c35Var, 0);
            Parcel R = pjeVar.R();
            iud.c(R, hidVar);
            pjeVar.V(R, 96);
        } catch (RemoteException e) {
            t8d.j(e);
        }
    }

    public final void m(p32 p32Var) {
        it4 it4Var = this.a;
        c35 c35Var = new c35(this, p32Var);
        it4Var.getClass();
        try {
            pje pjeVar = (pje) it4Var.b;
            hid hidVar = new hid(c35Var);
            Parcel R = pjeVar.R();
            iud.c(R, hidVar);
            pjeVar.V(R, 30);
        } catch (RemoteException e) {
            t8d.j(e);
        }
    }

    public final void n(int i, int i2, int i3, int i4) {
        it4 it4Var = this.a;
        it4Var.getClass();
        try {
            pje pjeVar = (pje) it4Var.b;
            Parcel R = pjeVar.R();
            R.writeInt(i);
            R.writeInt(i2);
            R.writeInt(i3);
            R.writeInt(i4);
            pjeVar.V(R, 39);
        } catch (RemoteException e) {
            t8d.j(e);
        }
    }
}
