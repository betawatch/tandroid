// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class iid {
    public final /* synthetic */ ne1 a;

    public iid(ne1 ne1Var) {
        this.a = ne1Var;
    }

    public final void a() {
        ne1 ne1Var = this.a;
        fld fldVar = ne1Var.e;
        if (fldVar != null) {
            try {
                kg9 kg9Var = ne1Var.j;
                if (kg9Var != null) {
                    kg9Var.u();
                }
                ukd ukdVar = (ukd) fldVar;
                Parcel R = ukdVar.R();
                int i = itd.a;
                R.writeInt(0);
                ukdVar.V(R, 1);
            } catch (RemoteException e) {
                ne1.m.a(e, "Unable to call %s on %s.", "onConnected", fld.class.getSimpleName());
            }
            hkd hkdVar = ne1Var.l;
            if (hkdVar != null) {
                rn2.L((rn2) hkdVar.b, new uuf(new cl8(3)));
            }
        }
    }
}
