// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.HashMap;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class h45 {
    public tp4 a;
    public HashMap b;
    public HashMap c;

    public final g45 a(gj4 gj4Var) {
        tgd zsfVar;
        tp4 tp4Var = this.a;
        dp6 dp6Var = (dp6) gj4Var.b;
        tp4Var.getClass();
        try {
            v2f.i(dp6Var, "MarkerOptions must not be null.");
            jhe jheVar = (jhe) tp4Var.b;
            Parcel R = jheVar.R();
            csd.b(R, dp6Var);
            Parcel Q = jheVar.Q(R, 11);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i = gtf.b;
            if (readStrongBinder == null) {
                zsfVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                zsfVar = queryLocalInterface instanceof tgd ? (tgd) queryLocalInterface : new zsf(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
            }
            Q.recycle();
            cp6 cp6Var = zsfVar != null ? new cp6(zsfVar) : null;
            g45 g45Var = new g45(cp6Var);
            this.b.put(cp6Var, g45Var);
            return g45Var;
        } catch (RemoteException e) {
            h7d.k(e);
            return null;
        }
    }

    public final void b(nn5 nn5Var) {
        tp4 tp4Var = this.a;
        uu2 uu2Var = ((e45) nn5Var).a;
        tp4Var.getClass();
        try {
            v2f.i(uu2Var, "CameraUpdate must not be null.");
            jhe jheVar = (jhe) tp4Var.b;
            vo5 vo5Var = (vo5) uu2Var.a;
            Parcel R = jheVar.R();
            csd.c(R, vo5Var);
            jheVar.V(R, 5);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final void c(nn5 nn5Var) {
        tp4 tp4Var = this.a;
        uu2 uu2Var = ((e45) nn5Var).a;
        tp4Var.getClass();
        try {
            v2f.i(uu2Var, "CameraUpdate must not be null.");
            jhe jheVar = (jhe) tp4Var.b;
            vo5 vo5Var = (vo5) uu2Var.a;
            Parcel R = jheVar.R();
            csd.c(R, vo5Var);
            R.writeInt(500);
            csd.c(R, null);
            jheVar.V(R, 7);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final g26 d() {
        tp4 tp4Var = this.a;
        tp4Var.getClass();
        try {
            jhe jheVar = (jhe) tp4Var.b;
            Parcel Q = jheVar.Q(jheVar.R(), 1);
            Parcelable.Creator<CameraPosition> creator = CameraPosition.CREATOR;
            int i = csd.a;
            CameraPosition createFromParcel = Q.readInt() == 0 ? null : creator.createFromParcel(Q);
            Q.recycle();
            LatLng latLng = createFromParcel.a;
            return new g26(new vn5(latLng.a, latLng.b), createFromParcel.b, (byte) 2);
        } catch (RemoteException e) {
            h7d.k(e);
            return null;
        }
    }

    public final float e() {
        tp4 tp4Var = this.a;
        tp4Var.getClass();
        try {
            jhe jheVar = (jhe) tp4Var.b;
            Parcel Q = jheVar.Q(jheVar.R(), 2);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            h7d.k(e);
            return 0.0f;
        }
    }

    public final float f() {
        tp4 tp4Var = this.a;
        tp4Var.getClass();
        try {
            jhe jheVar = (jhe) tp4Var.b;
            Parcel Q = jheVar.Q(jheVar.R(), 3);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            h7d.k(e);
            return 0.0f;
        }
    }

    public final zo3 g() {
        rrd rrdVar;
        tp4 tp4Var = this.a;
        tp4Var.getClass();
        try {
            gw8 gw8Var = (gw8) tp4Var.c;
            if (gw8Var == null) {
                jhe jheVar = (jhe) tp4Var.b;
                Parcel Q = jheVar.Q(jheVar.R(), 25);
                IBinder readStrongBinder = Q.readStrongBinder();
                if (readStrongBinder == null) {
                    rrdVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    rrdVar = queryLocalInterface instanceof rrd ? (rrd) queryLocalInterface : new rrd(readStrongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", (byte) 6);
                }
                Q.recycle();
                gw8Var = new gw8((Object) rrdVar, (byte) 21);
                tp4Var.c = gw8Var;
            }
            zo3 zo3Var = new zo3((byte) 8, false);
            zo3Var.b = gw8Var;
            return zo3Var;
        } catch (RemoteException e) {
            h7d.k(e);
            return null;
        }
    }

    public final void h(nn5 nn5Var) {
        tp4 tp4Var = this.a;
        uu2 uu2Var = ((e45) nn5Var).a;
        tp4Var.getClass();
        try {
            v2f.i(uu2Var, "CameraUpdate must not be null.");
            jhe jheVar = (jhe) tp4Var.b;
            vo5 vo5Var = (vo5) uu2Var.a;
            Parcel R = jheVar.R();
            csd.c(R, vo5Var);
            jheVar.V(R, 4);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final void i(rn5 rn5Var) {
        tp4 tp4Var = this.a;
        ko6 ko6Var = rn5Var == null ? null : ((i45) rn5Var).a;
        tp4Var.getClass();
        try {
            jhe jheVar = (jhe) tp4Var.b;
            Parcel R = jheVar.R();
            csd.b(R, ko6Var);
            Parcel Q = jheVar.Q(R, 91);
            Q.readInt();
            Q.recycle();
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final void j(int i) {
        tp4 tp4Var = this.a;
        if (i == 0) {
            tp4Var.e0(1);
        } else if (i == 1) {
            tp4Var.e0(2);
        } else {
            if (i != 2) {
                return;
            }
            tp4Var.e0(4);
        }
    }

    public final void k(boolean z) {
        tp4 tp4Var = this.a;
        tp4Var.getClass();
        try {
            jhe jheVar = (jhe) tp4Var.b;
            Parcel R = jheVar.R();
            int i = csd.a;
            R.writeInt(z ? 1 : 0);
            jheVar.V(R, 22);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final void l(wn5 wn5Var) {
        tp4 tp4Var = this.a;
        o35 o35Var = new o35((Object) wn5Var, (byte) 6);
        tp4Var.getClass();
        try {
            jhe jheVar = (jhe) tp4Var.b;
            cgd cgdVar = new cgd(o35Var, 0);
            Parcel R = jheVar.R();
            csd.c(R, cgdVar);
            jheVar.V(R, 96);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final void m(k32 k32Var) {
        tp4 tp4Var = this.a;
        o35 o35Var = new o35(this, k32Var);
        tp4Var.getClass();
        try {
            jhe jheVar = (jhe) tp4Var.b;
            cgd cgdVar = new cgd(o35Var);
            Parcel R = jheVar.R();
            csd.c(R, cgdVar);
            jheVar.V(R, 30);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final void n(int i, int i2, int i3, int i4) {
        tp4 tp4Var = this.a;
        tp4Var.getClass();
        try {
            jhe jheVar = (jhe) tp4Var.b;
            Parcel R = jheVar.R();
            R.writeInt(i);
            R.writeInt(i2);
            R.writeInt(i3);
            R.writeInt(i4);
            jheVar.V(R, 39);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }
}
