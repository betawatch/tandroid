// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class c6a extends b6a {
    public final ArrayList j;

    public c6a(g99 g99Var, long j, long j2, long j3, long j4, ArrayList arrayList, long j5, ArrayList arrayList2, long j6, long j7) {
        super(g99Var, j, j2, j3, j4, arrayList, j5, j6, j7);
        this.j = arrayList2;
    }

    @Override // g6a
    public final g6a a() {
        return new c6a(this.a, this.b, 0L, this.d, this.e, this.f, this.i, this.j, this.g, this.h);
    }

    @Override // b6a
    public final long e(long j) {
        return this.j.size();
    }

    @Override // b6a
    public final g99 i(ji9 ji9Var, long j) {
        return (g99) this.j.get((int) (j - this.d));
    }

    @Override // b6a
    public final boolean j() {
        return true;
    }
}
