// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class nc5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ pc5 c;
    public final /* synthetic */ or7 d;

    public /* synthetic */ nc5(boolean[] zArr, pc5 pc5Var, or7 or7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = pc5Var;
        this.d = or7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        or7 or7Var = this.d;
        pc5 pc5Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (!pc5Var.m) {
                        or7Var.dismiss();
                        break;
                    } else {
                        nm.i3(this, 1000L);
                        break;
                    }
                }
                break;
            default:
                if (!zArr[0]) {
                    if (!pc5Var.m) {
                        or7Var.dismiss();
                        break;
                    } else {
                        nm.i3(this, 1000L);
                        break;
                    }
                }
                break;
        }
    }
}
