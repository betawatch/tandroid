// default package

import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class oh5 extends qg0 {
    public final List d;
    public final long e;

    public oh5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override // ln6
    public final long a() {
        b();
        return this.e + ((ci5) this.d.get((int) this.c)).e;
    }

    @Override // ln6
    public final long g() {
        b();
        ci5 ci5Var = (ci5) this.d.get((int) this.c);
        return this.e + ci5Var.e + ci5Var.c;
    }
}
