// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ohf {
    public final /* synthetic */ lg1 a;

    public ohf(lg1 lg1Var) {
        this.a = lg1Var;
    }

    public final void a() {
        lg1 lg1Var = this.a;
        hkf hkfVar = lg1Var.e;
        if (hkfVar != null) {
            try {
                fr9 fr9Var = lg1Var.j;
                if (fr9Var != null) {
                    fr9Var.u();
                }
                wjf wjfVar = (wjf) hkfVar;
                Parcel R = wjfVar.R();
                int i = hsf.a;
                R.writeInt(0);
                wjfVar.V(R, 1);
            } catch (RemoteException e) {
                lg1.m.a(e, "Unable to call %s on %s.", "onConnected", hkf.class.getSimpleName());
            }
            tee teeVar = lg1Var.l;
            if (teeVar != null) {
                jq2.K((jq2) teeVar.b, new qth(new kv8(3)));
            }
        }
    }
}
