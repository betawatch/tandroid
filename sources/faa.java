// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class faa extends eaa {
    public final ArrayList j;

    public faa(od9 od9Var, long j, long j2, long j3, long j4, ArrayList arrayList, long j5, ArrayList arrayList2, long j6, long j7) {
        super(od9Var, j, j2, j3, j4, arrayList, j5, j6, j7);
        this.j = arrayList2;
    }

    @Override // jaa
    public final jaa a() {
        return new faa(this.a, this.b, 0L, this.d, this.e, this.f, this.i, this.j, this.g, this.h);
    }

    @Override // eaa
    public final long e(long j) {
        return this.j.size();
    }

    @Override // eaa
    public final od9 i(rm9 rm9Var, long j) {
        return (od9) this.j.get((int) (j - this.d));
    }

    @Override // eaa
    public final boolean j() {
        return true;
    }
}
