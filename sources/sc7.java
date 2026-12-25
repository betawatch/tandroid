// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class sc7 implements ly2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lr b;
    public final /* synthetic */ on6 c;
    public final /* synthetic */ h67 d;

    public /* synthetic */ sc7(lr lrVar, on6 on6Var, h67 h67Var, byte b) {
        this.a = b;
        this.b = lrVar;
        this.c = on6Var;
        this.d = h67Var;
    }

    @Override // ly2
    public final void accept(Object obj) {
        byte b = this.a;
        h67 h67Var = this.d;
        on6 on6Var = this.c;
        lr lrVar = this.b;
        uc7 uc7Var = (uc7) obj;
        switch (b) {
            case 0:
                uc7Var.v(lrVar.b, (qc7) lrVar.c, on6Var, h67Var);
                break;
            default:
                uc7Var.t(lrVar.b, (qc7) lrVar.c, on6Var, h67Var);
                break;
        }
    }
}
