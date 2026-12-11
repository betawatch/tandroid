// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class jh9 extends lu5 {
    public static final jh9 n;
    public final transient cy7 e;
    public final transient int f;
    public transient ku5 h;

    static {
        cy7 cy7Var = new cy7();
        cy7Var.d(3);
        n = new jh9(cy7Var);
    }

    public jh9(cy7 cy7Var) {
        this.e = cy7Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = cy7Var.c;
            if (i >= i2) {
                this.f = aze.d(j);
                return;
            } else {
                g5f.j(i, i2);
                j += cy7Var.b[i];
                i++;
            }
        }
    }

    @Override // vt5
    public final boolean m() {
        throw null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f;
    }
}
