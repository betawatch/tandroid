// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class oid {
    public final /* synthetic */ se1 a;

    public oid(se1 se1Var) {
        this.a = se1Var;
    }

    public final void a() {
        se1 se1Var = this.a;
        kld kldVar = se1Var.e;
        if (kldVar != null) {
            try {
                vg9 vg9Var = se1Var.j;
                if (vg9Var != null) {
                    vg9Var.u();
                }
                zkd zkdVar = (zkd) kldVar;
                Parcel R = zkdVar.R();
                int i = ntd.a;
                R.writeInt(0);
                zkdVar.V(R, 1);
            } catch (RemoteException e) {
                se1.m.a(e, "Unable to call %s on %s.", "onConnected", kld.class.getSimpleName());
            }
            hje hjeVar = se1Var.l;
            if (hjeVar != null) {
                vn2.L((vn2) hjeVar.b, new avf(new jl8(3)));
            }
        }
    }
}
