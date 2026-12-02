// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qr6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rr6 b;

    public /* synthetic */ qr6(rr6 rr6Var, byte b) {
        this.a = b;
        this.b = rr6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rr6 rr6Var = this.b;
        switch (b) {
            case 0:
                rr6Var.d();
                gl.d3(new qr6(rr6Var, (byte) 1));
                break;
            default:
                rr6Var.X = false;
                rr6Var.Y = false;
                rr6Var.Z = null;
                ArrayList arrayList = rr6Var.a0;
                rr6Var.a0 = null;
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
