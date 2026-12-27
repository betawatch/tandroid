// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jg8 implements ve {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ng8 b;

    public /* synthetic */ jg8(ng8 ng8Var, byte b) {
        this.a = b;
        this.b = ng8Var;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        ng8 ng8Var = this.b;
        switch (b) {
            case 0:
                ng8Var.c(true);
                ng8Var.U.V1(null, 0, true);
                break;
            default:
                ng8Var.c(true);
                ng8Var.U.finishFragment();
                break;
        }
    }
}
