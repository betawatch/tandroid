// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class eld {
    public final /* synthetic */ af1 a;

    public eld(af1 af1Var) {
        this.a = af1Var;
    }

    public final void a() {
        af1 af1Var = this.a;
        aod aodVar = af1Var.e;
        if (aodVar != null) {
            try {
                vi9 vi9Var = af1Var.j;
                if (vi9Var != null) {
                    vi9Var.u();
                }
                pnd pndVar = (pnd) aodVar;
                Parcel R = pndVar.R();
                int i = cwd.a;
                R.writeInt(0);
                pndVar.V(R, 1);
            } catch (RemoteException e) {
                af1.m.a(e, "Unable to call %s on %s.", "onConnected", aod.class.getSimpleName());
            }
            cjd cjdVar = af1Var.l;
            if (cjdVar != null) {
                mo2.L((mo2) cjdVar.b, new pxf(new kn8(3)));
            }
        }
    }
}
