// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class hk2 {
    public final ybf a;

    public hk2(ybf ybfVar) {
        j7f.h(ybfVar);
        this.a = ybfVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hk2)) {
            return false;
        }
        try {
            ybf ybfVar = this.a;
            ybf ybfVar2 = ((hk2) obj).a;
            e2f e2fVar = (e2f) ybfVar;
            Parcel R = e2fVar.R();
            jwd.c(R, ybfVar2);
            Parcel Q = e2fVar.Q(R, 17);
            boolean z = Q.readInt() != 0;
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            xad.g(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            e2f e2fVar = (e2f) this.a;
            Parcel Q = e2fVar.Q(e2fVar.R(), 18);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            xad.g(e);
            return 0;
        }
    }
}
