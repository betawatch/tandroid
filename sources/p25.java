// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.HashMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class p25 {
    public wn4 a;
    public HashMap b;
    public HashMap c;

    public final o25 a(yj3 yj3Var) {
        qed wqfVar;
        wn4 wn4Var = this.a;
        mn6 mn6Var = (mn6) yj3Var.b;
        wn4Var.getClass();
        try {
            r0f.i(mn6Var, "MarkerOptions must not be null.");
            hfe hfeVar = (hfe) wn4Var.b;
            Parcel R = hfeVar.R();
            ypd.b(R, mn6Var);
            Parcel Q = hfeVar.Q(R, 11);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i = drf.b;
            if (readStrongBinder == null) {
                wqfVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                wqfVar = queryLocalInterface instanceof qed ? (qed) queryLocalInterface : new wqf(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
            }
            Q.recycle();
            ln6 ln6Var = wqfVar != null ? new ln6(wqfVar) : null;
            o25 o25Var = new o25(ln6Var);
            this.b.put(ln6Var, o25Var);
            return o25Var;
        } catch (RemoteException e) {
            p4d.k(e);
            return null;
        }
    }

    public final void b(vl5 vl5Var) {
        wn4 wn4Var = this.a;
        o15 o15Var = ((l25) vl5Var).a;
        wn4Var.getClass();
        try {
            r0f.i(o15Var, "CameraUpdate must not be null.");
            hfe hfeVar = (hfe) wn4Var.b;
            dn5 dn5Var = (dn5) o15Var.a;
            Parcel R = hfeVar.R();
            ypd.c(R, dn5Var);
            hfeVar.V(R, 5);
        } catch (RemoteException e) {
            p4d.k(e);
        }
    }

    public final void c(vl5 vl5Var) {
        wn4 wn4Var = this.a;
        o15 o15Var = ((l25) vl5Var).a;
        wn4Var.getClass();
        try {
            r0f.i(o15Var, "CameraUpdate must not be null.");
            hfe hfeVar = (hfe) wn4Var.b;
            dn5 dn5Var = (dn5) o15Var.a;
            Parcel R = hfeVar.R();
            ypd.c(R, dn5Var);
            R.writeInt(500);
            ypd.c(R, null);
            hfeVar.V(R, 7);
        } catch (RemoteException e) {
            p4d.k(e);
        }
    }

    public final o06 d() {
        wn4 wn4Var = this.a;
        wn4Var.getClass();
        try {
            hfe hfeVar = (hfe) wn4Var.b;
            Parcel Q = hfeVar.Q(hfeVar.R(), 1);
            Parcelable.Creator<CameraPosition> creator = CameraPosition.CREATOR;
            int i = ypd.a;
            CameraPosition createFromParcel = Q.readInt() == 0 ? null : creator.createFromParcel(Q);
            Q.recycle();
            LatLng latLng = createFromParcel.a;
            return new o06(new dm5(latLng.a, latLng.b), createFromParcel.b, (byte) 2);
        } catch (RemoteException e) {
            p4d.k(e);
            return null;
        }
    }

    public final float e() {
        wn4 wn4Var = this.a;
        wn4Var.getClass();
        try {
            hfe hfeVar = (hfe) wn4Var.b;
            Parcel Q = hfeVar.Q(hfeVar.R(), 2);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            p4d.k(e);
            return 0.0f;
        }
    }

    public final float f() {
        wn4 wn4Var = this.a;
        wn4Var.getClass();
        try {
            hfe hfeVar = (hfe) wn4Var.b;
            Parcel Q = hfeVar.Q(hfeVar.R(), 3);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            p4d.k(e);
            return 0.0f;
        }
    }

    public final h44 g() {
        npd npdVar;
        wn4 wn4Var = this.a;
        wn4Var.getClass();
        try {
            eb9 eb9Var = (eb9) wn4Var.c;
            if (eb9Var == null) {
                hfe hfeVar = (hfe) wn4Var.b;
                Parcel Q = hfeVar.Q(hfeVar.R(), 25);
                IBinder readStrongBinder = Q.readStrongBinder();
                if (readStrongBinder == null) {
                    npdVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    npdVar = queryLocalInterface instanceof npd ? (npd) queryLocalInterface : new npd(readStrongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", (byte) 6);
                }
                Q.recycle();
                eb9Var = new eb9((Object) npdVar, (byte) 18);
                wn4Var.c = eb9Var;
            }
            h44 h44Var = new h44((byte) 8, false);
            h44Var.b = eb9Var;
            return h44Var;
        } catch (RemoteException e) {
            p4d.k(e);
            return null;
        }
    }

    public final void h(vl5 vl5Var) {
        wn4 wn4Var = this.a;
        o15 o15Var = ((l25) vl5Var).a;
        wn4Var.getClass();
        try {
            r0f.i(o15Var, "CameraUpdate must not be null.");
            hfe hfeVar = (hfe) wn4Var.b;
            dn5 dn5Var = (dn5) o15Var.a;
            Parcel R = hfeVar.R();
            ypd.c(R, dn5Var);
            hfeVar.V(R, 4);
        } catch (RemoteException e) {
            p4d.k(e);
        }
    }

    public final void i(zl5 zl5Var) {
        wn4 wn4Var = this.a;
        tm6 tm6Var = zl5Var == null ? null : ((q25) zl5Var).a;
        wn4Var.getClass();
        try {
            hfe hfeVar = (hfe) wn4Var.b;
            Parcel R = hfeVar.R();
            ypd.b(R, tm6Var);
            Parcel Q = hfeVar.Q(R, 91);
            Q.readInt();
            Q.recycle();
        } catch (RemoteException e) {
            p4d.k(e);
        }
    }

    public final void j(int i) {
        wn4 wn4Var = this.a;
        if (i == 0) {
            wn4Var.c0(1);
        } else if (i == 1) {
            wn4Var.c0(2);
        } else {
            if (i != 2) {
                return;
            }
            wn4Var.c0(4);
        }
    }

    public final void k(boolean z) {
        wn4 wn4Var = this.a;
        wn4Var.getClass();
        try {
            hfe hfeVar = (hfe) wn4Var.b;
            Parcel R = hfeVar.R();
            int i = ypd.a;
            R.writeInt(z ? 1 : 0);
            hfeVar.V(R, 22);
        } catch (RemoteException e) {
            p4d.k(e);
        }
    }

    public final void l(em5 em5Var) {
        wn4 wn4Var = this.a;
        n25 n25Var = new n25((Object) em5Var, (byte) 5);
        wn4Var.getClass();
        try {
            hfe hfeVar = (hfe) wn4Var.b;
            zdd zddVar = new zdd(n25Var, 0);
            Parcel R = hfeVar.R();
            ypd.c(R, zddVar);
            hfeVar.V(R, 96);
        } catch (RemoteException e) {
            p4d.k(e);
        }
    }

    public final void m(h22 h22Var) {
        wn4 wn4Var = this.a;
        n25 n25Var = new n25(this, h22Var);
        wn4Var.getClass();
        try {
            hfe hfeVar = (hfe) wn4Var.b;
            zdd zddVar = new zdd(n25Var, (byte) 0);
            Parcel R = hfeVar.R();
            ypd.c(R, zddVar);
            hfeVar.V(R, 30);
        } catch (RemoteException e) {
            p4d.k(e);
        }
    }

    public final void n(int i, int i2, int i3, int i4) {
        wn4 wn4Var = this.a;
        wn4Var.getClass();
        try {
            hfe hfeVar = (hfe) wn4Var.b;
            Parcel R = hfeVar.R();
            R.writeInt(i);
            R.writeInt(i2);
            R.writeInt(i3);
            R.writeInt(i4);
            hfeVar.V(R, 39);
        } catch (RemoteException e) {
            p4d.k(e);
        }
    }
}
