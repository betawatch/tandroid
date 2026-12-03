// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ha5 extends lp {
    public final /* synthetic */ fd5 c;

    public ha5(fd5 fd5Var) {
        this.c = fd5Var;
    }

    @Override // lp
    public final int i(int i) {
        ad5 ad5Var;
        int i2;
        int i3;
        int i4 = fd5.q5 ? 6 : 2;
        if (fd5.r5 || i < (i2 = (ad5Var = this.c.E1).H) || i >= (i3 = ad5Var.I)) {
            return i4;
        }
        int i5 = i3 - i2;
        int i6 = (i != i3 - 1 || (!fd5.q5 && i5 % 2 == 0)) ? 1 : 2;
        if (!fd5.q5) {
            return i6;
        }
        if (i5 == 1) {
            return 6;
        }
        return i5 == 2 ? 3 : 2;
    }
}
