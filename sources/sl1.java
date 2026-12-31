// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class sl1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wl1 b;

    public /* synthetic */ sl1(wl1 wl1Var, byte b) {
        this.a = b;
        this.b = wl1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wl1 wl1Var = this.b;
        switch (b) {
            case 0:
                tl1 tl1Var = wl1Var.o0;
                if (tl1Var != null) {
                    tl1Var.J0(wl1Var);
                    break;
                }
                break;
            default:
                wl1Var.requestLayout();
                break;
        }
    }
}
