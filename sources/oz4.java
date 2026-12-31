// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class oz4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xz4 b;

    public /* synthetic */ oz4(xz4 xz4Var, byte b) {
        this.a = b;
        this.b = xz4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xz4 xz4Var = this.b;
        switch (b) {
            case 0:
                xz4Var.n.setVisibility(8);
                break;
            case 1:
                if (!xz4Var.B) {
                    xz4Var.o.setVisibility(8);
                    break;
                }
                break;
            case 2:
                xz4Var.b.presentFragment(new n2b());
                break;
            case 3:
                xz4Var.b.presentFragment(new zoe());
                break;
            case 4:
                if (!xz4Var.A) {
                    xz4Var.i.setVisibility(8);
                }
                ((uh9) xz4Var.f.b).B0();
                break;
            default:
                xz4Var.f();
                break;
        }
    }
}
