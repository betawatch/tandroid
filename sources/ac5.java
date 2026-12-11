// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ac5 extends xp {
    public final /* synthetic */ xe5 c;

    public ac5(xe5 xe5Var) {
        this.c = xe5Var;
    }

    @Override // xp
    public final int i(int i) {
        se5 se5Var;
        int i2;
        int i3;
        int i4 = xe5.q5 ? 6 : 2;
        if (xe5.r5 || i < (i2 = (se5Var = this.c.E1).H) || i >= (i3 = se5Var.I)) {
            return i4;
        }
        int i5 = i3 - i2;
        int i6 = (i != i3 - 1 || (!xe5.q5 && i5 % 2 == 0)) ? 1 : 2;
        if (!xe5.q5) {
            return i6;
        }
        if (i5 == 1) {
            return 6;
        }
        return i5 == 2 ? 3 : 2;
    }
}
