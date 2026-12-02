// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ga5 extends kp {
    public final /* synthetic */ ed5 c;

    public ga5(ed5 ed5Var) {
        this.c = ed5Var;
    }

    @Override // kp
    public final int i(int i) {
        zc5 zc5Var;
        int i2;
        int i3;
        int i4 = ed5.q5 ? 6 : 2;
        if (ed5.r5 || i < (i2 = (zc5Var = this.c.E1).H) || i >= (i3 = zc5Var.I)) {
            return i4;
        }
        int i5 = i3 - i2;
        int i6 = (i != i3 - 1 || (!ed5.q5 && i5 % 2 == 0)) ? 1 : 2;
        if (!ed5.q5) {
            return i6;
        }
        if (i5 == 1) {
            return 6;
        }
        return i5 == 2 ? 3 : 2;
    }
}
