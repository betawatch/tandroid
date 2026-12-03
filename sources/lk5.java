// default package

import java.util.List;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class lk5 extends ph0 {
    public final List d;
    public final long e;

    public lk5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override // gq6
    public final long a() {
        b();
        return this.e + ((zk5) this.d.get((int) this.c)).e;
    }

    @Override // gq6
    public final long i() {
        b();
        zk5 zk5Var = (zk5) this.d.get((int) this.c);
        return this.e + zk5Var.e + zk5Var.c;
    }
}
