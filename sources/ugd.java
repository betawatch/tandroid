// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ugd {
    public final /* synthetic */ me1 a;

    public ugd(me1 me1Var) {
        this.a = me1Var;
    }

    public final void a() {
        me1 me1Var = this.a;
        qjd qjdVar = me1Var.e;
        if (qjdVar != null) {
            try {
                ff9 ff9Var = me1Var.j;
                if (ff9Var != null) {
                    ff9Var.u();
                }
                fjd fjdVar = (fjd) qjdVar;
                Parcel R = fjdVar.R();
                int i = trd.a;
                R.writeInt(0);
                fjdVar.V(R, 1);
            } catch (RemoteException e) {
                me1.m.a(e, "Unable to call %s on %s.", "onConnected", qjd.class.getSimpleName());
            }
            nhe nheVar = me1Var.l;
            if (nheVar != null) {
                rn2.L((rn2) nheVar.b, new ftf(new vj8(3)));
            }
        }
    }
}
