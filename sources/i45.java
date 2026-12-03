// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.HashMap;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class i45 {
    public up4 a;
    public HashMap b;
    public HashMap c;

    public final h45 a(gj4 gj4Var) {
        sgd ysfVar;
        up4 up4Var = this.a;
        ep6 ep6Var = (ep6) gj4Var.b;
        up4Var.getClass();
        try {
            u2f.i(ep6Var, "MarkerOptions must not be null.");
            ihe iheVar = (ihe) up4Var.b;
            Parcel R = iheVar.R();
            bsd.b(R, ep6Var);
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
            dp6 dp6Var = ysfVar != null ? new dp6(ysfVar) : null;
            h45 h45Var = new h45(dp6Var);
            this.b.put(dp6Var, h45Var);
            return h45Var;
        } catch (RemoteException e) {
            h7d.k(e);
            return null;
        }
    }

    public final void b(on5 on5Var) {
        up4 up4Var = this.a;
        vu2 vu2Var = ((f45) on5Var).a;
        up4Var.getClass();
        try {
            u2f.i(vu2Var, "CameraUpdate must not be null.");
            ihe iheVar = (ihe) up4Var.b;
            wo5 wo5Var = (wo5) vu2Var.a;
            Parcel R = iheVar.R();
            bsd.c(R, wo5Var);
            iheVar.V(R, 5);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final void c(on5 on5Var) {
        up4 up4Var = this.a;
        vu2 vu2Var = ((f45) on5Var).a;
        up4Var.getClass();
        try {
            u2f.i(vu2Var, "CameraUpdate must not be null.");
            ihe iheVar = (ihe) up4Var.b;
            wo5 wo5Var = (wo5) vu2Var.a;
            Parcel R = iheVar.R();
            bsd.c(R, wo5Var);
            R.writeInt(500);
            bsd.c(R, null);
            iheVar.V(R, 7);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final h26 d() {
        up4 up4Var = this.a;
        up4Var.getClass();
        try {
            ihe iheVar = (ihe) up4Var.b;
            Parcel Q = iheVar.Q(iheVar.R(), 1);
            Parcelable.Creator<CameraPosition> creator = CameraPosition.CREATOR;
            int i = bsd.a;
            CameraPosition createFromParcel = Q.readInt() == 0 ? null : creator.createFromParcel(Q);
            Q.recycle();
            LatLng latLng = createFromParcel.a;
            return new h26(new wn5(latLng.a, latLng.b), createFromParcel.b, (byte) 2);
        } catch (RemoteException e) {
            h7d.k(e);
            return null;
        }
    }

    public final float e() {
        up4 up4Var = this.a;
        up4Var.getClass();
        try {
            ihe iheVar = (ihe) up4Var.b;
            Parcel Q = iheVar.Q(iheVar.R(), 2);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            h7d.k(e);
            return 0.0f;
        }
    }

    public final float f() {
        up4 up4Var = this.a;
        up4Var.getClass();
        try {
            ihe iheVar = (ihe) up4Var.b;
            Parcel Q = iheVar.Q(iheVar.R(), 3);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            h7d.k(e);
            return 0.0f;
        }
    }

    public final ap3 g() {
        qrd qrdVar;
        up4 up4Var = this.a;
        up4Var.getClass();
        try {
            gw8 gw8Var = (gw8) up4Var.c;
            if (gw8Var == null) {
                ihe iheVar = (ihe) up4Var.b;
                Parcel Q = iheVar.Q(iheVar.R(), 25);
                IBinder readStrongBinder = Q.readStrongBinder();
                if (readStrongBinder == null) {
                    qrdVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    qrdVar = queryLocalInterface instanceof qrd ? (qrd) queryLocalInterface : new qrd(readStrongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", (byte) 6);
                }
                Q.recycle();
                gw8Var = new gw8((Object) qrdVar, (byte) 21);
                up4Var.c = gw8Var;
            }
            ap3 ap3Var = new ap3((byte) 8, false);
            ap3Var.b = gw8Var;
            return ap3Var;
        } catch (RemoteException e) {
            h7d.k(e);
            return null;
        }
    }

    public final void h(on5 on5Var) {
        up4 up4Var = this.a;
        vu2 vu2Var = ((f45) on5Var).a;
        up4Var.getClass();
        try {
            u2f.i(vu2Var, "CameraUpdate must not be null.");
            ihe iheVar = (ihe) up4Var.b;
            wo5 wo5Var = (wo5) vu2Var.a;
            Parcel R = iheVar.R();
            bsd.c(R, wo5Var);
            iheVar.V(R, 4);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final void i(sn5 sn5Var) {
        up4 up4Var = this.a;
        lo6 lo6Var = sn5Var == null ? null : ((j45) sn5Var).a;
        up4Var.getClass();
        try {
            ihe iheVar = (ihe) up4Var.b;
            Parcel R = iheVar.R();
            bsd.b(R, lo6Var);
            Parcel Q = iheVar.Q(R, 91);
            Q.readInt();
            Q.recycle();
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final void j(int i) {
        up4 up4Var = this.a;
        if (i == 0) {
            up4Var.e0(1);
        } else if (i == 1) {
            up4Var.e0(2);
        } else {
            if (i != 2) {
                return;
            }
            up4Var.e0(4);
        }
    }

    public final void k(boolean z) {
        up4 up4Var = this.a;
        up4Var.getClass();
        try {
            ihe iheVar = (ihe) up4Var.b;
            Parcel R = iheVar.R();
            int i = bsd.a;
            R.writeInt(z ? 1 : 0);
            iheVar.V(R, 22);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final void l(xn5 xn5Var) {
        up4 up4Var = this.a;
        p35 p35Var = new p35((Object) xn5Var, (byte) 6);
        up4Var.getClass();
        try {
            ihe iheVar = (ihe) up4Var.b;
            bgd bgdVar = new bgd(p35Var, 0);
            Parcel R = iheVar.R();
            bsd.c(R, bgdVar);
            iheVar.V(R, 96);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final void m(l32 l32Var) {
        up4 up4Var = this.a;
        p35 p35Var = new p35(this, l32Var);
        up4Var.getClass();
        try {
            ihe iheVar = (ihe) up4Var.b;
            bgd bgdVar = new bgd(p35Var);
            Parcel R = iheVar.R();
            bsd.c(R, bgdVar);
            iheVar.V(R, 30);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final void n(int i, int i2, int i3, int i4) {
        up4 up4Var = this.a;
        up4Var.getClass();
        try {
            ihe iheVar = (ihe) up4Var.b;
            Parcel R = iheVar.R();
            R.writeInt(i);
            R.writeInt(i2);
            R.writeInt(i3);
            R.writeInt(i4);
            iheVar.V(R, 39);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }
}
