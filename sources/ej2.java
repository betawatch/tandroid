// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ej2 {
    public final i4f a;

    public ej2(i4f i4fVar) {
        hze.h(i4fVar);
        this.a = i4fVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ej2)) {
            return false;
        }
        try {
            i4f i4fVar = this.a;
            i4f i4fVar2 = ((ej2) obj).a;
            oue oueVar = (oue) i4fVar;
            Parcel R = oueVar.R();
            sod.c(R, i4fVar2);
            Parcel Q = oueVar.Q(R, 17);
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
            oue oueVar = (oue) this.a;
            Parcel Q = oueVar.Q(oueVar.R(), 18);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            w3d.k(e);
            return 0;
        }
    }
}
