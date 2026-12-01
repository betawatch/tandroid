// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ufd {
    public final /* synthetic */ ae1 a;

    public ufd(ae1 ae1Var) {
        this.a = ae1Var;
    }

    public final void a() {
        ae1 ae1Var = this.a;
        qid qidVar = ae1Var.e;
        if (qidVar != null) {
            try {
                oe9 oe9Var = ae1Var.j;
                if (oe9Var != null) {
                    oe9Var.u();
                }
                fid fidVar = (fid) qidVar;
                Parcel R = fidVar.R();
                int i = sqd.a;
                R.writeInt(0);
                fidVar.V(R, 1);
            } catch (RemoteException e) {
                ae1.m.a(e, "Unable to call %s on %s.", "onConnected", qid.class.getSimpleName());
            }
            nsd nsdVar = ae1Var.l;
            if (nsdVar != null) {
                dn2.L((dn2) nsdVar.b, new esf(new dj8(3)));
            }
        }
    }
}
