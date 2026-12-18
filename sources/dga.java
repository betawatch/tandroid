// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class dga extends cga {
    public final ArrayList j;

    public dga(oi9 oi9Var, long j, long j2, long j3, long j4, ArrayList arrayList, long j5, ArrayList arrayList2, long j6, long j7) {
        super(oi9Var, j, j2, j3, j4, arrayList, j5, j6, j7);
        this.j = arrayList2;
    }

    @Override // hga
    public final hga a() {
        return new dga(this.a, this.b, 0L, this.d, this.e, this.f, this.i, this.j, this.g, this.h);
    }

    @Override // cga
    public final long e(long j) {
        return this.j.size();
    }

    @Override // cga
    public final oi9 i(tr9 tr9Var, long j) {
        return (oi9) this.j.get((int) (j - this.d));
    }

    @Override // cga
    public final boolean j() {
        return true;
    }
}
