// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class jo6 {
    public final tfd a;

    public jo6(tfd tfdVar) {
        w1f.h(tfdVar);
        this.a = tfdVar;
    }

    public final void a(tr9 tr9Var) {
        tfd tfdVar = this.a;
        try {
            bo5 bo5Var = (bo5) tr9Var.b;
            yrf yrfVar = (yrf) tfdVar;
            Parcel R = yrfVar.R();
            brd.c(R, bo5Var);
            yrfVar.V(R, 18);
        } catch (RemoteException e) {
            s5d.k(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof jo6)) {
            return false;
        }
        try {
            tfd tfdVar = this.a;
            tfd tfdVar2 = ((jo6) obj).a;
            yrf yrfVar = (yrf) tfdVar;
            Parcel R = yrfVar.R();
            brd.c(R, tfdVar2);
            Parcel Q = yrfVar.Q(R, 16);
            boolean z = Q.readInt() != 0;
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            s5d.k(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            yrf yrfVar = (yrf) this.a;
            Parcel Q = yrfVar.Q(yrfVar.R(), 17);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            s5d.k(e);
            return 0;
        }
    }
}
