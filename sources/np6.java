// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class np6 {
    public final hid a;

    public np6(hid hidVar) {
        n4f.h(hidVar);
        this.a = hidVar;
    }

    public final void a(qt9 qt9Var) {
        hid hidVar = this.a;
        try {
            dp5 dp5Var = (dp5) qt9Var.b;
            ouf oufVar = (ouf) hidVar;
            Parcel R = oufVar.R();
            rtd.c(R, dp5Var);
            oufVar.V(R, 18);
        } catch (RemoteException e) {
            b8d.j(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof np6)) {
            return false;
        }
        try {
            hid hidVar = this.a;
            hid hidVar2 = ((np6) obj).a;
            ouf oufVar = (ouf) hidVar;
            Parcel R = oufVar.R();
            rtd.c(R, hidVar2);
            Parcel Q = oufVar.Q(R, 16);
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
            ouf oufVar = (ouf) this.a;
            Parcel Q = oufVar.Q(oufVar.R(), 17);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            b8d.j(e);
            return 0;
        }
    }
}
