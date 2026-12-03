// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class bp6 {
    public final sgd a;

    public bp6(sgd sgdVar) {
        u2f.h(sgdVar);
        this.a = sgdVar;
    }

    public final void a(ks9 ks9Var) {
        sgd sgdVar = this.a;
        try {
            uo5 uo5Var = (uo5) ks9Var.b;
            ysf ysfVar = (ysf) sgdVar;
            Parcel R = ysfVar.R();
            bsd.c(R, uo5Var);
            ysfVar.V(R, 18);
        } catch (RemoteException e) {
            g7d.k(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof bp6)) {
            return false;
        }
        try {
            sgd sgdVar = this.a;
            sgd sgdVar2 = ((bp6) obj).a;
            ysf ysfVar = (ysf) sgdVar;
            Parcel R = ysfVar.R();
            bsd.c(R, sgdVar2);
            Parcel Q = ysfVar.Q(R, 16);
            boolean z = Q.readInt() != 0;
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            g7d.k(e);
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
            g7d.k(e);
            return 0;
        }
    }
}
