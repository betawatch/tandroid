// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class rj2 {
    public final jyh a;

    public rj2(jyh jyhVar) {
        dvh.h(jyhVar);
        this.a = jyhVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof rj2)) {
            return false;
        }
        try {
            jyh jyhVar = this.a;
            jyh jyhVar2 = ((rj2) obj).a;
            poh pohVar = (poh) jyhVar;
            Parcel R = pohVar.R();
            yig.c(R, jyhVar2);
            Parcel Q = pohVar.Q(R, 17);
            boolean z = Q.readInt() != 0;
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            i1g.i(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            poh pohVar = (poh) this.a;
            Parcel Q = pohVar.Q(pohVar.R(), 18);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            i1g.i(e);
            return 0;
        }
    }
}
