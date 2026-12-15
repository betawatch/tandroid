// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class e8a extends d8a {
    public final ArrayList j;

    public e8a(mb9 mb9Var, long j, long j2, long j3, long j4, ArrayList arrayList, long j5, ArrayList arrayList2, long j6, long j7) {
        super(mb9Var, j, j2, j3, j4, arrayList, j5, j6, j7);
        this.j = arrayList2;
    }

    @Override // i8a
    public final i8a a() {
        return new e8a(this.a, this.b, 0L, this.d, this.e, this.f, this.i, this.j, this.g, this.h);
    }

    @Override // d8a
    public final long e(long j) {
        return this.j.size();
    }

    @Override // d8a
    public final mb9 i(qk9 qk9Var, long j) {
        return (mb9) this.j.get((int) (j - this.d));
    }

    @Override // d8a
    public final boolean j() {
        return true;
    }
}
