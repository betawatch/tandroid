// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ct1 extends n17 {
    public final /* synthetic */ hw1 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ct1(hw1 hw1Var, fs1 fs1Var, is1 is1Var) {
        super(fs1Var, is1Var);
        this.l = hw1Var;
    }

    @Override // n17
    public final void e(int i) {
        if (this.l.tb) {
            if (i == 0) {
                i = 1;
            } else if (i == 1) {
                i = 0;
            }
        }
        this.b = i;
    }
}
