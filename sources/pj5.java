// default package

import java.util.List;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class pj5 extends bh0 {
    public final List d;
    public final long e;

    public pj5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override // lp6
    public final long a() {
        b();
        return this.e + ((dk5) this.d.get((int) this.c)).e;
    }

    @Override // lp6
    public final long i() {
        b();
        dk5 dk5Var = (dk5) this.d.get((int) this.c);
        return this.e + dk5Var.e + dk5Var.c;
    }
}
