// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class kw0 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xv3 b;

    public /* synthetic */ kw0(xv3 xv3Var, byte b) {
        this.a = b;
        this.b = xv3Var;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        xv3 xv3Var = this.b;
        switch (b) {
            case 0:
                pm.x1(xv3Var);
                pm.i3((Runnable) obj, 80L);
                break;
            default:
                xv3Var.I(((Integer) obj).intValue());
                break;
        }
    }
}
