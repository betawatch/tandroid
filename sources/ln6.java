// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ln6 {
    public final qed a;

    public ln6(qed qedVar) {
        r0f.h(qedVar);
        this.a = qedVar;
    }

    public final void a(rq9 rq9Var) {
        qed qedVar = this.a;
        try {
            dn5 dn5Var = (dn5) rq9Var.b;
            wqf wqfVar = (wqf) qedVar;
            Parcel R = wqfVar.R();
            ypd.c(R, dn5Var);
            wqfVar.V(R, 18);
        } catch (RemoteException e) {
            p4d.k(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ln6)) {
            return false;
        }
        try {
            qed qedVar = this.a;
            qed qedVar2 = ((ln6) obj).a;
            wqf wqfVar = (wqf) qedVar;
            Parcel R = wqfVar.R();
            ypd.c(R, qedVar2);
            Parcel Q = wqfVar.Q(R, 16);
            boolean z = Q.readInt() != 0;
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            p4d.k(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            wqf wqfVar = (wqf) this.a;
            Parcel Q = wqfVar.Q(wqfVar.R(), 17);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            p4d.k(e);
            return 0;
        }
    }
}
