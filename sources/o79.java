// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class o79 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xp0 b;
    public final /* synthetic */ d79 c;

    public /* synthetic */ o79(xp0 xp0Var, d79 d79Var, byte b) {
        this.a = b;
        this.b = xp0Var;
        this.c = d79Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d79 d79Var = this.c;
        xp0 xp0Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new o79(xp0Var, d79Var, (byte) 1));
                break;
            default:
                xp0Var.removeView(d79Var);
                break;
        }
    }
}
