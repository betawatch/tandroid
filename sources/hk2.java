// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class hk2 {
    public final obf a;

    public hk2(obf obfVar) {
        z6f.h(obfVar);
        this.a = obfVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hk2)) {
            return false;
        }
        try {
            obf obfVar = this.a;
            obf obfVar2 = ((hk2) obj).a;
            u1f u1fVar = (u1f) obfVar;
            Parcel R = u1fVar.R();
            zvd.c(R, obfVar2);
            Parcel Q = u1fVar.Q(R, 17);
            boolean z = Q.readInt() != 0;
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            oad.g(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            u1f u1fVar = (u1f) this.a;
            Parcel Q = u1fVar.Q(u1fVar.R(), 18);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            oad.g(e);
            return 0;
        }
    }
}
