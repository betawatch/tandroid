// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class tp0 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zp0 b;

    public /* synthetic */ tp0(zp0 zp0Var, byte b) {
        this.a = b;
        this.b = zp0Var;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        zp0 zp0Var = this.b;
        switch (b) {
            case 0:
                zp0Var.Y = (vh1) obj;
                break;
            default:
                pm.h3(new e20(zp0Var, (osd) obj, (byte) 17));
                break;
        }
    }
}
