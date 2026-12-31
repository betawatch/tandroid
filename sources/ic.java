// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ic implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lc b;

    public /* synthetic */ ic(lc lcVar, byte b) {
        this.a = b;
        this.b = lcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lc lcVar = this.b;
        switch (b) {
            case 0:
                lcVar.V0();
                break;
            default:
                zv3 zv3Var = lcVar.f2;
                zv3Var.d.requestFocus();
                pm.J3(zv3Var.d);
                break;
        }
    }
}
