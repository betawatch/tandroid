// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class qw1 {
    public es1 a;
    public int b;
    public long c;
    public int d;
    public boolean e;

    public final boolean a(bb7 bb7Var) {
        if (bb7Var == null) {
            return false;
        }
        if (bb7Var.f1() != this.b) {
            return this.c != 0 && bb7Var.d1() == this.c;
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
