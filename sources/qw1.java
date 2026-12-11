// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class qw1 {
    public fs1 a;
    public int b;
    public long c;
    public int d;
    public boolean e;

    public final boolean a(ca7 ca7Var) {
        if (ca7Var == null) {
            return false;
        }
        if (ca7Var.f1() != this.b) {
            return this.c != 0 && ca7Var.d1() == this.c;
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
