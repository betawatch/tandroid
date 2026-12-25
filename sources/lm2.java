// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class lm2 {
    public final mnf a;

    public lm2(mnf mnfVar) {
        rjf.h(mnfVar);
        this.a = mnfVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof lm2)) {
            return false;
        }
        try {
            mnf mnfVar = this.a;
            mnf mnfVar2 = ((lm2) obj).a;
            tdf tdfVar = (tdf) mnfVar;
            Parcel R = tdfVar.R();
            a8e.c(R, mnfVar2);
            Parcel Q = tdfVar.Q(R, 17);
            boolean z = Q.readInt() != 0;
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            pod.k(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            tdf tdfVar = (tdf) this.a;
            Parcel Q = tdfVar.Q(tdfVar.R(), 18);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            pod.k(e);
            return 0;
        }
    }
}
