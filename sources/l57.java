// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class l57 implements y57 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z57 b;
    public final /* synthetic */ long c;

    public /* synthetic */ l57(z57 z57Var, long j, byte b) {
        this.a = b;
        this.b = z57Var;
        this.c = j;
    }

    @Override // y57
    public final void a(g47 g47Var) {
        byte b = this.a;
        long j = this.c;
        z57 z57Var = this.b;
        switch (b) {
            case 0:
                i57 i57Var = z57Var.j;
                i57Var.t();
                i57Var.t.W((int) j);
                break;
            default:
                i57 i57Var2 = z57Var.j;
                i57Var2.t();
                i57Var2.t.d(j);
                break;
        }
    }
}
