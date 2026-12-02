// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class cp6 {
    public final tgd a;

    public cp6(tgd tgdVar) {
        v2f.h(tgdVar);
        this.a = tgdVar;
    }

    public final void a(ls9 ls9Var) {
        tgd tgdVar = this.a;
        try {
            vo5 vo5Var = (vo5) ls9Var.b;
            zsf zsfVar = (zsf) tgdVar;
            Parcel R = zsfVar.R();
            csd.c(R, vo5Var);
            zsfVar.V(R, 18);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof cp6)) {
            return false;
        }
        try {
            tgd tgdVar = this.a;
            tgd tgdVar2 = ((cp6) obj).a;
            zsf zsfVar = (zsf) tgdVar;
            Parcel R = zsfVar.R();
            csd.c(R, tgdVar2);
            Parcel Q = zsfVar.Q(R, 16);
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
            zsf zsfVar = (zsf) this.a;
            Parcel Q = zsfVar.Q(zsfVar.R(), 17);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            h7d.k(e);
            return 0;
        }
    }
}
