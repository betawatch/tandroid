// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class r72 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv3 b;

    public /* synthetic */ r72(zv3 zv3Var, byte b) {
        this.a = b;
        this.b = zv3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zv3 zv3Var = this.b;
        switch (b) {
            case 0:
                yv3 yv3Var = zv3Var.d;
                yv3Var.requestFocus();
                pm.J3(yv3Var);
                break;
            default:
                pm.x1(zv3Var.d);
                break;
        }
    }
}
