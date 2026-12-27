// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class lc5 {
    public ts4 a;
    public HashMap b;
    public HashMap c;

    public final kc5 a(gk3 gk3Var) {
        yff vrhVar;
        ts4 ts4Var = this.a;
        iy6 iy6Var = (iy6) gk3Var.b;
        ts4Var.getClass();
        try {
            t2h.i(iy6Var, "MarkerOptions must not be null.");
            hgg hggVar = (hgg) ts4Var.b;
            Parcel R = hggVar.R();
            brf.b(R, iy6Var);
            Parcel Q = hggVar.Q(R, 11);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i = csh.b;
            if (readStrongBinder == null) {
                vrhVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                vrhVar = queryLocalInterface instanceof yff ? (yff) queryLocalInterface : new vrh(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
            }
            Q.recycle();
            hy6 hy6Var = vrhVar != null ? new hy6(vrhVar) : null;
            kc5 kc5Var = new kc5(hy6Var);
            this.b.put(hy6Var, kc5Var);
            return kc5Var;
        } catch (RemoteException e) {
            j9f.j(e);
            return null;
        }
    }

    public final void b(sv5 sv5Var) {
        ts4 ts4Var = this.a;
        mm0 mm0Var = ((hc5) sv5Var).a;
        ts4Var.getClass();
        try {
            t2h.i(mm0Var, "CameraUpdate must not be null.");
            hgg hggVar = (hgg) ts4Var.b;
            ax5 ax5Var = mm0Var.a;
            Parcel R = hggVar.R();
            brf.c(R, ax5Var);
            hggVar.V(R, 5);
        } catch (RemoteException e) {
            j9f.j(e);
        }
    }

    public final void c(sv5 sv5Var) {
        ts4 ts4Var = this.a;
        mm0 mm0Var = ((hc5) sv5Var).a;
        ts4Var.getClass();
        try {
            t2h.i(mm0Var, "CameraUpdate must not be null.");
            hgg hggVar = (hgg) ts4Var.b;
            ax5 ax5Var = mm0Var.a;
            Parcel R = hggVar.R();
            brf.c(R, ax5Var);
            R.writeInt(500);
            brf.c(R, null);
            hggVar.V(R, 7);
        } catch (RemoteException e) {
            j9f.j(e);
        }
    }

    public final l65 d() {
        ts4 ts4Var = this.a;
        ts4Var.getClass();
        try {
            hgg hggVar = (hgg) ts4Var.b;
            Parcel Q = hggVar.Q(hggVar.R(), 1);
            Parcelable.Creator<CameraPosition> creator = CameraPosition.CREATOR;
            int i = brf.a;
            CameraPosition createFromParcel = Q.readInt() == 0 ? null : creator.createFromParcel(Q);
            Q.recycle();
            LatLng latLng = createFromParcel.a;
            return new l65(new aw5(latLng.a, latLng.b), createFromParcel.b);
        } catch (RemoteException e) {
            j9f.j(e);
            return null;
        }
    }

    public final float e() {
        ts4 ts4Var = this.a;
        ts4Var.getClass();
        try {
            hgg hggVar = (hgg) ts4Var.b;
            Parcel Q = hggVar.Q(hggVar.R(), 2);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            j9f.j(e);
            return 0.0f;
        }
    }

    public final float f() {
        ts4 ts4Var = this.a;
        ts4Var.getClass();
        try {
            hgg hggVar = (hgg) ts4Var.b;
            Parcel Q = hggVar.Q(hggVar.R(), 3);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            j9f.j(e);
            return 0.0f;
        }
    }

    public final al3 g() {
        qqf qqfVar;
        ts4 ts4Var = this.a;
        ts4Var.getClass();
        try {
            h8a h8aVar = (h8a) ts4Var.c;
            if (h8aVar == null) {
                hgg hggVar = (hgg) ts4Var.b;
                Parcel Q = hggVar.Q(hggVar.R(), 25);
                IBinder readStrongBinder = Q.readStrongBinder();
                if (readStrongBinder == null) {
                    qqfVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    qqfVar = queryLocalInterface instanceof qqf ? (qqf) queryLocalInterface : new qqf(readStrongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", (byte) 6);
                }
                Q.recycle();
                h8aVar = new h8a((Object) qqfVar, (byte) 14);
                ts4Var.c = h8aVar;
            }
            al3 al3Var = new al3((byte) 10, false);
            al3Var.b = h8aVar;
            return al3Var;
        } catch (RemoteException e) {
            j9f.j(e);
            return null;
        }
    }

    public final void h(sv5 sv5Var) {
        ts4 ts4Var = this.a;
        mm0 mm0Var = ((hc5) sv5Var).a;
        ts4Var.getClass();
        try {
            t2h.i(mm0Var, "CameraUpdate must not be null.");
            hgg hggVar = (hgg) ts4Var.b;
            ax5 ax5Var = mm0Var.a;
            Parcel R = hggVar.R();
            brf.c(R, ax5Var);
            hggVar.V(R, 4);
        } catch (RemoteException e) {
            j9f.j(e);
        }
    }

    public final void i(wv5 wv5Var) {
        ts4 ts4Var = this.a;
        px6 px6Var = wv5Var == null ? null : ((mc5) wv5Var).a;
        ts4Var.getClass();
        try {
            hgg hggVar = (hgg) ts4Var.b;
            Parcel R = hggVar.R();
            brf.b(R, px6Var);
            Parcel Q = hggVar.Q(R, 91);
            Q.readInt();
            Q.recycle();
        } catch (RemoteException e) {
            j9f.j(e);
        }
    }

    public final void j(int i) {
        ts4 ts4Var = this.a;
        if (i == 0) {
            ts4Var.a0(1);
        } else if (i == 1) {
            ts4Var.a0(2);
        } else {
            if (i != 2) {
                return;
            }
            ts4Var.a0(4);
        }
    }

    public final void k(boolean z) {
        ts4 ts4Var = this.a;
        ts4Var.getClass();
        try {
            hgg hggVar = (hgg) ts4Var.b;
            Parcel R = hggVar.R();
            int i = brf.a;
            R.writeInt(z ? 1 : 0);
            hggVar.V(R, 22);
        } catch (RemoteException e) {
            j9f.j(e);
        }
    }

    public final void l(bw5 bw5Var) {
        ts4 ts4Var = this.a;
        s55 s55Var = new s55((Object) bw5Var, (byte) 10);
        ts4Var.getClass();
        try {
            hgg hggVar = (hgg) ts4Var.b;
            iff iffVar = new iff(s55Var, 0);
            Parcel R = hggVar.R();
            brf.c(R, iffVar);
            hggVar.V(R, 96);
        } catch (RemoteException e) {
            j9f.j(e);
        }
    }

    public final void m(tz1 tz1Var) {
        ts4 ts4Var = this.a;
        s55 s55Var = new s55(this, tz1Var);
        ts4Var.getClass();
        try {
            hgg hggVar = (hgg) ts4Var.b;
            iff iffVar = new iff(s55Var);
            Parcel R = hggVar.R();
            brf.c(R, iffVar);
            hggVar.V(R, 30);
        } catch (RemoteException e) {
            j9f.j(e);
        }
    }

    public final void n(int i, int i2, int i3, int i4) {
        ts4 ts4Var = this.a;
        ts4Var.getClass();
        try {
            hgg hggVar = (hgg) ts4Var.b;
            Parcel R = hggVar.R();
            R.writeInt(i);
            R.writeInt(i2);
            R.writeInt(i3);
            R.writeInt(i4);
            hggVar.V(R, 39);
        } catch (RemoteException e) {
            j9f.j(e);
        }
    }
}
