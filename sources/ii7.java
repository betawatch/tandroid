// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ii7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ri7 b;

    public /* synthetic */ ii7(ri7 ri7Var, byte b) {
        this.a = b;
        this.b = ri7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ri7 ri7Var = this.b;
        switch (b) {
            case 0:
                boolean z = ri7Var.g0.d.r;
                cw cwVar = ri7Var.f;
                if (!z) {
                    cwVar.D0(cwVar.computeVerticalScrollRange() - (cwVar.computeVerticalScrollExtent() + cwVar.computeVerticalScrollOffset()), e38.Y3, ye2.V);
                    break;
                } else {
                    cwVar.D0(-cwVar.computeVerticalScrollOffset(), e38.Y3, ye2.V);
                    break;
                }
            default:
                ri7Var.g(true, false);
                break;
        }
    }
}
