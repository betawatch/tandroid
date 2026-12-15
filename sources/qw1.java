// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class qw1 {
    public es1 a;
    public int b;
    public long c;
    public int d;
    public boolean e;

    public final boolean a(xa7 xa7Var) {
        if (xa7Var == null) {
            return false;
        }
        if (xa7Var.f1() != this.b) {
            return this.c != 0 && xa7Var.d1() == this.c;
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
