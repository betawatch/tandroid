// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class cz6 {
    public final gyd a;

    public cz6(gyd gydVar) {
        zkf.h(gydVar);
        this.a = gydVar;
    }

    public final void a(pm0 pm0Var) {
        gyd gydVar = this.a;
        try {
            lx5 lx5Var = pm0Var.a;
            dag dagVar = (dag) gydVar;
            Parcel R = dagVar.R();
            j9e.c(R, lx5Var);
            dagVar.V(R, 18);
        } catch (RemoteException e) {
            uod.k(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof cz6)) {
            return false;
        }
        try {
            gyd gydVar = this.a;
            gyd gydVar2 = ((cz6) obj).a;
            dag dagVar = (dag) gydVar;
            Parcel R = dagVar.R();
            j9e.c(R, gydVar2);
            Parcel Q = dagVar.Q(R, 16);
            boolean z = Q.readInt() != 0;
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            uod.k(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            dag dagVar = (dag) this.a;
            Parcel Q = dagVar.Q(dagVar.R(), 17);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            uod.k(e);
            return 0;
        }
    }
}
