// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ts1 extends ey6 {
    public final /* synthetic */ zv1 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ts1(zv1 zv1Var, wr1 wr1Var, zr1 zr1Var) {
        super(wr1Var, zr1Var);
        this.x = zv1Var;
    }

    @Override // ey6
    public final void n(int i) {
        if (this.x.ob) {
            if (i == 0) {
                i = 1;
            } else if (i == 1) {
                i = 0;
            }
        }
        this.b = i;
    }
}
