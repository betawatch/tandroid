// default package

import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ki5 extends rh0 {
    public final List d;
    public final long e;

    public ki5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override // eo6
    public final long a() {
        b();
        return this.e + ((xi5) this.d.get((int) this.c)).e;
    }

    @Override // eo6
    public final long c() {
        b();
        xi5 xi5Var = (xi5) this.d.get((int) this.c);
        return this.e + xi5Var.e + xi5Var.c;
    }
}
