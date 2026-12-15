// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class gld {
    public final /* synthetic */ af1 a;

    public gld(af1 af1Var) {
        this.a = af1Var;
    }

    public final void a() {
        af1 af1Var = this.a;
        cod codVar = af1Var.e;
        if (codVar != null) {
            try {
                xi9 xi9Var = af1Var.j;
                if (xi9Var != null) {
                    xi9Var.u();
                }
                rnd rndVar = (rnd) codVar;
                Parcel R = rndVar.R();
                int i = ewd.a;
                R.writeInt(0);
                rndVar.V(R, 1);
            } catch (RemoteException e) {
                af1.m.a(e, "Unable to call %s on %s.", "onConnected", cod.class.getSimpleName());
            }
            ejd ejdVar = af1Var.l;
            if (ejdVar != null) {
                mo2.L((mo2) ejdVar.b, new rxf(new mn8(3)));
            }
        }
    }
}
