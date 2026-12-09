// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class sh9 extends mu5 {
    public static final sh9 n;
    public final transient py7 e;
    public final transient int f;
    public transient lu5 h;

    static {
        py7 py7Var = new py7();
        py7Var.d(3);
        n = new sh9(py7Var);
    }

    public sh9(py7 py7Var) {
        this.e = py7Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = py7Var.c;
            if (i >= i2) {
                this.f = jze.d(j);
                return;
            } else {
                p5f.j(i, i2);
                j += py7Var.b[i];
                i++;
            }
        }
    }

    @Override // wt5
    public final boolean m() {
        throw null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f;
    }
}
