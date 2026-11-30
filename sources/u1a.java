// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class u1a extends t1a {
    public final ArrayList j;

    public u1a(v49 v49Var, long j, long j2, long j3, long j4, ArrayList arrayList, long j5, ArrayList arrayList2, long j6, long j7) {
        super(v49Var, j, j2, j3, j4, arrayList, j5, j6, j7);
        this.j = arrayList2;
    }

    @Override // y1a
    public final y1a a() {
        return new u1a(this.a, this.b, 0L, this.d, this.e, this.f, this.i, this.j, this.g, this.h);
    }

    @Override // t1a
    public final long e(long j) {
        return this.j.size();
    }

    @Override // t1a
    public final v49 i(ce9 ce9Var, long j) {
        return (v49) this.j.get((int) (j - this.d));
    }

    @Override // t1a
    public final boolean j() {
        return true;
    }
}
