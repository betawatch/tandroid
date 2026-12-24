// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class hk2 {
    public final lff a;

    public hk2(lff lffVar) {
        saf.h(lffVar);
        this.a = lffVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hk2)) {
            return false;
        }
        try {
            lff lffVar = this.a;
            lff lffVar2 = ((hk2) obj).a;
            r5f r5fVar = (r5f) lffVar;
            Parcel R = r5fVar.R();
            xzd.c(R, lffVar2);
            Parcel Q = r5fVar.Q(R, 17);
            boolean z = Q.readInt() != 0;
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            hed.f(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            r5f r5fVar = (r5f) this.a;
            Parcel Q = r5fVar.Q(r5fVar.R(), 18);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            hed.f(e);
            return 0;
        }
    }
}
