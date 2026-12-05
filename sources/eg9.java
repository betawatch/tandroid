// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class eg9 extends bt5 {
    public static final eg9 n;
    public final transient dx7 e;
    public final transient int f;
    public transient at5 h;

    static {
        dx7 dx7Var = new dx7();
        dx7Var.d(3);
        n = new eg9(dx7Var);
    }

    public eg9(dx7 dx7Var) {
        this.e = dx7Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = dx7Var.c;
            if (i >= i2) {
                this.f = kye.d(j);
                return;
            } else {
                q4f.j(i, i2);
                j += dx7Var.b[i];
                i++;
            }
        }
    }

    @Override // ls5
    public final boolean m() {
        throw null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f;
    }
}
