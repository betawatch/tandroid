// default package

import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class nn5 extends ai0 {
    public final List d;
    public final long e;

    public nn5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override // du6
    public final long a() {
        b();
        return this.e + ((ao5) this.d.get((int) this.c)).e;
    }

    @Override // du6
    public final long c() {
        b();
        ao5 ao5Var = (ao5) this.d.get((int) this.c);
        return this.e + ao5Var.e + ao5Var.c;
    }
}
