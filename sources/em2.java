// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class em2 {
    public final n6h a;

    public em2(n6h n6hVar) {
        t2h.h(n6hVar);
        this.a = n6hVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof em2)) {
            return false;
        }
        try {
            n6h n6hVar = this.a;
            n6h n6hVar2 = ((em2) obj).a;
            twg twgVar = (twg) n6hVar;
            Parcel R = twgVar.R();
            brf.c(R, n6hVar2);
            Parcel Q = twgVar.Q(R, 17);
            boolean z = Q.readInt() != 0;
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            j9f.j(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            twg twgVar = (twg) this.a;
            Parcel Q = twgVar.Q(twgVar.R(), 18);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            j9f.j(e);
            return 0;
        }
    }
}
