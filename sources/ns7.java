// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ns7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ws7 b;

    public /* synthetic */ ns7(ws7 ws7Var, byte b) {
        this.a = b;
        this.b = ws7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ws7 ws7Var = this.b;
        switch (b) {
            case 0:
            case 2:
                ws7Var.c();
                break;
            case 1:
                ws7Var.getClass();
                ws7Var.i = new ns7(ws7Var, (byte) 2);
                break;
            default:
                ws7Var.o();
                break;
        }
    }
}
