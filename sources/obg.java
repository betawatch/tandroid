// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class obg {
    public final /* synthetic */ df1 a;

    public obg(df1 df1Var) {
        this.a = df1Var;
    }

    public final void a() {
        df1 df1Var = this.a;
        ieg iegVar = df1Var.e;
        if (iegVar != null) {
            try {
                sj9 sj9Var = df1Var.j;
                if (sj9Var != null) {
                    sj9Var.u();
                }
                xdg xdgVar = (xdg) iegVar;
                Parcel R = xdgVar.R();
                int i = jmg.a;
                R.writeInt(0);
                xdgVar.V(R, 1);
            } catch (RemoteException e) {
                df1.m.a(e, "Unable to call %s on %s.", "onConnected", ieg.class.getSimpleName());
            }
            q8b q8bVar = df1Var.l;
            if (q8bVar != null) {
                vn2.O((vn2) q8bVar.b, new rni(new so8(3)));
            }
        }
    }
}
