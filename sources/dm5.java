// default package

import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class dm5 extends zh0 {
    public final List d;
    public final long e;

    public dm5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override // cs6
    public final long a() {
        b();
        return this.e + ((qm5) this.d.get((int) this.c)).e;
    }

    @Override // cs6
    public final long i() {
        b();
        qm5 qm5Var = (qm5) this.d.get((int) this.c);
        return this.e + qm5Var.e + qm5Var.c;
    }
}
