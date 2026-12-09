// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class hjd {
    public final /* synthetic */ xe1 a;

    public hjd(xe1 xe1Var) {
        this.a = xe1Var;
    }

    public final void a() {
        xe1 xe1Var = this.a;
        dmd dmdVar = xe1Var.e;
        if (dmdVar != null) {
            try {
                yh9 yh9Var = xe1Var.j;
                if (yh9Var != null) {
                    yh9Var.u();
                }
                sld sldVar = (sld) dmdVar;
                Parcel R = sldVar.R();
                int i = fud.a;
                R.writeInt(0);
                sldVar.V(R, 1);
            } catch (RemoteException e) {
                xe1.m.a(e, "Unable to call %s on %s.", "onConnected", dmd.class.getSimpleName());
            }
            awd awdVar = xe1Var.l;
            if (awdVar != null) {
                ao2.L((ao2) awdVar.b, new tvf(new qm8(3)));
            }
        }
    }
}
