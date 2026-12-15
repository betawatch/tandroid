// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hl6 implements vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ no6 b;

    public /* synthetic */ hl6(no6 no6Var, byte b) {
        this.a = b;
        this.b = no6Var;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        no6 no6Var = this.b;
        switch (b) {
            case 0:
                no6Var.b[no6Var.a].d();
                no6Var.z1(true, true);
                break;
            default:
                no6Var.o0 = true;
                if (no6Var.a != 0) {
                    no6Var.L1(0, true, null, true);
                    break;
                }
                break;
        }
    }
}
