// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class mj2 {
    public final p7f a;

    public mj2(p7f p7fVar) {
        u2f.h(p7fVar);
        this.a = p7fVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof mj2)) {
            return false;
        }
        try {
            p7f p7fVar = this.a;
            p7f p7fVar2 = ((mj2) obj).a;
            vxe vxeVar = (vxe) p7fVar;
            Parcel R = vxeVar.R();
            bsd.c(R, p7fVar2);
            Parcel Q = vxeVar.Q(R, 17);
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
            vxe vxeVar = (vxe) this.a;
            Parcel Q = vxeVar.Q(vxeVar.R(), 18);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            g7d.k(e);
            return 0;
        }
    }
}
