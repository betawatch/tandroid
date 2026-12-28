// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class g47 implements u47 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v47 b;
    public final /* synthetic */ long c;

    public /* synthetic */ g47(v47 v47Var, long j, byte b) {
        this.a = b;
        this.b = v47Var;
        this.c = j;
    }

    @Override // u47
    public final void a(c37 c37Var) {
        byte b = this.a;
        long j = this.c;
        v47 v47Var = this.b;
        switch (b) {
            case 0:
                d47 d47Var = v47Var.j;
                d47Var.t();
                d47Var.t.W((int) j);
                break;
            default:
                d47 d47Var2 = v47Var.j;
                d47Var2.t();
                d47Var2.t.d(j);
                break;
        }
    }
}
