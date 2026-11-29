// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class iw1 {
    public wr1 a;
    public int b;
    public long c;
    public int d;
    public boolean e;

    public final boolean a(s67 s67Var) {
        if (s67Var == null) {
            return false;
        }
        if (s67Var.e1() != this.b) {
            return this.c != 0 && s67Var.c1() == this.c;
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
