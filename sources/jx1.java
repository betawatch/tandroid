// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jx1 {
    public xs1 a;
    public int b;
    public long c;
    public int d;
    public boolean e;

    public final boolean a(ug7 ug7Var) {
        if (ug7Var == null) {
            return false;
        }
        if (ug7Var.f1() != this.b) {
            return this.c != 0 && ug7Var.d1() == this.c;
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
