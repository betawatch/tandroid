// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.HashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class g45 {
    public sp4 a;
    public HashMap b;
    public HashMap c;

    public final f45 a(fj4 fj4Var) {
        sgd ysfVar;
        sp4 sp4Var = this.a;
        cp6 cp6Var = (cp6) fj4Var.b;
        sp4Var.getClass();
        try {
            u2f.i(cp6Var, "MarkerOptions must not be null.");
            ihe iheVar = (ihe) sp4Var.b;
            Parcel R = iheVar.R();
            bsd.b(R, cp6Var);
            Parcel Q = iheVar.Q(R, 11);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i = ftf.b;
            if (readStrongBinder == null) {
                ysfVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                ysfVar = queryLocalInterface instanceof sgd ? (sgd) queryLocalInterface : new ysf(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
            }
            Q.recycle();
            bp6 bp6Var = ysfVar != null ? new bp6(ysfVar) : null;
            f45 f45Var = new f45(bp6Var);
            this.b.put(bp6Var, f45Var);
            return f45Var;
        } catch (RemoteException e) {
            g7d.k(e);
            return null;
        }
    }

    public final void b(mn5 mn5Var) {
        sp4 sp4Var = this.a;
        uu2 uu2Var = ((d45) mn5Var).a;
        sp4Var.getClass();
        try {
            u2f.i(uu2Var, "CameraUpdate must not be null.");
            ihe iheVar = (ihe) sp4Var.b;
            uo5 uo5Var = (uo5) uu2Var.a;
            Parcel R = iheVar.R();
            bsd.c(R, uo5Var);
            iheVar.V(R, 5);
        } catch (RemoteException e) {
            g7d.k(e);
        }
    }

    public final void c(mn5 mn5Var) {
        sp4 sp4Var = this.a;
        uu2 uu2Var = ((d45) mn5Var).a;
        sp4Var.getClass();
        try {
            u2f.i(uu2Var, "CameraUpdate must not be null.");
            ihe iheVar = (ihe) sp4Var.b;
            uo5 uo5Var = (uo5) uu2Var.a;
            Parcel R = iheVar.R();
            bsd.c(R, uo5Var);
            R.writeInt(500);
            bsd.c(R, null);
            iheVar.V(R, 7);
        } catch (RemoteException e) {
            g7d.k(e);
        }
    }

    public final f26 d() {
        sp4 sp4Var = this.a;
        sp4Var.getClass();
        try {
            ihe iheVar = (ihe) sp4Var.b;
            Parcel Q = iheVar.Q(iheVar.R(), 1);
            Parcelable.Creator<CameraPosition> creator = CameraPosition.CREATOR;
            int i = bsd.a;
            CameraPosition createFromParcel = Q.readInt() == 0 ? null : creator.createFromParcel(Q);
            Q.recycle();
            LatLng latLng = createFromParcel.a;
            return new f26(new un5(latLng.a, latLng.b), createFromParcel.b, (byte) 2);
        } catch (RemoteException e) {
            g7d.k(e);
            return null;
        }
    }

    public final float e() {
        sp4 sp4Var = this.a;
        sp4Var.getClass();
        try {
            ihe iheVar = (ihe) sp4Var.b;
            Parcel Q = iheVar.Q(iheVar.R(), 2);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            g7d.k(e);
            return 0.0f;
        }
    }

    public final float f() {
        sp4 sp4Var = this.a;
        sp4Var.getClass();
        try {
            ihe iheVar = (ihe) sp4Var.b;
            Parcel Q = iheVar.Q(iheVar.R(), 3);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            g7d.k(e);
            return 0.0f;
        }
    }

    public final zo3 g() {
        qrd qrdVar;
        sp4 sp4Var = this.a;
        sp4Var.getClass();
        try {
            fw8 fw8Var = (fw8) sp4Var.c;
            if (fw8Var == null) {
                ihe iheVar = (ihe) sp4Var.b;
                Parcel Q = iheVar.Q(iheVar.R(), 25);
                IBinder readStrongBinder = Q.readStrongBinder();
                if (readStrongBinder == null) {
                    qrdVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    qrdVar = queryLocalInterface instanceof qrd ? (qrd) queryLocalInterface : new qrd(readStrongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", (byte) 6);
                }
                Q.recycle();
                fw8Var = new fw8((Object) qrdVar, (byte) 21);
                sp4Var.c = fw8Var;
            }
            zo3 zo3Var = new zo3((byte) 8, false);
            zo3Var.b = fw8Var;
            return zo3Var;
        } catch (RemoteException e) {
            g7d.k(e);
            return null;
        }
    }

    public final void h(mn5 mn5Var) {
        sp4 sp4Var = this.a;
        uu2 uu2Var = ((d45) mn5Var).a;
        sp4Var.getClass();
        try {
            u2f.i(uu2Var, "CameraUpdate must not be null.");
            ihe iheVar = (ihe) sp4Var.b;
            uo5 uo5Var = (uo5) uu2Var.a;
            Parcel R = iheVar.R();
            bsd.c(R, uo5Var);
            iheVar.V(R, 4);
        } catch (RemoteException e) {
            g7d.k(e);
        }
    }

    public final void i(qn5 qn5Var) {
        sp4 sp4Var = this.a;
        jo6 jo6Var = qn5Var == null ? null : ((h45) qn5Var).a;
        sp4Var.getClass();
        try {
            ihe iheVar = (ihe) sp4Var.b;
            Parcel R = iheVar.R();
            bsd.b(R, jo6Var);
            Parcel Q = iheVar.Q(R, 91);
            Q.readInt();
            Q.recycle();
        } catch (RemoteException e) {
            g7d.k(e);
        }
    }

    public final void j(int i) {
        sp4 sp4Var = this.a;
        if (i == 0) {
            sp4Var.e0(1);
        } else if (i == 1) {
            sp4Var.e0(2);
        } else {
            if (i != 2) {
                return;
            }
            sp4Var.e0(4);
        }
    }

    public final void k(boolean z) {
        sp4 sp4Var = this.a;
        sp4Var.getClass();
        try {
            ihe iheVar = (ihe) sp4Var.b;
            Parcel R = iheVar.R();
            int i = bsd.a;
            R.writeInt(z ? 1 : 0);
            iheVar.V(R, 22);
        } catch (RemoteException e) {
            g7d.k(e);
        }
    }

    public final void l(vn5 vn5Var) {
        sp4 sp4Var = this.a;
        n35 n35Var = new n35((Object) vn5Var, (byte) 6);
        sp4Var.getClass();
        try {
            ihe iheVar = (ihe) sp4Var.b;
            bgd bgdVar = new bgd(n35Var, 0);
            Parcel R = iheVar.R();
            bsd.c(R, bgdVar);
            iheVar.V(R, 96);
        } catch (RemoteException e) {
            g7d.k(e);
        }
    }

    public final void m(k32 k32Var) {
        sp4 sp4Var = this.a;
        n35 n35Var = new n35(this, k32Var);
        sp4Var.getClass();
        try {
            ihe iheVar = (ihe) sp4Var.b;
            bgd bgdVar = new bgd(n35Var);
            Parcel R = iheVar.R();
            bsd.c(R, bgdVar);
            iheVar.V(R, 30);
        } catch (RemoteException e) {
            g7d.k(e);
        }
    }

    public final void n(int i, int i2, int i3, int i4) {
        sp4 sp4Var = this.a;
        sp4Var.getClass();
        try {
            ihe iheVar = (ihe) sp4Var.b;
            Parcel R = iheVar.R();
            R.writeInt(i);
            R.writeInt(i2);
            R.writeInt(i3);
            R.writeInt(i4);
            iheVar.V(R, 39);
        } catch (RemoteException e) {
            g7d.k(e);
        }
    }
}
