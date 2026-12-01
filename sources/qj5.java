// default package

import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class qj5 extends bh0 {
    public final List d;
    public final long e;

    public qj5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override // mp6
    public final long a() {
        b();
        return this.e + ((ek5) this.d.get((int) this.c)).e;
    }

    @Override // mp6
    public final long i() {
        b();
        ek5 ek5Var = (ek5) this.d.get((int) this.c);
        return this.e + ek5Var.e + ek5Var.c;
    }
}
