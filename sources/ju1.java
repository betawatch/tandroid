// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ju1 extends v87 {
    public final /* synthetic */ qx1 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ju1(qx1 qx1Var, ot1 ot1Var, rt1 rt1Var) {
        super(ot1Var, rt1Var);
        this.l = qx1Var;
    }

    @Override // v87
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
