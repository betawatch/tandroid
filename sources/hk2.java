// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class hk2 {
    public final acf a;

    public hk2(acf acfVar) {
        l7f.h(acfVar);
        this.a = acfVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hk2)) {
            return false;
        }
        try {
            acf acfVar = this.a;
            acf acfVar2 = ((hk2) obj).a;
            g2f g2fVar = (g2f) acfVar;
            Parcel R = g2fVar.R();
            lwd.c(R, acfVar2);
            Parcel Q = g2fVar.Q(R, 17);
            boolean z = Q.readInt() != 0;
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            zad.g(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            g2f g2fVar = (g2f) this.a;
            Parcel Q = g2fVar.Q(g2fVar.R(), 18);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            zad.g(e);
            return 0;
        }
    }
}
