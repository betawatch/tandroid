// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class d47 implements q47 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r47 b;
    public final /* synthetic */ long c;

    public /* synthetic */ d47(r47 r47Var, long j, byte b) {
        this.a = b;
        this.b = r47Var;
        this.c = j;
    }

    @Override // q47
    public final void a(x27 x27Var) {
        byte b = this.a;
        long j = this.c;
        r47 r47Var = this.b;
        switch (b) {
            case 0:
                a47 a47Var = r47Var.j;
                a47Var.t();
                a47Var.t.W((int) j);
                break;
            default:
                a47 a47Var2 = r47Var.j;
                a47Var2.t();
                a47Var2.t.g(j);
                break;
        }
    }
}
