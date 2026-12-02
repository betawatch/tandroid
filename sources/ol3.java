// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ol3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pl3 b;

    public /* synthetic */ ol3(pl3 pl3Var, byte b) {
        this.a = b;
        this.b = pl3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pl3 pl3Var = this.b;
        switch (b) {
            case 0:
                pl3Var.c = false;
                pl3Var.b.run();
                ArrayList arrayList = pl3Var.h;
                if (arrayList.isEmpty() || System.currentTimeMillis() - pl3Var.f > 3600000) {
                    arrayList.clear();
                    pl3Var.e = false;
                    pl3Var.g = null;
                    pl3Var.a();
                    break;
                }
                break;
            default:
                pl3Var.i = false;
                break;
        }
    }
}
