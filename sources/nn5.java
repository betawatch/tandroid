// default package

import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
