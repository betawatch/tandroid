// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class e4a extends d4a {
    public final ArrayList j;

    public e4a(f79 f79Var, long j, long j2, long j3, long j4, ArrayList arrayList, long j5, ArrayList arrayList2, long j6, long j7) {
        super(f79Var, j, j2, j3, j4, arrayList, j5, j6, j7);
        this.j = arrayList2;
    }

    @Override // i4a
    public final i4a a() {
        return new e4a(this.a, this.b, 0L, this.d, this.e, this.f, this.i, this.j, this.g, this.h);
    }

    @Override // d4a
    public final long e(long j) {
        return this.j.size();
    }

    @Override // d4a
    public final f79 i(ng9 ng9Var, long j) {
        return (f79) this.j.get((int) (j - this.d));
    }

    @Override // d4a
    public final boolean j() {
        return true;
    }
}
