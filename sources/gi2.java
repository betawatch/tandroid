// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class gi2 {
    public final o5f a;

    public gi2(o5f o5fVar) {
        r0f.h(o5fVar);
        this.a = o5fVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gi2)) {
            return false;
        }
        try {
            o5f o5fVar = this.a;
            o5f o5fVar2 = ((gi2) obj).a;
            vve vveVar = (vve) o5fVar;
            Parcel R = vveVar.R();
            ypd.c(R, o5fVar2);
            Parcel Q = vveVar.Q(R, 17);
            boolean z = Q.readInt() != 0;
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            p4d.k(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            vve vveVar = (vve) this.a;
            Parcel Q = vveVar.Q(vveVar.R(), 18);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            p4d.k(e);
            return 0;
        }
    }
}
