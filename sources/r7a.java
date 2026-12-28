// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class r7a extends q7a {
    public final ArrayList j;

    public r7a(cb9 cb9Var, long j, long j2, long j3, long j4, ArrayList arrayList, long j5, ArrayList arrayList2, long j6, long j7) {
        super(cb9Var, j, j2, j3, j4, arrayList, j5, j6, j7);
        this.j = arrayList2;
    }

    @Override // v7a
    public final v7a a() {
        return new r7a(this.a, this.b, 0L, this.d, this.e, this.f, this.i, this.j, this.g, this.h);
    }

    @Override // q7a
    public final long e(long j) {
        return this.j.size();
    }

    @Override // q7a
    public final cb9 i(zj9 zj9Var, long j) {
        return (cb9) this.j.get((int) (j - this.d));
    }

    @Override // q7a
    public final boolean j() {
        return true;
    }
}
