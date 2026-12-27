// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ku1 extends j97 {
    public final /* synthetic */ rx1 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku1(rx1 rx1Var, pt1 pt1Var, st1 st1Var) {
        super(pt1Var, st1Var);
        this.l = rx1Var;
    }

    @Override // j97
    public final void e(int i) {
        if (this.l.zb) {
            if (i == 0) {
                i = 1;
            } else if (i == 1) {
                i = 0;
            }
        }
        this.b = i;
    }
}
