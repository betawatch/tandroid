// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class lv1 {
    public yq1 a;
    public int b;
    public long c;
    public int d;
    public boolean e;

    public final boolean a(a77 a77Var) {
        if (a77Var == null) {
            return false;
        }
        if (a77Var.e1() != this.b) {
            return this.c != 0 && a77Var.c1() == this.c;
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
