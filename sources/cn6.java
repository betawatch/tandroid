// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class cn6 {
    public final kdd a;

    public cn6(kdd kddVar) {
        hze.h(kddVar);
        this.a = kddVar;
    }

    public final void a(tp9 tp9Var) {
        kdd kddVar = this.a;
        try {
            um5 um5Var = (um5) tp9Var.b;
            qpf qpfVar = (qpf) kddVar;
            Parcel R = qpfVar.R();
            sod.c(R, um5Var);
            qpfVar.V(R, 18);
        } catch (RemoteException e) {
            w3d.k(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof cn6)) {
            return false;
        }
        try {
            kdd kddVar = this.a;
            kdd kddVar2 = ((cn6) obj).a;
            qpf qpfVar = (qpf) kddVar;
            Parcel R = qpfVar.R();
            sod.c(R, kddVar2);
            Parcel Q = qpfVar.Q(R, 16);
            boolean z = Q.readInt() != 0;
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            w3d.k(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            qpf qpfVar = (qpf) this.a;
            Parcel Q = qpfVar.Q(qpfVar.R(), 17);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            w3d.k(e);
            return 0;
        }
    }
}
