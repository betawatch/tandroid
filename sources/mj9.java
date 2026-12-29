// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class mj9 extends pv5 {
    public static final mj9 n;
    public final transient p08 e;
    public final transient int f;
    public transient ov5 h;

    static {
        p08 p08Var = new p08();
        p08Var.d(3);
        n = new mj9(p08Var);
    }

    public mj9(p08 p08Var) {
        this.e = p08Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = p08Var.c;
            if (i >= i2) {
                this.f = xsh.e(j);
                return;
            } else {
                wyh.j(i, i2);
                j += p08Var.b[i];
                i++;
            }
        }
    }

    @Override // av5
    public final boolean m() {
        throw null;
    }

    @Override // pv5
    public final rv5 o() {
        ov5 ov5Var = this.h;
        if (ov5Var != null) {
            return ov5Var;
        }
        ov5 ov5Var2 = new ov5(this, (byte) 1);
        this.h = ov5Var2;
        return ov5Var2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f;
    }
}
