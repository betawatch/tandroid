// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class t35 {
    public nf3 a;
    public HashMap b;
    public HashMap c;

    public final s35 a(ya3 ya3Var) {
        xig puiVar;
        nf3 nf3Var = this.a;
        en6 en6Var = (en6) ya3Var.b;
        nf3Var.getClass();
        try {
            c7i.i(en6Var, "MarkerOptions must not be null.");
            fjh fjhVar = (fjh) nf3Var.b;
            Parcel R = fjhVar.R();
            aug.b(R, en6Var);
            Parcel Q = fjhVar.Q(R, 11);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i = wui.b;
            if (readStrongBinder == null) {
                puiVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                puiVar = queryLocalInterface instanceof xig ? (xig) queryLocalInterface : new pui(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
            }
            Q.recycle();
            dn6 dn6Var = puiVar != null ? new dn6(puiVar) : null;
            s35 s35Var = new s35(dn6Var);
            this.b.put(dn6Var, s35Var);
            return s35Var;
        } catch (RemoteException e) {
            tag.k(e);
            return null;
        }
    }

    public final void b(dl5 dl5Var) {
        nf3 nf3Var = this.a;
        mm9 mm9Var = ((q35) dl5Var).a;
        nf3Var.getClass();
        try {
            c7i.i(mm9Var, "CameraUpdate must not be null.");
            fjh fjhVar = (fjh) nf3Var.b;
            lm5 lm5Var = (lm5) mm9Var.b;
            Parcel R = fjhVar.R();
            aug.c(R, lm5Var);
            fjhVar.V(R, 5);
        } catch (RemoteException e) {
            tag.k(e);
        }
    }

    public final void c(dl5 dl5Var) {
        nf3 nf3Var = this.a;
        mm9 mm9Var = ((q35) dl5Var).a;
        nf3Var.getClass();
        try {
            c7i.i(mm9Var, "CameraUpdate must not be null.");
            fjh fjhVar = (fjh) nf3Var.b;
            lm5 lm5Var = (lm5) mm9Var.b;
            Parcel R = fjhVar.R();
            aug.c(R, lm5Var);
            R.writeInt(500);
            aug.c(R, null);
            fjhVar.V(R, 7);
        } catch (RemoteException e) {
            tag.k(e);
        }
    }

    public final by4 d() {
        nf3 nf3Var = this.a;
        nf3Var.getClass();
        try {
            fjh fjhVar = (fjh) nf3Var.b;
            Parcel Q = fjhVar.Q(fjhVar.R(), 1);
            Parcelable.Creator<CameraPosition> creator = CameraPosition.CREATOR;
            int i = aug.a;
            CameraPosition createFromParcel = Q.readInt() == 0 ? null : creator.createFromParcel(Q);
            Q.recycle();
            LatLng latLng = createFromParcel.a;
            ll5 ll5Var = new ll5(latLng.a, latLng.b);
            float f = createFromParcel.b;
            by4 by4Var = new by4();
            by4Var.b = ll5Var;
            by4Var.a = f;
            return by4Var;
        } catch (RemoteException e) {
            tag.k(e);
            return null;
        }
    }

    public final float e() {
        nf3 nf3Var = this.a;
        nf3Var.getClass();
        try {
            fjh fjhVar = (fjh) nf3Var.b;
            Parcel Q = fjhVar.Q(fjhVar.R(), 2);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            tag.k(e);
            return 0.0f;
        }
    }

    public final float f() {
        nf3 nf3Var = this.a;
        nf3Var.getClass();
        try {
            fjh fjhVar = (fjh) nf3Var.b;
            Parcel Q = fjhVar.Q(fjhVar.R(), 3);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            tag.k(e);
            return 0.0f;
        }
    }

    public final o53 g() {
        ptg ptgVar;
        nf3 nf3Var = this.a;
        nf3Var.getClass();
        try {
            cla claVar = (cla) nf3Var.c;
            if (claVar == null) {
                fjh fjhVar = (fjh) nf3Var.b;
                Parcel Q = fjhVar.Q(fjhVar.R(), 25);
                IBinder readStrongBinder = Q.readStrongBinder();
                if (readStrongBinder == null) {
                    ptgVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    ptgVar = queryLocalInterface instanceof ptg ? (ptg) queryLocalInterface : new ptg(readStrongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", (byte) 6);
                }
                Q.recycle();
                claVar = new cla(ptgVar, (byte) 10);
                nf3Var.c = claVar;
            }
            o53 o53Var = new o53((byte) 16, false);
            o53Var.b = claVar;
            return o53Var;
        } catch (RemoteException e) {
            tag.k(e);
            return null;
        }
    }

    public final void h(dl5 dl5Var) {
        nf3 nf3Var = this.a;
        mm9 mm9Var = ((q35) dl5Var).a;
        nf3Var.getClass();
        try {
            c7i.i(mm9Var, "CameraUpdate must not be null.");
            fjh fjhVar = (fjh) nf3Var.b;
            lm5 lm5Var = (lm5) mm9Var.b;
            Parcel R = fjhVar.R();
            aug.c(R, lm5Var);
            fjhVar.V(R, 4);
        } catch (RemoteException e) {
            tag.k(e);
        }
    }

    public final void i(hl5 hl5Var) {
        nf3 nf3Var = this.a;
        nm6 nm6Var = hl5Var == null ? null : ((u35) hl5Var).a;
        nf3Var.getClass();
        try {
            fjh fjhVar = (fjh) nf3Var.b;
            Parcel R = fjhVar.R();
            aug.b(R, nm6Var);
            Parcel Q = fjhVar.Q(R, 91);
            Q.readInt();
            Q.recycle();
        } catch (RemoteException e) {
            tag.k(e);
        }
    }

    public final void j(int i) {
        nf3 nf3Var = this.a;
        if (i == 0) {
            nf3Var.b0(1);
        } else if (i == 1) {
            nf3Var.b0(2);
        } else {
            if (i != 2) {
                return;
            }
            nf3Var.b0(4);
        }
    }

    public final void k(boolean z) {
        nf3 nf3Var = this.a;
        nf3Var.getClass();
        try {
            fjh fjhVar = (fjh) nf3Var.b;
            Parcel R = fjhVar.R();
            int i = aug.a;
            R.writeInt(z ? 1 : 0);
            fjhVar.V(R, 22);
        } catch (RemoteException e) {
            tag.k(e);
        }
    }

    public final void l(ml5 ml5Var) {
        nf3 nf3Var = this.a;
        ix4 ix4Var = new ix4((Object) ml5Var, (byte) 10);
        nf3Var.getClass();
        try {
            fjh fjhVar = (fjh) nf3Var.b;
            hig higVar = new hig(ix4Var, 0);
            Parcel R = fjhVar.R();
            aug.c(R, higVar);
            fjhVar.V(R, 96);
        } catch (RemoteException e) {
            tag.k(e);
        }
    }

    public final void m(nw1 nw1Var) {
        nf3 nf3Var = this.a;
        ix4 ix4Var = new ix4(this, nw1Var);
        nf3Var.getClass();
        try {
            fjh fjhVar = (fjh) nf3Var.b;
            hig higVar = new hig(ix4Var);
            Parcel R = fjhVar.R();
            aug.c(R, higVar);
            fjhVar.V(R, 30);
        } catch (RemoteException e) {
            tag.k(e);
        }
    }

    public final void n(int i, int i2, int i3, int i4) {
        nf3 nf3Var = this.a;
        nf3Var.getClass();
        try {
            fjh fjhVar = (fjh) nf3Var.b;
            Parcel R = fjhVar.R();
            R.writeInt(i);
            R.writeInt(i2);
            R.writeInt(i3);
            R.writeInt(i4);
            fjhVar.V(R, 39);
        } catch (RemoteException e) {
            tag.k(e);
        }
    }
}
