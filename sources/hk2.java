// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class hk2 {
    public final kff a;

    public hk2(kff kffVar) {
        raf.h(kffVar);
        this.a = kffVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hk2)) {
            return false;
        }
        try {
            kff kffVar = this.a;
            kff kffVar2 = ((hk2) obj).a;
            q5f q5fVar = (q5f) kffVar;
            Parcel R = q5fVar.R();
            xzd.c(R, kffVar2);
            Parcel Q = q5fVar.Q(R, 17);
            boolean z = Q.readInt() != 0;
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            hed.g(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            q5f q5fVar = (q5f) this.a;
            Parcel Q = q5fVar.Q(q5fVar.R(), 18);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            hed.g(e);
            return 0;
        }
    }
}
