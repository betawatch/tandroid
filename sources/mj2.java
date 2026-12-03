// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class mj2 {
    public final q7f a;

    public mj2(q7f q7fVar) {
        v2f.h(q7fVar);
        this.a = q7fVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof mj2)) {
            return false;
        }
        try {
            q7f q7fVar = this.a;
            q7f q7fVar2 = ((mj2) obj).a;
            wxe wxeVar = (wxe) q7fVar;
            Parcel R = wxeVar.R();
            csd.c(R, q7fVar2);
            Parcel Q = wxeVar.Q(R, 17);
            boolean z = Q.readInt() != 0;
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            h7d.k(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            wxe wxeVar = (wxe) this.a;
            Parcel Q = wxeVar.Q(wxeVar.R(), 18);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            h7d.k(e);
            return 0;
        }
    }
}
