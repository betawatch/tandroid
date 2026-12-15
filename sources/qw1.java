// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class qw1 {
    public es1 a;
    public int b;
    public long c;
    public int d;
    public boolean e;

    public final boolean a(db7 db7Var) {
        if (db7Var == null) {
            return false;
        }
        if (db7Var.f1() != this.b) {
            return this.c != 0 && db7Var.d1() == this.c;
        }
        return true;
    }

    public final boolean b(int i, long j) {
        if (this.b == i && this.c == j) {
            return false;
        }
        this.b = i;
        this.c = j;
        if (i != 0) {
            return true;
        }
        this.e = false;
        return true;
    }
}
