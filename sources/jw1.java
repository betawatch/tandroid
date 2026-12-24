// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class jw1 {
    public yr1 a;
    public int b;
    public long c;
    public int d;
    public boolean e;

    public final boolean a(fc7 fc7Var) {
        if (fc7Var == null) {
            return false;
        }
        if (fc7Var.i1() != this.b) {
            return this.c != 0 && fc7Var.g1() == this.c;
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
