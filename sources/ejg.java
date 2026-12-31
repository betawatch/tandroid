// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ejg {
    public final /* synthetic */ oe1 a;

    public ejg(oe1 oe1Var) {
        this.a = oe1Var;
    }

    public final void a() {
        oe1 oe1Var = this.a;
        xlg xlgVar = oe1Var.e;
        if (xlgVar != null) {
            try {
                ie9 ie9Var = oe1Var.j;
                if (ie9Var != null) {
                    ie9Var.u();
                }
                mlg mlgVar = (mlg) xlgVar;
                Parcel R = mlgVar.R();
                int i = ytg.a;
                R.writeInt(0);
                mlgVar.V(R, 1);
            } catch (RemoteException e) {
                oe1.m.a(e, "Unable to call %s on %s.", "onConnected", xlg.class.getSimpleName());
            }
            ina inaVar = oe1Var.l;
            if (inaVar != null) {
                hm2.Q((hm2) inaVar.b, new cvi(new yj8(3)));
            }
        }
    }
}
