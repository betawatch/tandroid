// default package

import java.util.List;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
