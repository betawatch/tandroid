// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r28 implements ed {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v28 b;

    public /* synthetic */ r28(v28 v28Var, byte b) {
        this.a = b;
        this.b = v28Var;
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        v28 v28Var = this.b;
        switch (b) {
            case 0:
                v28Var.c(true);
                v28Var.R.M1(null, 0, true);
                break;
            default:
                v28Var.c(true);
                v28Var.R.finishFragment();
                break;
        }
    }
}
