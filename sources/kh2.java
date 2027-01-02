// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kh2 {
    public final l9i a;

    public kh2(l9i l9iVar) {
        c7i.h(l9iVar);
        this.a = l9iVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kh2)) {
            return false;
        }
        try {
            l9i l9iVar = this.a;
            l9i l9iVar2 = ((kh2) obj).a;
            qzh qzhVar = (qzh) l9iVar;
            Parcel R = qzhVar.R();
            aug.c(R, l9iVar2);
            Parcel Q = qzhVar.Q(R, 17);
            boolean z = Q.readInt() != 0;
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            tag.k(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            qzh qzhVar = (qzh) this.a;
            Parcel Q = qzhVar.Q(qzhVar.R(), 18);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            tag.k(e);
            return 0;
        }
    }
}
