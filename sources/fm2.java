// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fm2 {
    public final c8h a;

    public fm2(c8h c8hVar) {
        g4h.h(c8hVar);
        this.a = c8hVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fm2)) {
            return false;
        }
        try {
            c8h c8hVar = this.a;
            c8h c8hVar2 = ((fm2) obj).a;
            iyg iygVar = (iyg) c8hVar;
            Parcel R = iygVar.R();
            qsf.c(R, c8hVar2);
            Parcel Q = iygVar.Q(R, 17);
            boolean z = Q.readInt() != 0;
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            yaf.j(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            iyg iygVar = (iyg) this.a;
            Parcel Q = iygVar.Q(iygVar.R(), 18);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            yaf.j(e);
            return 0;
        }
    }
}
