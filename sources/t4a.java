// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class t4a extends s4a {
    public final ArrayList j;

    public t4a(w79 w79Var, long j, long j2, long j3, long j4, ArrayList arrayList, long j5, ArrayList arrayList2, long j6, long j7) {
        super(w79Var, j, j2, j3, j4, arrayList, j5, j6, j7);
        this.j = arrayList2;
    }

    @Override // x4a
    public final x4a a() {
        return new t4a(this.a, this.b, 0L, this.d, this.e, this.f, this.i, this.j, this.g, this.h);
    }

    @Override // s4a
    public final long e(long j) {
        return this.j.size();
    }

    @Override // s4a
    public final w79 i(ch9 ch9Var, long j) {
        return (w79) this.j.get((int) (j - this.d));
    }

    @Override // s4a
    public final boolean j() {
        return true;
    }
}
