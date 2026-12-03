// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class tgd {
    public final /* synthetic */ ne1 a;

    public tgd(ne1 ne1Var) {
        this.a = ne1Var;
    }

    public final void a() {
        ne1 ne1Var = this.a;
        pjd pjdVar = ne1Var.e;
        if (pjdVar != null) {
            try {
                ff9 ff9Var = ne1Var.j;
                if (ff9Var != null) {
                    ff9Var.u();
                }
                ejd ejdVar = (ejd) pjdVar;
                Parcel R = ejdVar.R();
                int i = srd.a;
                R.writeInt(0);
                ejdVar.V(R, 1);
            } catch (RemoteException e) {
                ne1.m.a(e, "Unable to call %s on %s.", "onConnected", pjd.class.getSimpleName());
            }
            mhe mheVar = ne1Var.l;
            if (mheVar != null) {
                sn2.L((sn2) mheVar.b, new etf(new vj8(3)));
            }
        }
    }
}
