// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class hy6 {
    public final yff a;

    public hy6(yff yffVar) {
        t2h.h(yffVar);
        this.a = yffVar;
    }

    public final void a(mm0 mm0Var) {
        yff yffVar = this.a;
        try {
            ax5 ax5Var = mm0Var.a;
            vrh vrhVar = (vrh) yffVar;
            Parcel R = vrhVar.R();
            brf.c(R, ax5Var);
            vrhVar.V(R, 18);
        } catch (RemoteException e) {
            j9f.j(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hy6)) {
            return false;
        }
        try {
            yff yffVar = this.a;
            yff yffVar2 = ((hy6) obj).a;
            vrh vrhVar = (vrh) yffVar;
            Parcel R = vrhVar.R();
            brf.c(R, yffVar2);
            Parcel Q = vrhVar.Q(R, 16);
            boolean z = Q.readInt() != 0;
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            j9f.j(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            vrh vrhVar = (vrh) this.a;
            Parcel Q = vrhVar.Q(vrhVar.R(), 17);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            j9f.j(e);
            return 0;
        }
    }
}
