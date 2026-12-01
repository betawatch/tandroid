// default package

import java.util.List;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
