// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class c2a extends b2a {
    public final ArrayList j;

    public c2a(c59 c59Var, long j, long j2, long j3, long j4, ArrayList arrayList, long j5, ArrayList arrayList2, long j6, long j7) {
        super(c59Var, j, j2, j3, j4, arrayList, j5, j6, j7);
        this.j = arrayList2;
    }

    @Override // g2a
    public final g2a a() {
        return new c2a(this.a, this.b, 0L, this.d, this.e, this.f, this.i, this.j, this.g, this.h);
    }

    @Override // b2a
    public final long e(long j) {
        return this.j.size();
    }

    @Override // b2a
    public final c59 i(me9 me9Var, long j) {
        return (c59) this.j.get((int) (j - this.d));
    }

    @Override // b2a
    public final boolean j() {
        return true;
    }
}
