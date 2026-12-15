// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class h8a extends g8a {
    public final ArrayList j;

    public h8a(pb9 pb9Var, long j, long j2, long j3, long j4, ArrayList arrayList, long j5, ArrayList arrayList2, long j6, long j7) {
        super(pb9Var, j, j2, j3, j4, arrayList, j5, j6, j7);
        this.j = arrayList2;
    }

    @Override // l8a
    public final l8a a() {
        return new h8a(this.a, this.b, 0L, this.d, this.e, this.f, this.i, this.j, this.g, this.h);
    }

    @Override // g8a
    public final long e(long j) {
        return this.j.size();
    }

    @Override // g8a
    public final pb9 i(tk9 tk9Var, long j) {
        return (pb9) this.j.get((int) (j - this.d));
    }

    @Override // g8a
    public final boolean j() {
        return true;
    }
}
