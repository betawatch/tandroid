// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class mj2 {
    public final f9f a;

    public mj2(f9f f9fVar) {
        n4f.h(f9fVar);
        this.a = f9fVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof mj2)) {
            return false;
        }
        try {
            f9f f9fVar = this.a;
            f9f f9fVar2 = ((mj2) obj).a;
            mze mzeVar = (mze) f9fVar;
            Parcel R = mzeVar.R();
            rtd.c(R, f9fVar2);
            Parcel Q = mzeVar.Q(R, 17);
            boolean z = Q.readInt() != 0;
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            b8d.j(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            mze mzeVar = (mze) this.a;
            Parcel Q = mzeVar.Q(mzeVar.R(), 18);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            b8d.j(e);
            return 0;
        }
    }
}
