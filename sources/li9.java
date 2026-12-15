// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class li9 extends gv5 {
    public static final li9 n;
    public final transient zy7 e;
    public final transient int f;
    public transient fv5 h;

    static {
        zy7 zy7Var = new zy7();
        zy7Var.d(3);
        n = new li9(zy7Var);
    }

    public li9(zy7 zy7Var) {
        this.e = zy7Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = zy7Var.c;
            if (i >= i2) {
                this.f = v0f.d(j);
                return;
            } else {
                a7f.j(i, i2);
                j += zy7Var.b[i];
                i++;
            }
        }
    }

    @Override // qu5
    public final boolean m() {
        throw null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f;
    }
}
