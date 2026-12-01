// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class f17 implements t17 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u17 b;
    public final /* synthetic */ long c;

    public /* synthetic */ f17(u17 u17Var, long j, byte b) {
        this.a = b;
        this.b = u17Var;
        this.c = j;
    }

    @Override // t17
    public final void a(b07 b07Var) {
        byte b = this.a;
        long j = this.c;
        u17 u17Var = this.b;
        switch (b) {
            case 0:
                c17 c17Var = u17Var.j;
                c17Var.t();
                c17Var.t.W((int) j);
                break;
            default:
                c17 c17Var2 = u17Var.j;
                c17Var2.t();
                c17Var2.t.d(j);
                break;
        }
    }
}
