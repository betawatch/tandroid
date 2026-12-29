// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class pe5 extends kq {
    public final /* synthetic */ byte c;
    public final /* synthetic */ og5 d;

    public /* synthetic */ pe5(og5 og5Var, byte b) {
        this.c = b;
        this.d = og5Var;
    }

    @Override // kq
    public final int i(int i) {
        jg5 jg5Var;
        int i2;
        int i3;
        byte b = this.c;
        og5 og5Var = this.d;
        switch (b) {
            case 0:
                int i4 = og5.t5 ? 6 : 2;
                if (og5.u5 || i < (i2 = (jg5Var = og5Var.H1).K) || i >= (i3 = jg5Var.L)) {
                    return i4;
                }
                int i5 = i3 - i2;
                int i6 = (i != i3 - 1 || (!og5.t5 && i5 % 2 == 0)) ? 1 : 2;
                if (!og5.t5) {
                    return i6;
                }
                if (i5 == 1) {
                    return 6;
                }
                return i5 == 2 ? 3 : 2;
            default:
                int size = og5Var.f4.e.size();
                if (size <= 1 || size == 2) {
                    return 6;
                }
                return (size != 3 || i == 0 || i == 1) ? 3 : 6;
        }
    }
}
