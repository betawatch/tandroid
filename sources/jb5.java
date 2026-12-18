// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.HashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class jb5 {
    public lu4 a;
    public HashMap b;
    public HashMap c;

    public final ib5 a(kn4 kn4Var) {
        svd r7gVar;
        lu4 lu4Var = this.a;
        tx6 tx6Var = (tx6) kn4Var.a;
        lu4Var.getClass();
        try {
            mif.i(tx6Var, "MarkerOptions must not be null.");
            cwe cweVar = (cwe) lu4Var.b;
            Parcel R = cweVar.R();
            u6e.b(R, tx6Var);
            Parcel Q = cweVar.Q(R, 11);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i = y7g.b;
            if (readStrongBinder == null) {
                r7gVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                r7gVar = queryLocalInterface instanceof svd ? (svd) queryLocalInterface : new r7g(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
            }
            Q.recycle();
            sx6 sx6Var = r7gVar != null ? new sx6(r7gVar) : null;
            ib5 ib5Var = new ib5(sx6Var);
            this.b.put(sx6Var, ib5Var);
            return ib5Var;
        } catch (RemoteException e) {
            hpd.i(e);
            return null;
        }
    }

    public final void b(wu5 wu5Var) {
        lu4 lu4Var = this.a;
        pl0 pl0Var = ((gb5) wu5Var).a;
        lu4Var.getClass();
        try {
            mif.i(pl0Var, "CameraUpdate must not be null.");
            cwe cweVar = (cwe) lu4Var.b;
            ew5 ew5Var = pl0Var.a;
            Parcel R = cweVar.R();
            u6e.c(R, ew5Var);
            cweVar.V(R, 5);
        } catch (RemoteException e) {
            hpd.i(e);
        }
    }

    public final void c(wu5 wu5Var) {
        lu4 lu4Var = this.a;
        pl0 pl0Var = ((gb5) wu5Var).a;
        lu4Var.getClass();
        try {
            mif.i(pl0Var, "CameraUpdate must not be null.");
            cwe cweVar = (cwe) lu4Var.b;
            ew5 ew5Var = pl0Var.a;
            Parcel R = cweVar.R();
            u6e.c(R, ew5Var);
            R.writeInt(500);
            u6e.c(R, null);
            cweVar.V(R, 7);
        } catch (RemoteException e) {
            hpd.i(e);
        }
    }

    public final l55 d() {
        lu4 lu4Var = this.a;
        lu4Var.getClass();
        try {
            cwe cweVar = (cwe) lu4Var.b;
            Parcel Q = cweVar.Q(cweVar.R(), 1);
            Parcelable.Creator<CameraPosition> creator = CameraPosition.CREATOR;
            int i = u6e.a;
            CameraPosition createFromParcel = Q.readInt() == 0 ? null : creator.createFromParcel(Q);
            Q.recycle();
            LatLng latLng = createFromParcel.a;
            ev5 ev5Var = new ev5(latLng.a, latLng.b);
            float f = createFromParcel.b;
            l55 l55Var = new l55();
            l55Var.b = ev5Var;
            l55Var.a = f;
            return l55Var;
        } catch (RemoteException e) {
            hpd.i(e);
            return null;
        }
    }

    public final float e() {
        lu4 lu4Var = this.a;
        lu4Var.getClass();
        try {
            cwe cweVar = (cwe) lu4Var.b;
            Parcel Q = cweVar.Q(cweVar.R(), 2);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            hpd.i(e);
            return 0.0f;
        }
    }

    public final float f() {
        lu4 lu4Var = this.a;
        lu4Var.getClass();
        try {
            cwe cweVar = (cwe) lu4Var.b;
            Parcel Q = cweVar.Q(cweVar.R(), 3);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            hpd.i(e);
            return 0.0f;
        }
    }

    public final ah3 g() {
        j6e j6eVar;
        lu4 lu4Var = this.a;
        lu4Var.getClass();
        try {
            it8 it8Var = (it8) lu4Var.c;
            if (it8Var == null) {
                cwe cweVar = (cwe) lu4Var.b;
                Parcel Q = cweVar.Q(cweVar.R(), 25);
                IBinder readStrongBinder = Q.readStrongBinder();
                if (readStrongBinder == null) {
                    j6eVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    j6eVar = queryLocalInterface instanceof j6e ? (j6e) queryLocalInterface : new j6e(readStrongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", (byte) 6);
                }
                Q.recycle();
                it8Var = new it8(j6eVar, (byte) 27);
                lu4Var.c = it8Var;
            }
            ah3 ah3Var = new ah3();
            ah3Var.a = it8Var;
            return ah3Var;
        } catch (RemoteException e) {
            hpd.i(e);
            return null;
        }
    }

    public final void h(wu5 wu5Var) {
        lu4 lu4Var = this.a;
        pl0 pl0Var = ((gb5) wu5Var).a;
        lu4Var.getClass();
        try {
            mif.i(pl0Var, "CameraUpdate must not be null.");
            cwe cweVar = (cwe) lu4Var.b;
            ew5 ew5Var = pl0Var.a;
            Parcel R = cweVar.R();
            u6e.c(R, ew5Var);
            cweVar.V(R, 4);
        } catch (RemoteException e) {
            hpd.i(e);
        }
    }

    public final void i(av5 av5Var) {
        lu4 lu4Var = this.a;
        ax6 ax6Var = av5Var == null ? null : ((kb5) av5Var).a;
        lu4Var.getClass();
        try {
            cwe cweVar = (cwe) lu4Var.b;
            Parcel R = cweVar.R();
            u6e.b(R, ax6Var);
            Parcel Q = cweVar.Q(R, 91);
            Q.readInt();
            Q.recycle();
        } catch (RemoteException e) {
            hpd.i(e);
        }
    }

    public final void j(int i) {
        lu4 lu4Var = this.a;
        if (i == 0) {
            lu4Var.U(1);
        } else if (i == 1) {
            lu4Var.U(2);
        } else {
            if (i != 2) {
                return;
            }
            lu4Var.U(4);
        }
    }

    public final void k(boolean z) {
        lu4 lu4Var = this.a;
        lu4Var.getClass();
        try {
            cwe cweVar = (cwe) lu4Var.b;
            Parcel R = cweVar.R();
            int i = u6e.a;
            R.writeInt(z ? 1 : 0);
            cweVar.V(R, 22);
        } catch (RemoteException e) {
            hpd.i(e);
        }
    }

    public final void l(fv5 fv5Var) {
        lu4 lu4Var = this.a;
        qa5 qa5Var = new qa5((Object) fv5Var, (byte) 6);
        lu4Var.getClass();
        try {
            cwe cweVar = (cwe) lu4Var.b;
            cvd cvdVar = new cvd(qa5Var, 0);
            Parcel R = cweVar.R();
            u6e.c(R, cvdVar);
            cweVar.V(R, 96);
        } catch (RemoteException e) {
            hpd.i(e);
        }
    }

    public final void m(dz1 dz1Var) {
        lu4 lu4Var = this.a;
        qa5 qa5Var = new qa5(this, dz1Var);
        lu4Var.getClass();
        try {
            cwe cweVar = (cwe) lu4Var.b;
            cvd cvdVar = new cvd(qa5Var);
            Parcel R = cweVar.R();
            u6e.c(R, cvdVar);
            cweVar.V(R, 30);
        } catch (RemoteException e) {
            hpd.i(e);
        }
    }

    public final void n(int i, int i2, int i3, int i4) {
        lu4 lu4Var = this.a;
        lu4Var.getClass();
        try {
            cwe cweVar = (cwe) lu4Var.b;
            Parcel R = cweVar.R();
            R.writeInt(i);
            R.writeInt(i2);
            R.writeInt(i3);
            R.writeInt(i4);
            cweVar.V(R, 39);
        } catch (RemoteException e) {
            hpd.i(e);
        }
    }
}
