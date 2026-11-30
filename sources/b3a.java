// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class b3a extends a3a {
    public final ArrayList j;

    public b3a(b69 b69Var, long j, long j2, long j3, long j4, ArrayList arrayList, long j5, ArrayList arrayList2, long j6, long j7) {
        super(b69Var, j, j2, j3, j4, arrayList, j5, j6, j7);
        this.j = arrayList2;
    }

    @Override // f3a
    public final f3a a() {
        return new b3a(this.a, this.b, 0L, this.d, this.e, this.f, this.i, this.j, this.g, this.h);
    }

    @Override // a3a
    public final long e(long j) {
        return this.j.size();
    }

    @Override // a3a
    public final b69 i(jf9 jf9Var, long j) {
        return (b69) this.j.get((int) (j - this.d));
    }

    @Override // a3a
    public final boolean j() {
        return true;
    }
}
