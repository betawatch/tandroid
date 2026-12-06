// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class rj2 {
    public final k9f a;

    public rj2(k9f k9fVar) {
        r4f.h(k9fVar);
        this.a = k9fVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof rj2)) {
            return false;
        }
        try {
            k9f k9fVar = this.a;
            k9f k9fVar2 = ((rj2) obj).a;
            qze qzeVar = (qze) k9fVar;
            Parcel R = qzeVar.R();
            wtd.c(R, k9fVar2);
            Parcel Q = qzeVar.Q(R, 17);
            boolean z = Q.readInt() != 0;
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            i8d.j(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            qze qzeVar = (qze) this.a;
            Parcel Q = qzeVar.Q(qzeVar.R(), 18);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            i8d.j(e);
            return 0;
        }
    }
}
