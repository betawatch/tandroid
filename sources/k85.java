// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.HashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class k85 {
    public kf4 a;
    public HashMap b;
    public HashMap c;

    public final j85 a(cf3 cf3Var) {
        nbg lniVar;
        kf4 kf4Var = this.a;
        ft6 ft6Var = (ft6) cf3Var.b;
        kf4Var.getClass();
        try {
            ryh.i(ft6Var, "MarkerOptions must not be null.");
            ybh ybhVar = (ybh) kf4Var.b;
            Parcel R = ybhVar.R();
            smg.b(R, ft6Var);
            Parcel Q = ybhVar.Q(R, 11);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i = sni.b;
            if (readStrongBinder == null) {
                lniVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                lniVar = queryLocalInterface instanceof nbg ? (nbg) queryLocalInterface : new lni(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
            }
            Q.recycle();
            et6 et6Var = lniVar != null ? new et6(lniVar) : null;
            j85 j85Var = new j85(et6Var);
            this.b.put(et6Var, j85Var);
            return j85Var;
        } catch (RemoteException e) {
            i3g.k(e);
            return null;
        }
    }

    public final void b(hq5 hq5Var) {
        kf4 kf4Var = this.a;
        oag oagVar = ((h85) hq5Var).a;
        kf4Var.getClass();
        try {
            ryh.i(oagVar, "CameraUpdate must not be null.");
            ybh ybhVar = (ybh) kf4Var.b;
            pr5 pr5Var = (pr5) oagVar.a;
            Parcel R = ybhVar.R();
            smg.c(R, pr5Var);
            ybhVar.V(R, 5);
        } catch (RemoteException e) {
            i3g.k(e);
        }
    }

    public final void c(hq5 hq5Var) {
        kf4 kf4Var = this.a;
        oag oagVar = ((h85) hq5Var).a;
        kf4Var.getClass();
        try {
            ryh.i(oagVar, "CameraUpdate must not be null.");
            ybh ybhVar = (ybh) kf4Var.b;
            pr5 pr5Var = (pr5) oagVar.a;
            Parcel R = ybhVar.R();
            smg.c(R, pr5Var);
            R.writeInt(500);
            smg.c(R, null);
            ybhVar.V(R, 7);
        } catch (RemoteException e) {
            i3g.k(e);
        }
    }

    public final m25 d() {
        kf4 kf4Var = this.a;
        kf4Var.getClass();
        try {
            ybh ybhVar = (ybh) kf4Var.b;
            Parcel Q = ybhVar.Q(ybhVar.R(), 1);
            Parcelable.Creator<CameraPosition> creator = CameraPosition.CREATOR;
            int i = smg.a;
            CameraPosition createFromParcel = Q.readInt() == 0 ? null : creator.createFromParcel(Q);
            Q.recycle();
            LatLng latLng = createFromParcel.a;
            pq5 pq5Var = new pq5(latLng.a, latLng.b);
            float f = createFromParcel.b;
            m25 m25Var = new m25();
            m25Var.b = pq5Var;
            m25Var.a = f;
            return m25Var;
        } catch (RemoteException e) {
            i3g.k(e);
            return null;
        }
    }

    public final float e() {
        kf4 kf4Var = this.a;
        kf4Var.getClass();
        try {
            ybh ybhVar = (ybh) kf4Var.b;
            Parcel Q = ybhVar.Q(ybhVar.R(), 2);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            i3g.k(e);
            return 0.0f;
        }
    }

    public final float f() {
        kf4 kf4Var = this.a;
        kf4Var.getClass();
        try {
            ybh ybhVar = (ybh) kf4Var.b;
            Parcel Q = ybhVar.Q(ybhVar.R(), 3);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            i3g.k(e);
            return 0.0f;
        }
    }

    public final zd3 g() {
        hmg hmgVar;
        kf4 kf4Var = this.a;
        kf4Var.getClass();
        try {
            whe wheVar = (whe) kf4Var.c;
            if (wheVar == null) {
                ybh ybhVar = (ybh) kf4Var.b;
                Parcel Q = ybhVar.Q(ybhVar.R(), 25);
                IBinder readStrongBinder = Q.readStrongBinder();
                if (readStrongBinder == null) {
                    hmgVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    hmgVar = queryLocalInterface instanceof hmg ? (hmg) queryLocalInterface : new hmg(readStrongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", (byte) 6);
                }
                Q.recycle();
                wheVar = new whe(hmgVar, (byte) 4);
                kf4Var.c = wheVar;
            }
            zd3 zd3Var = new zd3((byte) 14);
            zd3Var.b = wheVar;
            return zd3Var;
        } catch (RemoteException e) {
            i3g.k(e);
            return null;
        }
    }

    public final void h(hq5 hq5Var) {
        kf4 kf4Var = this.a;
        oag oagVar = ((h85) hq5Var).a;
        kf4Var.getClass();
        try {
            ryh.i(oagVar, "CameraUpdate must not be null.");
            ybh ybhVar = (ybh) kf4Var.b;
            pr5 pr5Var = (pr5) oagVar.a;
            Parcel R = ybhVar.R();
            smg.c(R, pr5Var);
            ybhVar.V(R, 4);
        } catch (RemoteException e) {
            i3g.k(e);
        }
    }

    public final void i(lq5 lq5Var) {
        kf4 kf4Var = this.a;
        ms6 ms6Var = lq5Var == null ? null : ((l85) lq5Var).a;
        kf4Var.getClass();
        try {
            ybh ybhVar = (ybh) kf4Var.b;
            Parcel R = ybhVar.R();
            smg.b(R, ms6Var);
            Parcel Q = ybhVar.Q(R, 91);
            Q.readInt();
            Q.recycle();
        } catch (RemoteException e) {
            i3g.k(e);
        }
    }

    public final void j(int i) {
        kf4 kf4Var = this.a;
        if (i == 0) {
            kf4Var.U(1);
        } else if (i == 1) {
            kf4Var.U(2);
        } else {
            if (i != 2) {
                return;
            }
            kf4Var.U(4);
        }
    }

    public final void k(boolean z) {
        kf4 kf4Var = this.a;
        kf4Var.getClass();
        try {
            ybh ybhVar = (ybh) kf4Var.b;
            Parcel R = ybhVar.R();
            int i = smg.a;
            R.writeInt(z ? 1 : 0);
            ybhVar.V(R, 22);
        } catch (RemoteException e) {
            i3g.k(e);
        }
    }

    public final void l(qq5 qq5Var) {
        kf4 kf4Var = this.a;
        t15 t15Var = new t15((Object) qq5Var, (byte) 10);
        kf4Var.getClass();
        try {
            ybh ybhVar = (ybh) kf4Var.b;
            xag xagVar = new xag(t15Var, 0);
            Parcel R = ybhVar.R();
            smg.c(R, xagVar);
            ybhVar.V(R, 96);
        } catch (RemoteException e) {
            i3g.k(e);
        }
    }

    public final void m(ay1 ay1Var) {
        kf4 kf4Var = this.a;
        t15 t15Var = new t15(this, ay1Var);
        kf4Var.getClass();
        try {
            ybh ybhVar = (ybh) kf4Var.b;
            xag xagVar = new xag(t15Var);
            Parcel R = ybhVar.R();
            smg.c(R, xagVar);
            ybhVar.V(R, 30);
        } catch (RemoteException e) {
            i3g.k(e);
        }
    }

    public final void n(int i, int i2, int i3, int i4) {
        kf4 kf4Var = this.a;
        kf4Var.getClass();
        try {
            ybh ybhVar = (ybh) kf4Var.b;
            Parcel R = ybhVar.R();
            R.writeInt(i);
            R.writeInt(i2);
            R.writeInt(i3);
            R.writeInt(i4);
            ybhVar.V(R, 39);
        } catch (RemoteException e) {
            i3g.k(e);
        }
    }
}
