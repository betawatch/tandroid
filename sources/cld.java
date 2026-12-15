// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class cld {
    public final /* synthetic */ af1 a;

    public cld(af1 af1Var) {
        this.a = af1Var;
    }

    public final void a() {
        af1 af1Var = this.a;
        ynd yndVar = af1Var.e;
        if (yndVar != null) {
            try {
                ui9 ui9Var = af1Var.j;
                if (ui9Var != null) {
                    ui9Var.u();
                }
                nnd nndVar = (nnd) yndVar;
                Parcel R = nndVar.R();
                int i = awd.a;
                R.writeInt(0);
                nndVar.V(R, 1);
            } catch (RemoteException e) {
                af1.m.a(e, "Unable to call %s on %s.", "onConnected", ynd.class.getSimpleName());
            }
            ajd ajdVar = af1Var.l;
            if (ajdVar != null) {
                mo2.L((mo2) ajdVar.b, new nxf(new jn8(3)));
            }
        }
    }
}
