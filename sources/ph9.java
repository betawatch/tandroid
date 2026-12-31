// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ph9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ th9 b;

    public /* synthetic */ ph9(th9 th9Var, byte b) {
        this.a = b;
        this.b = th9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        th9 th9Var = this.b;
        switch (b) {
            case 0:
                th9Var.U0();
                break;
            default:
                th9Var.g2.O(true);
                pm.i3(new ph9(th9Var, (byte) 0), 150L);
                break;
        }
    }
}
