// default package

import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
