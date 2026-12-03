// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class dp6 {
    public final sgd a;

    public dp6(sgd sgdVar) {
        u2f.h(sgdVar);
        this.a = sgdVar;
    }

    public final void a(ls9 ls9Var) {
        sgd sgdVar = this.a;
        try {
            wo5 wo5Var = (wo5) ls9Var.b;
            ysf ysfVar = (ysf) sgdVar;
            Parcel R = ysfVar.R();
            bsd.c(R, wo5Var);
            ysfVar.V(R, 18);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dp6)) {
            return false;
        }
        try {
            sgd sgdVar = this.a;
            sgd sgdVar2 = ((dp6) obj).a;
            ysf ysfVar = (ysf) sgdVar;
            Parcel R = ysfVar.R();
            bsd.c(R, sgdVar2);
            Parcel Q = ysfVar.Q(R, 16);
            boolean z = Q.readInt() != 0;
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            h7d.k(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            ysf ysfVar = (ysf) this.a;
            Parcel Q = ysfVar.Q(ysfVar.R(), 17);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            h7d.k(e);
            return 0;
        }
    }
}
