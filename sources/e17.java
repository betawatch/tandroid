// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class e17 implements s17 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t17 b;
    public final /* synthetic */ long c;

    public /* synthetic */ e17(t17 t17Var, long j, byte b) {
        this.a = b;
        this.b = t17Var;
        this.c = j;
    }

    @Override // s17
    public final void a(a07 a07Var) {
        byte b = this.a;
        long j = this.c;
        t17 t17Var = this.b;
        switch (b) {
            case 0:
                b17 b17Var = t17Var.j;
                b17Var.t();
                b17Var.t.W((int) j);
                break;
            default:
                b17 b17Var2 = t17Var.j;
                b17Var2.t();
                b17Var2.t.d(j);
                break;
        }
    }
}
