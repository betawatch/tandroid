// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class h47 implements u47 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v47 b;
    public final /* synthetic */ long c;

    public /* synthetic */ h47(v47 v47Var, long j, byte b) {
        this.a = b;
        this.b = v47Var;
        this.c = j;
    }

    @Override // u47
    public final void a(b37 b37Var) {
        byte b = this.a;
        long j = this.c;
        v47 v47Var = this.b;
        switch (b) {
            case 0:
                e47 e47Var = v47Var.j;
                e47Var.t();
                e47Var.t.W((int) j);
                break;
            default:
                e47 e47Var2 = v47Var.j;
                e47Var2.t();
                e47Var2.t.g(j);
                break;
        }
    }
}
