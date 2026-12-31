// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class uh4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oh4 b;

    public /* synthetic */ uh4(oh4 oh4Var, byte b) {
        this.a = b;
        this.b = oh4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oh4 oh4Var = this.b;
        switch (b) {
            case 0:
                oh4Var.b();
                break;
            case 1:
                oh4Var.a();
                break;
            default:
                oxb oxbVar = oh4Var.H;
                switch (oh4Var.I) {
                    case 0:
                        ph4 ph4Var = (ph4) ((i93) oh4Var.J).e;
                        ph4Var.T1.remove(oxbVar);
                        ph4Var.X0();
                        ph4Var.Y0(true);
                        break;
                    default:
                        ((yh4) ((f81) oh4Var.J).f).y0(oxbVar);
                        break;
                }
        }
    }
}
