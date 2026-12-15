// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class hk2 {
    public final ccf a;

    public hk2(ccf ccfVar) {
        n7f.h(ccfVar);
        this.a = ccfVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hk2)) {
            return false;
        }
        try {
            ccf ccfVar = this.a;
            ccf ccfVar2 = ((hk2) obj).a;
            i2f i2fVar = (i2f) ccfVar;
            Parcel R = i2fVar.R();
            nwd.c(R, ccfVar2);
            Parcel Q = i2fVar.Q(R, 17);
            boolean z = Q.readInt() != 0;
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            bbd.g(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            i2f i2fVar = (i2f) this.a;
            Parcel Q = i2fVar.Q(i2fVar.R(), 18);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            bbd.g(e);
            return 0;
        }
    }
}
