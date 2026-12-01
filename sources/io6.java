// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class io6 {
    public final ufd a;

    public io6(ufd ufdVar) {
        x1f.h(ufdVar);
        this.a = ufdVar;
    }

    public final void a(vr9 vr9Var) {
        ufd ufdVar = this.a;
        try {
            ao5 ao5Var = (ao5) vr9Var.b;
            zrf zrfVar = (zrf) ufdVar;
            Parcel R = zrfVar.R();
            crd.c(R, ao5Var);
            zrfVar.V(R, 18);
        } catch (RemoteException e) {
            u5d.k(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof io6)) {
            return false;
        }
        try {
            ufd ufdVar = this.a;
            ufd ufdVar2 = ((io6) obj).a;
            zrf zrfVar = (zrf) ufdVar;
            Parcel R = zrfVar.R();
            crd.c(R, ufdVar2);
            Parcel Q = zrfVar.Q(R, 16);
            boolean z = Q.readInt() != 0;
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            u5d.k(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            zrf zrfVar = (zrf) this.a;
            Parcel Q = zrfVar.Q(zrfVar.R(), 17);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            u5d.k(e);
            return 0;
        }
    }
}
