// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class lw1 {
    public xr1 a;
    public int b;
    public long c;
    public int d;
    public boolean e;

    public final boolean a(u87 u87Var) {
        if (u87Var == null) {
            return false;
        }
        if (u87Var.f1() != this.b) {
            return this.c != 0 && u87Var.d1() == this.c;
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
