// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class pw1 {
    public cs1 a;
    public int b;
    public long c;
    public int d;
    public boolean e;

    public final boolean a(k97 k97Var) {
        if (k97Var == null) {
            return false;
        }
        if (k97Var.f1() != this.b) {
            return this.c != 0 && k97Var.d1() == this.c;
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
