// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ro8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uo8 b;

    public /* synthetic */ ro8(uo8 uo8Var, byte b) {
        this.a = b;
        this.b = uo8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uo8 uo8Var = this.b;
        switch (b) {
            case 0:
                uo8Var.a(true);
                break;
            default:
                uo8Var.d();
                break;
        }
    }
}
