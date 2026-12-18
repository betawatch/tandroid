// default package

import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ur5 extends mi0 {
    public final List d;
    public final long e;

    public ur5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override // wy6
    public final long B() {
        a();
        return this.e + ((hs5) this.d.get((int) this.c)).e;
    }

    @Override // wy6
    public final long n0() {
        a();
        hs5 hs5Var = (hs5) this.d.get((int) this.c);
        return this.e + hs5Var.e + hs5Var.c;
    }
}
