// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class pa7 implements db7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eb7 b;
    public final /* synthetic */ long c;

    public /* synthetic */ pa7(eb7 eb7Var, long j, byte b) {
        this.a = b;
        this.b = eb7Var;
        this.c = j;
    }

    @Override // db7
    public final void a(l97 l97Var) {
        byte b = this.a;
        long j = this.c;
        eb7 eb7Var = this.b;
        switch (b) {
            case 0:
                ma7 ma7Var = eb7Var.j;
                ma7Var.t();
                ma7Var.t.W((int) j);
                break;
            default:
                ma7 ma7Var2 = eb7Var.j;
                ma7Var2.t();
                ma7Var2.t.c(j);
                break;
        }
    }
}
