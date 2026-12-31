// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class jp6 {
    public final djg a;

    public jp6(djg djgVar) {
        z6i.h(djgVar);
        this.a = djgVar;
    }

    public final void a(tm6 tm6Var) {
        djg djgVar = this.a;
        try {
            jo5 jo5Var = (jo5) tm6Var.b;
            wui wuiVar = (wui) djgVar;
            Parcel R = wuiVar.R();
            hug.c(R, jo5Var);
            wuiVar.V(R, 18);
        } catch (RemoteException e) {
            scg.j(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof jp6)) {
            return false;
        }
        try {
            djg djgVar = this.a;
            djg djgVar2 = ((jp6) obj).a;
            wui wuiVar = (wui) djgVar;
            Parcel R = wuiVar.R();
            hug.c(R, djgVar2);
            Parcel Q = wuiVar.Q(R, 16);
            boolean z = Q.readInt() != 0;
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            scg.j(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            wui wuiVar = (wui) this.a;
            Parcel Q = wuiVar.Q(wuiVar.R(), 17);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            scg.j(e);
            return 0;
        }
    }
}
