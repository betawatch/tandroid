// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.HashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class sc5 {
    public ct4 a;
    public HashMap b;
    public HashMap c;

    public final rc5 a(oo4 oo4Var) {
        gyd dagVar;
        ct4 ct4Var = this.a;
        dz6 dz6Var = (dz6) oo4Var.b;
        ct4Var.getClass();
        try {
            zkf.i(dz6Var, "MarkerOptions must not be null.");
            qye qyeVar = (qye) ct4Var.b;
            Parcel R = qyeVar.R();
            j9e.b(R, dz6Var);
            Parcel Q = qyeVar.Q(R, 11);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i = kag.b;
            if (readStrongBinder == null) {
                dagVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                dagVar = queryLocalInterface instanceof gyd ? (gyd) queryLocalInterface : new dag(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
            }
            Q.recycle();
            cz6 cz6Var = dagVar != null ? new cz6(dagVar) : null;
            rc5 rc5Var = new rc5(cz6Var);
            this.b.put(cz6Var, rc5Var);
            return rc5Var;
        } catch (RemoteException e) {
            uod.k(e);
            return null;
        }
    }

    public final void b(dw5 dw5Var) {
        ct4 ct4Var = this.a;
        pm0 pm0Var = ((pc5) dw5Var).a;
        ct4Var.getClass();
        try {
            zkf.i(pm0Var, "CameraUpdate must not be null.");
            qye qyeVar = (qye) ct4Var.b;
            lx5 lx5Var = pm0Var.a;
            Parcel R = qyeVar.R();
            j9e.c(R, lx5Var);
            qyeVar.V(R, 5);
        } catch (RemoteException e) {
            uod.k(e);
        }
    }

    public final void c(dw5 dw5Var) {
        ct4 ct4Var = this.a;
        pm0 pm0Var = ((pc5) dw5Var).a;
        ct4Var.getClass();
        try {
            zkf.i(pm0Var, "CameraUpdate must not be null.");
            qye qyeVar = (qye) ct4Var.b;
            lx5 lx5Var = pm0Var.a;
            Parcel R = qyeVar.R();
            j9e.c(R, lx5Var);
            R.writeInt(500);
            j9e.c(R, null);
            qyeVar.V(R, 7);
        } catch (RemoteException e) {
            uod.k(e);
        }
    }

    public final s65 d() {
        ct4 ct4Var = this.a;
        ct4Var.getClass();
        try {
            qye qyeVar = (qye) ct4Var.b;
            Parcel Q = qyeVar.Q(qyeVar.R(), 1);
            Parcelable.Creator<CameraPosition> creator = CameraPosition.CREATOR;
            int i = j9e.a;
            CameraPosition createFromParcel = Q.readInt() == 0 ? null : creator.createFromParcel(Q);
            Q.recycle();
            LatLng latLng = createFromParcel.a;
            lw5 lw5Var = new lw5(latLng.a, latLng.b);
            float f = createFromParcel.b;
            s65 s65Var = new s65();
            s65Var.b = lw5Var;
            s65Var.a = f;
            return s65Var;
        } catch (RemoteException e) {
            uod.k(e);
            return null;
        }
    }

    public final float e() {
        ct4 ct4Var = this.a;
        ct4Var.getClass();
        try {
            qye qyeVar = (qye) ct4Var.b;
            Parcel Q = qyeVar.Q(qyeVar.R(), 2);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            uod.k(e);
            return 0.0f;
        }
    }

    public final float f() {
        ct4 ct4Var = this.a;
        ct4Var.getClass();
        try {
            qye qyeVar = (qye) ct4Var.b;
            Parcel Q = qyeVar.Q(qyeVar.R(), 3);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            uod.k(e);
            return 0.0f;
        }
    }

    public final ei3 g() {
        y8e y8eVar;
        ct4 ct4Var = this.a;
        ct4Var.getClass();
        try {
            dw8 dw8Var = (dw8) ct4Var.c;
            if (dw8Var == null) {
                qye qyeVar = (qye) ct4Var.b;
                Parcel Q = qyeVar.Q(qyeVar.R(), 25);
                IBinder readStrongBinder = Q.readStrongBinder();
                if (readStrongBinder == null) {
                    y8eVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    y8eVar = queryLocalInterface instanceof y8e ? (y8e) queryLocalInterface : new y8e(readStrongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", (byte) 6);
                }
                Q.recycle();
                dw8Var = new dw8(y8eVar, (byte) 28);
                ct4Var.c = dw8Var;
            }
            ei3 ei3Var = new ei3();
            ei3Var.a = dw8Var;
            return ei3Var;
        } catch (RemoteException e) {
            uod.k(e);
            return null;
        }
    }

    public final void h(dw5 dw5Var) {
        ct4 ct4Var = this.a;
        pm0 pm0Var = ((pc5) dw5Var).a;
        ct4Var.getClass();
        try {
            zkf.i(pm0Var, "CameraUpdate must not be null.");
            qye qyeVar = (qye) ct4Var.b;
            lx5 lx5Var = pm0Var.a;
            Parcel R = qyeVar.R();
            j9e.c(R, lx5Var);
            qyeVar.V(R, 4);
        } catch (RemoteException e) {
            uod.k(e);
        }
    }

    public final void i(hw5 hw5Var) {
        ct4 ct4Var = this.a;
        ky6 ky6Var = hw5Var == null ? null : ((tc5) hw5Var).a;
        ct4Var.getClass();
        try {
            qye qyeVar = (qye) ct4Var.b;
            Parcel R = qyeVar.R();
            j9e.b(R, ky6Var);
            Parcel Q = qyeVar.Q(R, 91);
            Q.readInt();
            Q.recycle();
        } catch (RemoteException e) {
            uod.k(e);
        }
    }

    public final void j(int i) {
        ct4 ct4Var = this.a;
        if (i == 0) {
            ct4Var.l0(1);
        } else if (i == 1) {
            ct4Var.l0(2);
        } else {
            if (i != 2) {
                return;
            }
            ct4Var.l0(4);
        }
    }

    public final void k(boolean z) {
        ct4 ct4Var = this.a;
        ct4Var.getClass();
        try {
            qye qyeVar = (qye) ct4Var.b;
            Parcel R = qyeVar.R();
            int i = j9e.a;
            R.writeInt(z ? 1 : 0);
            qyeVar.V(R, 22);
        } catch (RemoteException e) {
            uod.k(e);
        }
    }

    public final void l(mw5 mw5Var) {
        ct4 ct4Var = this.a;
        g75 g75Var = new g75((Object) mw5Var, (byte) 9);
        ct4Var.getClass();
        try {
            qye qyeVar = (qye) ct4Var.b;
            qxd qxdVar = new qxd(g75Var, 0);
            Parcel R = qyeVar.R();
            j9e.c(R, qxdVar);
            qyeVar.V(R, 96);
        } catch (RemoteException e) {
            uod.k(e);
        }
    }

    public final void m(b02 b02Var) {
        ct4 ct4Var = this.a;
        g75 g75Var = new g75(this, b02Var);
        ct4Var.getClass();
        try {
            qye qyeVar = (qye) ct4Var.b;
            qxd qxdVar = new qxd(g75Var);
            Parcel R = qyeVar.R();
            j9e.c(R, qxdVar);
            qyeVar.V(R, 30);
        } catch (RemoteException e) {
            uod.k(e);
        }
    }

    public final void n(int i, int i2, int i3, int i4) {
        ct4 ct4Var = this.a;
        ct4Var.getClass();
        try {
            qye qyeVar = (qye) ct4Var.b;
            Parcel R = qyeVar.R();
            R.writeInt(i);
            R.writeInt(i2);
            R.writeInt(i3);
            R.writeInt(i4);
            qyeVar.V(R, 39);
        } catch (RemoteException e) {
            uod.k(e);
        }
    }
}
