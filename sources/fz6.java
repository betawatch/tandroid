// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class fz6 implements tz6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uz6 b;
    public final /* synthetic */ long c;

    public /* synthetic */ fz6(uz6 uz6Var, long j, byte b) {
        this.a = b;
        this.b = uz6Var;
        this.c = j;
    }

    @Override // tz6
    public final void a(by6 by6Var) {
        byte b = this.a;
        long j = this.c;
        uz6 uz6Var = this.b;
        switch (b) {
            case 0:
                cz6 cz6Var = uz6Var.j;
                cz6Var.t();
                cz6Var.t.W((int) j);
                break;
            default:
                cz6 cz6Var2 = uz6Var.j;
                cz6Var2.t();
                cz6Var2.t.g(j);
                break;
        }
    }
}
