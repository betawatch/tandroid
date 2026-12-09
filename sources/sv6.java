// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class sv6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dy6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;

    public /* synthetic */ sv6(dy6 dy6Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = dy6Var;
        this.c = z;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        dy6 dy6Var = this.b;
        switch (b) {
            case 0:
                dy6Var.r0[z ? 1 : 0] = i;
                break;
            default:
                dy6Var.x0[z ? 1 : 0] = false;
                dy6Var.y0[z ? 1 : 0] = true;
                dy6Var.r0[z ? 1 : 0] = i;
                break;
        }
    }
}
