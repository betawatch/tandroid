// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hk6 implements vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nn6 b;

    public /* synthetic */ hk6(nn6 nn6Var, byte b) {
        this.a = b;
        this.b = nn6Var;
    }

    @Override // vd
    public final void m(de deVar, int i) {
        byte b = this.a;
        nn6 nn6Var = this.b;
        switch (b) {
            case 0:
                nn6Var.b[nn6Var.a].d();
                nn6Var.y1(true, true);
                break;
            default:
                nn6Var.o0 = true;
                if (nn6Var.a != 0) {
                    nn6Var.K1(0, true, null, true);
                    break;
                }
                break;
        }
    }
}
