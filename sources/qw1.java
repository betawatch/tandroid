// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class qw1 {
    public es1 a;
    public int b;
    public long c;
    public int d;
    public boolean e;

    public final boolean a(ab7 ab7Var) {
        if (ab7Var == null) {
            return false;
        }
        if (ab7Var.f1() != this.b) {
            return this.c != 0 && ab7Var.d1() == this.c;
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
