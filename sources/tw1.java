// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class tw1 {
    public hs1 a;
    public int b;
    public long c;
    public int d;
    public boolean e;

    public final boolean a(pa7 pa7Var) {
        if (pa7Var == null) {
            return false;
        }
        if (pa7Var.f1() != this.b) {
            return this.c != 0 && pa7Var.d1() == this.c;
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
