// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.HashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class p25 {
    public do4 a;
    public HashMap b;
    public HashMap c;

    public final o25 a(tk3 tk3Var) {
        kdd qpfVar;
        do4 do4Var = this.a;
        dn6 dn6Var = (dn6) tk3Var.b;
        do4Var.getClass();
        try {
            hze.i(dn6Var, "MarkerOptions must not be null.");
            bee beeVar = (bee) do4Var.b;
            Parcel R = beeVar.R();
            sod.b(R, dn6Var);
            Parcel Q = beeVar.Q(R, 11);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i = xpf.b;
            if (readStrongBinder == null) {
                qpfVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                qpfVar = queryLocalInterface instanceof kdd ? (kdd) queryLocalInterface : new qpf(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
            }
            Q.recycle();
            cn6 cn6Var = qpfVar != null ? new cn6(qpfVar) : null;
            o25 o25Var = new o25(cn6Var);
            this.b.put(cn6Var, o25Var);
            return o25Var;
        } catch (RemoteException e) {
            w3d.k(e);
            return null;
        }
    }

    public final void b(ml5 ml5Var) {
        do4 do4Var = this.a;
        p15 p15Var = ((m25) ml5Var).a;
        do4Var.getClass();
        try {
            hze.i(p15Var, "CameraUpdate must not be null.");
            bee beeVar = (bee) do4Var.b;
            um5 um5Var = (um5) p15Var.a;
            Parcel R = beeVar.R();
            sod.c(R, um5Var);
            beeVar.V(R, 5);
        } catch (RemoteException e) {
            w3d.k(e);
        }
    }

    public final void c(ml5 ml5Var) {
        do4 do4Var = this.a;
        p15 p15Var = ((m25) ml5Var).a;
        do4Var.getClass();
        try {
            hze.i(p15Var, "CameraUpdate must not be null.");
            bee beeVar = (bee) do4Var.b;
            um5 um5Var = (um5) p15Var.a;
            Parcel R = beeVar.R();
            sod.c(R, um5Var);
            R.writeInt(500);
            sod.c(R, null);
            beeVar.V(R, 7);
        } catch (RemoteException e) {
            w3d.k(e);
        }
    }

    public final g06 d() {
        do4 do4Var = this.a;
        do4Var.getClass();
        try {
            bee beeVar = (bee) do4Var.b;
            Parcel Q = beeVar.Q(beeVar.R(), 1);
            Parcelable.Creator<CameraPosition> creator = CameraPosition.CREATOR;
            int i = sod.a;
            CameraPosition createFromParcel = Q.readInt() == 0 ? null : creator.createFromParcel(Q);
            Q.recycle();
            LatLng latLng = createFromParcel.a;
            return new g06(new ul5(latLng.a, latLng.b), createFromParcel.b, (byte) 2);
        } catch (RemoteException e) {
            w3d.k(e);
            return null;
        }
    }

    public final float e() {
        do4 do4Var = this.a;
        do4Var.getClass();
        try {
            bee beeVar = (bee) do4Var.b;
            Parcel Q = beeVar.Q(beeVar.R(), 2);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            w3d.k(e);
            return 0.0f;
        }
    }

    public final float f() {
        do4 do4Var = this.a;
        do4Var.getClass();
        try {
            bee beeVar = (bee) do4Var.b;
            Parcel Q = beeVar.Q(beeVar.R(), 3);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            w3d.k(e);
            return 0.0f;
        }
    }

    public final a54 g() {
        hod hodVar;
        do4 do4Var = this.a;
        do4Var.getClass();
        try {
            ha9 ha9Var = (ha9) do4Var.c;
            if (ha9Var == null) {
                bee beeVar = (bee) do4Var.b;
                Parcel Q = beeVar.Q(beeVar.R(), 25);
                IBinder readStrongBinder = Q.readStrongBinder();
                if (readStrongBinder == null) {
                    hodVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    hodVar = queryLocalInterface instanceof hod ? (hod) queryLocalInterface : new hod(readStrongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", (byte) 6);
                }
                Q.recycle();
                ha9Var = new ha9((Object) hodVar, (byte) 18);
                do4Var.c = ha9Var;
            }
            a54 a54Var = new a54((byte) 8, false);
            a54Var.b = ha9Var;
            return a54Var;
        } catch (RemoteException e) {
            w3d.k(e);
            return null;
        }
    }

    public final void h(ml5 ml5Var) {
        do4 do4Var = this.a;
        p15 p15Var = ((m25) ml5Var).a;
        do4Var.getClass();
        try {
            hze.i(p15Var, "CameraUpdate must not be null.");
            bee beeVar = (bee) do4Var.b;
            um5 um5Var = (um5) p15Var.a;
            Parcel R = beeVar.R();
            sod.c(R, um5Var);
            beeVar.V(R, 4);
        } catch (RemoteException e) {
            w3d.k(e);
        }
    }

    public final void i(ql5 ql5Var) {
        do4 do4Var = this.a;
        km6 km6Var = ql5Var == null ? null : ((q25) ql5Var).a;
        do4Var.getClass();
        try {
            bee beeVar = (bee) do4Var.b;
            Parcel R = beeVar.R();
            sod.b(R, km6Var);
            Parcel Q = beeVar.Q(R, 91);
            Q.readInt();
            Q.recycle();
        } catch (RemoteException e) {
            w3d.k(e);
        }
    }

    public final void j(int i) {
        do4 do4Var = this.a;
        if (i == 0) {
            do4Var.e0(1);
        } else if (i == 1) {
            do4Var.e0(2);
        } else {
            if (i != 2) {
                return;
            }
            do4Var.e0(4);
        }
    }

    public final void k(boolean z) {
        do4 do4Var = this.a;
        do4Var.getClass();
        try {
            bee beeVar = (bee) do4Var.b;
            Parcel R = beeVar.R();
            int i = sod.a;
            R.writeInt(z ? 1 : 0);
            beeVar.V(R, 22);
        } catch (RemoteException e) {
            w3d.k(e);
        }
    }

    public final void l(vl5 vl5Var) {
        do4 do4Var = this.a;
        ux4 ux4Var = new ux4((Object) vl5Var, (byte) 9);
        do4Var.getClass();
        try {
            bee beeVar = (bee) do4Var.b;
            tcd tcdVar = new tcd(ux4Var, 0);
            Parcel R = beeVar.R();
            sod.c(R, tcdVar);
            beeVar.V(R, 96);
        } catch (RemoteException e) {
            w3d.k(e);
        }
    }

    public final void m(d32 d32Var) {
        do4 do4Var = this.a;
        ux4 ux4Var = new ux4(this, d32Var);
        do4Var.getClass();
        try {
            bee beeVar = (bee) do4Var.b;
            tcd tcdVar = new tcd(ux4Var);
            Parcel R = beeVar.R();
            sod.c(R, tcdVar);
            beeVar.V(R, 30);
        } catch (RemoteException e) {
            w3d.k(e);
        }
    }

    public final void n(int i, int i2, int i3, int i4) {
        do4 do4Var = this.a;
        do4Var.getClass();
        try {
            bee beeVar = (bee) do4Var.b;
            Parcel R = beeVar.R();
            R.writeInt(i);
            R.writeInt(i2);
            R.writeInt(i3);
            R.writeInt(i4);
            beeVar.V(R, 39);
        } catch (RemoteException e) {
            w3d.k(e);
        }
    }
}
