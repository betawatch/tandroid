// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.HashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class p55 {
    public nw3 a;
    public HashMap b;
    public HashMap c;

    public final o55 a(lh3 lh3Var) {
        djg wuiVar;
        nw3 nw3Var = this.a;
        kp6 kp6Var = (kp6) lh3Var.b;
        nw3Var.getClass();
        try {
            z6i.i(kp6Var, "MarkerOptions must not be null.");
            mjh mjhVar = (mjh) nw3Var.b;
            Parcel R = mjhVar.R();
            hug.b(R, kp6Var);
            Parcel Q = mjhVar.Q(R, 11);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i = dvi.b;
            if (readStrongBinder == null) {
                wuiVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                wuiVar = queryLocalInterface instanceof djg ? (djg) queryLocalInterface : new wui(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
            }
            Q.recycle();
            jp6 jp6Var = wuiVar != null ? new jp6(wuiVar) : null;
            o55 o55Var = new o55(jp6Var);
            this.b.put(jp6Var, o55Var);
            return o55Var;
        } catch (RemoteException e) {
            scg.j(e);
            return null;
        }
    }

    public final void b(bn5 bn5Var) {
        nw3 nw3Var = this.a;
        dig digVar = ((m55) bn5Var).a;
        nw3Var.getClass();
        try {
            z6i.i(digVar, "CameraUpdate must not be null.");
            mjh mjhVar = (mjh) nw3Var.b;
            jo5 jo5Var = (jo5) digVar.a;
            Parcel R = mjhVar.R();
            hug.c(R, jo5Var);
            mjhVar.V(R, 5);
        } catch (RemoteException e) {
            scg.j(e);
        }
    }

    public final void c(bn5 bn5Var) {
        nw3 nw3Var = this.a;
        dig digVar = ((m55) bn5Var).a;
        nw3Var.getClass();
        try {
            z6i.i(digVar, "CameraUpdate must not be null.");
            mjh mjhVar = (mjh) nw3Var.b;
            jo5 jo5Var = (jo5) digVar.a;
            Parcel R = mjhVar.R();
            hug.c(R, jo5Var);
            R.writeInt(500);
            hug.c(R, null);
            mjhVar.V(R, 7);
        } catch (RemoteException e) {
            scg.j(e);
        }
    }

    public final wz4 d() {
        nw3 nw3Var = this.a;
        nw3Var.getClass();
        try {
            mjh mjhVar = (mjh) nw3Var.b;
            Parcel Q = mjhVar.Q(mjhVar.R(), 1);
            Parcelable.Creator<CameraPosition> creator = CameraPosition.CREATOR;
            int i = hug.a;
            CameraPosition createFromParcel = Q.readInt() == 0 ? null : creator.createFromParcel(Q);
            Q.recycle();
            LatLng latLng = createFromParcel.a;
            jn5 jn5Var = new jn5(latLng.a, latLng.b);
            float f = createFromParcel.b;
            wz4 wz4Var = new wz4();
            wz4Var.b = jn5Var;
            wz4Var.a = f;
            return wz4Var;
        } catch (RemoteException e) {
            scg.j(e);
            return null;
        }
    }

    public final float e() {
        nw3 nw3Var = this.a;
        nw3Var.getClass();
        try {
            mjh mjhVar = (mjh) nw3Var.b;
            Parcel Q = mjhVar.Q(mjhVar.R(), 2);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            scg.j(e);
            return 0.0f;
        }
    }

    public final float f() {
        nw3 nw3Var = this.a;
        nw3Var.getClass();
        try {
            mjh mjhVar = (mjh) nw3Var.b;
            Parcel Q = mjhVar.Q(mjhVar.R(), 3);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            scg.j(e);
            return 0.0f;
        }
    }

    public final b93 g() {
        wtg wtgVar;
        nw3 nw3Var = this.a;
        nw3Var.getClass();
        try {
            m59 m59Var = (m59) nw3Var.c;
            if (m59Var == null) {
                mjh mjhVar = (mjh) nw3Var.b;
                Parcel Q = mjhVar.Q(mjhVar.R(), 25);
                IBinder readStrongBinder = Q.readStrongBinder();
                if (readStrongBinder == null) {
                    wtgVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    wtgVar = queryLocalInterface instanceof wtg ? (wtg) queryLocalInterface : new wtg(readStrongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", (byte) 6);
                }
                Q.recycle();
                m59Var = new m59(wtgVar, (byte) 23);
                nw3Var.c = m59Var;
            }
            b93 b93Var = new b93();
            b93Var.a = m59Var;
            return b93Var;
        } catch (RemoteException e) {
            scg.j(e);
            return null;
        }
    }

    public final void h(bn5 bn5Var) {
        nw3 nw3Var = this.a;
        dig digVar = ((m55) bn5Var).a;
        nw3Var.getClass();
        try {
            z6i.i(digVar, "CameraUpdate must not be null.");
            mjh mjhVar = (mjh) nw3Var.b;
            jo5 jo5Var = (jo5) digVar.a;
            Parcel R = mjhVar.R();
            hug.c(R, jo5Var);
            mjhVar.V(R, 4);
        } catch (RemoteException e) {
            scg.j(e);
        }
    }

    public final void i(fn5 fn5Var) {
        nw3 nw3Var = this.a;
        to6 to6Var = fn5Var == null ? null : ((q55) fn5Var).a;
        nw3Var.getClass();
        try {
            mjh mjhVar = (mjh) nw3Var.b;
            Parcel R = mjhVar.R();
            hug.b(R, to6Var);
            Parcel Q = mjhVar.Q(R, 91);
            Q.readInt();
            Q.recycle();
        } catch (RemoteException e) {
            scg.j(e);
        }
    }

    public final void j(int i) {
        nw3 nw3Var = this.a;
        if (i == 0) {
            nw3Var.c0(1);
        } else if (i == 1) {
            nw3Var.c0(2);
        } else {
            if (i != 2) {
                return;
            }
            nw3Var.c0(4);
        }
    }

    public final void k(boolean z) {
        nw3 nw3Var = this.a;
        nw3Var.getClass();
        try {
            mjh mjhVar = (mjh) nw3Var.b;
            Parcel R = mjhVar.R();
            int i = hug.a;
            R.writeInt(z ? 1 : 0);
            mjhVar.V(R, 22);
        } catch (RemoteException e) {
            scg.j(e);
        }
    }

    public final void l(kn5 kn5Var) {
        nw3 nw3Var = this.a;
        dz4 dz4Var = new dz4((Object) kn5Var, (byte) 10);
        nw3Var.getClass();
        try {
            mjh mjhVar = (mjh) nw3Var.b;
            nig nigVar = new nig(dz4Var, 0);
            Parcel R = mjhVar.R();
            hug.c(R, nigVar);
            mjhVar.V(R, 96);
        } catch (RemoteException e) {
            scg.j(e);
        }
    }

    public final void m(zw1 zw1Var) {
        nw3 nw3Var = this.a;
        dz4 dz4Var = new dz4(this, zw1Var);
        nw3Var.getClass();
        try {
            mjh mjhVar = (mjh) nw3Var.b;
            nig nigVar = new nig(dz4Var);
            Parcel R = mjhVar.R();
            hug.c(R, nigVar);
            mjhVar.V(R, 30);
        } catch (RemoteException e) {
            scg.j(e);
        }
    }

    public final void n(int i, int i2, int i3, int i4) {
        nw3 nw3Var = this.a;
        nw3Var.getClass();
        try {
            mjh mjhVar = (mjh) nw3Var.b;
            Parcel R = mjhVar.R();
            R.writeInt(i);
            R.writeInt(i2);
            R.writeInt(i3);
            R.writeInt(i4);
            mjhVar.V(R, 39);
        } catch (RemoteException e) {
            scg.j(e);
        }
    }
}
