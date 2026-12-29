// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class j77 implements ov2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wq b;
    public final /* synthetic */ ih6 c;
    public final /* synthetic */ y07 d;

    public /* synthetic */ j77(wq wqVar, ih6 ih6Var, y07 y07Var, byte b) {
        this.a = b;
        this.b = wqVar;
        this.c = ih6Var;
        this.d = y07Var;
    }

    @Override // ov2
    public final void accept(Object obj) {
        byte b = this.a;
        y07 y07Var = this.d;
        ih6 ih6Var = this.c;
        wq wqVar = this.b;
        l77 l77Var = (l77) obj;
        switch (b) {
            case 0:
                l77Var.u(wqVar.b, (h77) wqVar.c, ih6Var, y07Var);
                break;
            default:
                l77Var.s(wqVar.b, (h77) wqVar.c, ih6Var, y07Var);
                break;
        }
    }
}
