// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class pu1 extends c97 {
    public final /* synthetic */ wx1 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu1(wx1 wx1Var, tt1 tt1Var, wt1 wt1Var) {
        super(tt1Var, wt1Var);
        this.l = wx1Var;
    }

    @Override // c97
    public final void e(int i) {
        if (this.l.yb) {
            if (i == 0) {
                i = 1;
            } else if (i == 1) {
                i = 0;
            }
        }
        this.b = i;
    }
}
