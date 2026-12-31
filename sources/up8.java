// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class up8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xp8 b;

    public /* synthetic */ up8(xp8 xp8Var, byte b) {
        this.a = b;
        this.b = xp8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xp8 xp8Var = this.b;
        switch (b) {
            case 0:
                xp8Var.invalidate();
                break;
            default:
                d79 d79Var = xp8Var.L;
                d79Var.getAnimatedDrawable().J(0, true, false);
                d79Var.d();
                break;
        }
    }
}
