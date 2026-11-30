// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class g07 implements u07 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v07 b;
    public final /* synthetic */ long c;

    public /* synthetic */ g07(v07 v07Var, long j, byte b) {
        this.a = b;
        this.b = v07Var;
        this.c = j;
    }

    @Override // u07
    public final void a(cz6 cz6Var) {
        byte b = this.a;
        long j = this.c;
        v07 v07Var = this.b;
        switch (b) {
            case 0:
                d07 d07Var = v07Var.j;
                d07Var.t();
                d07Var.t.W((int) j);
                break;
            default:
                d07 d07Var2 = v07Var.j;
                d07Var2.t();
                d07Var2.t.g(j);
                break;
        }
    }
}
