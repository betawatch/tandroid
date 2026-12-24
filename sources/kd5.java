// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class kd5 extends yp {
    public final /* synthetic */ jg5 c;

    public kd5(jg5 jg5Var) {
        this.c = jg5Var;
    }

    @Override // yp
    public final int i(int i) {
        eg5 eg5Var;
        int i2;
        int i3;
        int i4 = jg5.q5 ? 6 : 2;
        if (jg5.r5 || i < (i2 = (eg5Var = this.c.E1).H) || i >= (i3 = eg5Var.I)) {
            return i4;
        }
        int i5 = i3 - i2;
        int i6 = (i != i3 - 1 || (!jg5.q5 && i5 % 2 == 0)) ? 1 : 2;
        if (!jg5.q5) {
            return i6;
        }
        if (i5 == 1) {
            return 6;
        }
        return i5 == 2 ? 3 : 2;
    }
}
