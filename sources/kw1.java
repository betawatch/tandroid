// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class kw1 {
    public wr1 a;
    public int b;
    public long c;
    public int d;
    public boolean e;

    public final boolean a(t87 t87Var) {
        if (t87Var == null) {
            return false;
        }
        if (t87Var.e1() != this.b) {
            return this.c != 0 && t87Var.c1() == this.c;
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
