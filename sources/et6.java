// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class et6 {
    public final nbg a;

    public et6(nbg nbgVar) {
        ryh.h(nbgVar);
        this.a = nbgVar;
    }

    public final void a(kq6 kq6Var) {
        nbg nbgVar = this.a;
        try {
            pr5 pr5Var = (pr5) kq6Var.b;
            lni lniVar = (lni) nbgVar;
            Parcel R = lniVar.R();
            smg.c(R, pr5Var);
            lniVar.V(R, 18);
        } catch (RemoteException e) {
            i3g.k(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof et6)) {
            return false;
        }
        try {
            nbg nbgVar = this.a;
            nbg nbgVar2 = ((et6) obj).a;
            lni lniVar = (lni) nbgVar;
            Parcel R = lniVar.R();
            smg.c(R, nbgVar2);
            Parcel Q = lniVar.Q(R, 16);
            boolean z = Q.readInt() != 0;
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            i3g.k(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            lni lniVar = (lni) this.a;
            Parcel Q = lniVar.Q(lniVar.R(), 17);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            i3g.k(e);
            return 0;
        }
    }
}
