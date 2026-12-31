// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class m96 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p96 b;

    public /* synthetic */ m96(p96 p96Var, byte b) {
        this.a = b;
        this.b = p96Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p96 p96Var = this.b;
        switch (b) {
            case 0:
                p96Var.b();
                break;
            case 1:
                p96Var.v(new wzf(), false);
                break;
            default:
                p96Var.c();
                break;
        }
    }
}
