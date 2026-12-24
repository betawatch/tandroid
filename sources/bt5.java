// default package

import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class bt5 extends mj0 {
    public final List d;
    public final long e;

    public bt5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override // h07
    public final long B() {
        a();
        return this.e + ((ot5) this.d.get((int) this.c)).e;
    }

    @Override // h07
    public final long u0() {
        a();
        ot5 ot5Var = (ot5) this.d.get((int) this.c);
        return this.e + ot5Var.e + ot5Var.c;
    }
}
