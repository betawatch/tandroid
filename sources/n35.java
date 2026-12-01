// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.HashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class n35 {
    public ap4 a;
    public HashMap b;
    public HashMap c;

    public final m35 a(mi4 mi4Var) {
        tfd yrfVar;
        ap4 ap4Var = this.a;
        ko6 ko6Var = (ko6) mi4Var.b;
        ap4Var.getClass();
        try {
            w1f.i(ko6Var, "MarkerOptions must not be null.");
            kge kgeVar = (kge) ap4Var.b;
            Parcel R = kgeVar.R();
            brd.b(R, ko6Var);
            Parcel Q = kgeVar.Q(R, 11);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i = fsf.b;
            if (readStrongBinder == null) {
                yrfVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                yrfVar = queryLocalInterface instanceof tfd ? (tfd) queryLocalInterface : new yrf(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
            }
            Q.recycle();
            jo6 jo6Var = yrfVar != null ? new jo6(yrfVar) : null;
            m35 m35Var = new m35(jo6Var);
            this.b.put(jo6Var, m35Var);
            return m35Var;
        } catch (RemoteException e) {
            s5d.k(e);
            return null;
        }
    }

    public final void b(tm5 tm5Var) {
        ap4 ap4Var = this.a;
        m25 m25Var = ((k35) tm5Var).a;
        ap4Var.getClass();
        try {
            w1f.i(m25Var, "CameraUpdate must not be null.");
            kge kgeVar = (kge) ap4Var.b;
            bo5 bo5Var = (bo5) m25Var.a;
            Parcel R = kgeVar.R();
            brd.c(R, bo5Var);
            kgeVar.V(R, 5);
        } catch (RemoteException e) {
            s5d.k(e);
        }
    }

    public final void c(tm5 tm5Var) {
        ap4 ap4Var = this.a;
        m25 m25Var = ((k35) tm5Var).a;
        ap4Var.getClass();
        try {
            w1f.i(m25Var, "CameraUpdate must not be null.");
            kge kgeVar = (kge) ap4Var.b;
            bo5 bo5Var = (bo5) m25Var.a;
            Parcel R = kgeVar.R();
            brd.c(R, bo5Var);
            R.writeInt(500);
            brd.c(R, null);
            kgeVar.V(R, 7);
        } catch (RemoteException e) {
            s5d.k(e);
        }
    }

    public final m16 d() {
        ap4 ap4Var = this.a;
        ap4Var.getClass();
        try {
            kge kgeVar = (kge) ap4Var.b;
            Parcel Q = kgeVar.Q(kgeVar.R(), 1);
            Parcelable.Creator<CameraPosition> creator = CameraPosition.CREATOR;
            int i = brd.a;
            CameraPosition createFromParcel = Q.readInt() == 0 ? null : creator.createFromParcel(Q);
            Q.recycle();
            LatLng latLng = createFromParcel.a;
            return new m16(new bn5(latLng.a, latLng.b), createFromParcel.b, (byte) 2);
        } catch (RemoteException e) {
            s5d.k(e);
            return null;
        }
    }

    public final float e() {
        ap4 ap4Var = this.a;
        ap4Var.getClass();
        try {
            kge kgeVar = (kge) ap4Var.b;
            Parcel Q = kgeVar.Q(kgeVar.R(), 2);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            s5d.k(e);
            return 0.0f;
        }
    }

    public final float f() {
        ap4 ap4Var = this.a;
        ap4Var.getClass();
        try {
            kge kgeVar = (kge) ap4Var.b;
            Parcel Q = kgeVar.Q(kgeVar.R(), 3);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            s5d.k(e);
            return 0.0f;
        }
    }

    public final fo3 g() {
        qqd qqdVar;
        ap4 ap4Var = this.a;
        ap4Var.getClass();
        try {
            ac9 ac9Var = (ac9) ap4Var.c;
            if (ac9Var == null) {
                kge kgeVar = (kge) ap4Var.b;
                Parcel Q = kgeVar.Q(kgeVar.R(), 25);
                IBinder readStrongBinder = Q.readStrongBinder();
                if (readStrongBinder == null) {
                    qqdVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    qqdVar = queryLocalInterface instanceof qqd ? (qqd) queryLocalInterface : new qqd(readStrongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", (byte) 6);
                }
                Q.recycle();
                ac9Var = new ac9((Object) qqdVar, (byte) 19);
                ap4Var.c = ac9Var;
            }
            fo3 fo3Var = new fo3((byte) 9, false);
            fo3Var.b = ac9Var;
            return fo3Var;
        } catch (RemoteException e) {
            s5d.k(e);
            return null;
        }
    }

    public final void h(tm5 tm5Var) {
        ap4 ap4Var = this.a;
        m25 m25Var = ((k35) tm5Var).a;
        ap4Var.getClass();
        try {
            w1f.i(m25Var, "CameraUpdate must not be null.");
            kge kgeVar = (kge) ap4Var.b;
            bo5 bo5Var = (bo5) m25Var.a;
            Parcel R = kgeVar.R();
            brd.c(R, bo5Var);
            kgeVar.V(R, 4);
        } catch (RemoteException e) {
            s5d.k(e);
        }
    }

    public final void i(xm5 xm5Var) {
        ap4 ap4Var = this.a;
        rn6 rn6Var = xm5Var == null ? null : ((o35) xm5Var).a;
        ap4Var.getClass();
        try {
            kge kgeVar = (kge) ap4Var.b;
            Parcel R = kgeVar.R();
            brd.b(R, rn6Var);
            Parcel Q = kgeVar.Q(R, 91);
            Q.readInt();
            Q.recycle();
        } catch (RemoteException e) {
            s5d.k(e);
        }
    }

    public final void j(int i) {
        ap4 ap4Var = this.a;
        if (i == 0) {
            ap4Var.e0(1);
        } else if (i == 1) {
            ap4Var.e0(2);
        } else {
            if (i != 2) {
                return;
            }
            ap4Var.e0(4);
        }
    }

    public final void k(boolean z) {
        ap4 ap4Var = this.a;
        ap4Var.getClass();
        try {
            kge kgeVar = (kge) ap4Var.b;
            Parcel R = kgeVar.R();
            int i = brd.a;
            R.writeInt(z ? 1 : 0);
            kgeVar.V(R, 22);
        } catch (RemoteException e) {
            s5d.k(e);
        }
    }

    public final void l(cn5 cn5Var) {
        ap4 ap4Var = this.a;
        u25 u25Var = new u25((Object) cn5Var, (byte) 6);
        ap4Var.getClass();
        try {
            kge kgeVar = (kge) ap4Var.b;
            cfd cfdVar = new cfd(u25Var, 0);
            Parcel R = kgeVar.R();
            brd.c(R, cfdVar);
            kgeVar.V(R, 96);
        } catch (RemoteException e) {
            s5d.k(e);
        }
    }

    public final void m(x22 x22Var) {
        ap4 ap4Var = this.a;
        u25 u25Var = new u25(this, x22Var);
        ap4Var.getClass();
        try {
            kge kgeVar = (kge) ap4Var.b;
            cfd cfdVar = new cfd(u25Var);
            Parcel R = kgeVar.R();
            brd.c(R, cfdVar);
            kgeVar.V(R, 30);
        } catch (RemoteException e) {
            s5d.k(e);
        }
    }

    public final void n(int i, int i2, int i3, int i4) {
        ap4 ap4Var = this.a;
        ap4Var.getClass();
        try {
            kge kgeVar = (kge) ap4Var.b;
            Parcel R = kgeVar.R();
            R.writeInt(i);
            R.writeInt(i2);
            R.writeInt(i3);
            R.writeInt(i4);
            kgeVar.V(R, 39);
        } catch (RemoteException e) {
            s5d.k(e);
        }
    }
}
