// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class h77 implements cw2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kq b;
    public final /* synthetic */ qh6 c;
    public final /* synthetic */ t07 d;

    public /* synthetic */ h77(kq kqVar, qh6 qh6Var, t07 t07Var, byte b) {
        this.a = b;
        this.b = kqVar;
        this.c = qh6Var;
        this.d = t07Var;
    }

    @Override // cw2
    public final void accept(Object obj) {
        byte b = this.a;
        t07 t07Var = this.d;
        qh6 qh6Var = this.c;
        kq kqVar = this.b;
        j77 j77Var = (j77) obj;
        switch (b) {
            case 0:
                j77Var.u(kqVar.b, (f77) kqVar.c, qh6Var, t07Var);
                break;
            default:
                j77Var.s(kqVar.b, (f77) kqVar.c, qh6Var, t07Var);
                break;
        }
    }
}
