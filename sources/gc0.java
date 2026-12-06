// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class gc0 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rc0 b;

    public /* synthetic */ gc0(rc0 rc0Var, byte b) {
        this.a = b;
        this.b = rc0Var;
    }

    @Override // d6
    public final void b(int i) {
        byte b = this.a;
        rc0 rc0Var = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    rc0Var.i0();
                    break;
                }
                break;
            default:
                if (i == -1) {
                    rc0Var.i0();
                }
                if (i == 1) {
                    rc0Var.k0();
                    break;
                }
                break;
        }
    }
}
