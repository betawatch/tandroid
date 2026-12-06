// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class p27 implements d37 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e37 b;
    public final /* synthetic */ long c;

    public /* synthetic */ p27(e37 e37Var, long j, byte b) {
        this.a = b;
        this.b = e37Var;
        this.c = j;
    }

    @Override // d37
    public final void a(l17 l17Var) {
        byte b = this.a;
        long j = this.c;
        e37 e37Var = this.b;
        switch (b) {
            case 0:
                m27 m27Var = e37Var.j;
                m27Var.t();
                m27Var.t.W((int) j);
                break;
            default:
                m27 m27Var2 = e37Var.j;
                m27Var2.t();
                m27Var2.t.f(j);
                break;
        }
    }
}
