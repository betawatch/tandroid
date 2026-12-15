// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class b67 implements ew2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kq b;
    public final /* synthetic */ bh6 c;
    public final /* synthetic */ oz6 d;

    public /* synthetic */ b67(kq kqVar, bh6 bh6Var, oz6 oz6Var, byte b) {
        this.a = b;
        this.b = kqVar;
        this.c = bh6Var;
        this.d = oz6Var;
    }

    @Override // ew2
    public final void accept(Object obj) {
        byte b = this.a;
        oz6 oz6Var = this.d;
        bh6 bh6Var = this.c;
        kq kqVar = this.b;
        d67 d67Var = (d67) obj;
        switch (b) {
            case 0:
                d67Var.u(kqVar.b, (z57) kqVar.c, bh6Var, oz6Var);
                break;
            default:
                d67Var.s(kqVar.b, (z57) kqVar.c, bh6Var, oz6Var);
                break;
        }
    }
}
