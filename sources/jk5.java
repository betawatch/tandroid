// default package

import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class jk5 extends oh0 {
    public final List d;
    public final long e;

    public jk5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override // eq6
    public final long a() {
        b();
        return this.e + ((xk5) this.d.get((int) this.c)).e;
    }

    @Override // eq6
    public final long i() {
        b();
        xk5 xk5Var = (xk5) this.d.get((int) this.c);
        return this.e + xk5Var.e + xk5Var.c;
    }
}
