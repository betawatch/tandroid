// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class lv1 {
    public yq1 a;
    public int b;
    public long c;
    public int d;
    public boolean e;

    public final boolean a(y57 y57Var) {
        if (y57Var == null) {
            return false;
        }
        if (y57Var.e1() != this.b) {
            return this.c != 0 && y57Var.c1() == this.c;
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
