// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j62 implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g72 b;
    public final /* synthetic */ int c;

    public /* synthetic */ j62(g72 g72Var, int i, byte b) {
        this.a = b;
        this.b = g72Var;
        this.c = i;
    }

    @Override // gfc
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.c;
        g72 g72Var = this.b;
        switch (b) {
            case 0:
                g72Var.g0(i, (bj8) obj);
                break;
            default:
                g72Var.g0(i, new gj8((String) obj));
                break;
        }
    }
}
