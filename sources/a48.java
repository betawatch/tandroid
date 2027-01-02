// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class a48 implements te {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e48 b;

    public /* synthetic */ a48(e48 e48Var, byte b) {
        this.a = b;
        this.b = e48Var;
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        e48 e48Var = this.b;
        switch (b) {
            case 0:
                e48Var.c(true);
                e48Var.U.V1(null, 0, true);
                break;
            default:
                e48Var.c(true);
                e48Var.U.finishFragment();
                break;
        }
    }
}
