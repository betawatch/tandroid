// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class g47 implements t47 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u47 b;
    public final /* synthetic */ long c;

    public /* synthetic */ g47(u47 u47Var, long j, byte b) {
        this.a = b;
        this.b = u47Var;
        this.c = j;
    }

    @Override // t47
    public final void a(a37 a37Var) {
        byte b = this.a;
        long j = this.c;
        u47 u47Var = this.b;
        switch (b) {
            case 0:
                d47 d47Var = u47Var.j;
                d47Var.t();
                d47Var.t.W((int) j);
                break;
            default:
                d47 d47Var2 = u47Var.j;
                d47Var2.t();
                d47Var2.t.g(j);
                break;
        }
    }
}
