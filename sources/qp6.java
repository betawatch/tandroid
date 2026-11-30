// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qp6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rp6 b;

    public /* synthetic */ qp6(rp6 rp6Var, byte b) {
        this.a = b;
        this.b = rp6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rp6 rp6Var = this.b;
        switch (b) {
            case 0:
                rp6Var.d();
                gl.d3(new qp6(rp6Var, (byte) 1));
                break;
            default:
                rp6Var.X = false;
                rp6Var.Y = false;
                rp6Var.Z = null;
                ArrayList arrayList = rp6Var.a0;
                rp6Var.a0 = null;
                if (arrayList != null) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((Runnable) arrayList.get(i)).run();
                    }
                    break;
                }
                break;
        }
    }
}
