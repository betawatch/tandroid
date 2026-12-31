// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class eh4 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yh4 b;

    public /* synthetic */ eh4(yh4 yh4Var, byte b) {
        this.a = b;
        this.b = yh4Var;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        yh4 yh4Var = this.b;
        switch (b) {
            case 0:
                yh4Var.finishFragment();
                break;
            case 1:
            case 3:
                yh4Var.z0((oxb) obj);
                break;
            case 2:
            default:
                yh4Var.y0((oxb) obj);
                break;
        }
    }
}
