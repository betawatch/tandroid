// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class o84 implements pc6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x84 b;

    public /* synthetic */ o84(x84 x84Var, byte b) {
        this.a = b;
        this.b = x84Var;
    }

    @Override // pc6
    public final void invoke(Object obj) {
        byte b = this.a;
        x84 x84Var = this.b;
        vm8 vm8Var = (vm8) obj;
        switch (b) {
            case 2:
                vm8Var.K(x84Var.P);
                break;
            default:
                vm8Var.C(x84Var.R);
                break;
        }
    }
}
