// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class u4a extends t4a {
    public final ArrayList j;

    public u4a(x79 x79Var, long j, long j2, long j3, long j4, ArrayList arrayList, long j5, ArrayList arrayList2, long j6, long j7) {
        super(x79Var, j, j2, j3, j4, arrayList, j5, j6, j7);
        this.j = arrayList2;
    }

    @Override // y4a
    public final y4a a() {
        return new u4a(this.a, this.b, 0L, this.d, this.e, this.f, this.i, this.j, this.g, this.h);
    }

    @Override // t4a
    public final long e(long j) {
        return this.j.size();
    }

    @Override // t4a
    public final x79 i(dh9 dh9Var, long j) {
        return (x79) this.j.get((int) (j - this.d));
    }

    @Override // t4a
    public final boolean j() {
        return true;
    }
}
