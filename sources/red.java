// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class red {
    public final /* synthetic */ od1 a;

    public red(od1 od1Var) {
        this.a = od1Var;
    }

    public final void a() {
        od1 od1Var = this.a;
        nhd nhdVar = od1Var.e;
        if (nhdVar != null) {
            try {
                kd9 kd9Var = od1Var.j;
                if (kd9Var != null) {
                    kd9Var.u();
                }
                chd chdVar = (chd) nhdVar;
                Parcel R = chdVar.R();
                int i = ppd.a;
                R.writeInt(0);
                chdVar.V(R, 1);
            } catch (RemoteException e) {
                od1.m.a(e, "Unable to call %s on %s.", "onConnected", nhd.class.getSimpleName());
            }
            a8e a8eVar = od1Var.l;
            if (a8eVar != null) {
                km2.K((km2) a8eVar.b, new crf(new zh8(3)));
            }
        }
    }
}
