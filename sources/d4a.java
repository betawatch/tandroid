// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class d4a extends c4a {
    public final ArrayList j;

    public d4a(d79 d79Var, long j, long j2, long j3, long j4, ArrayList arrayList, long j5, ArrayList arrayList2, long j6, long j7) {
        super(d79Var, j, j2, j3, j4, arrayList, j5, j6, j7);
        this.j = arrayList2;
    }

    @Override // h4a
    public final h4a a() {
        return new d4a(this.a, this.b, 0L, this.d, this.e, this.f, this.i, this.j, this.g, this.h);
    }

    @Override // c4a
    public final long e(long j) {
        return this.j.size();
    }

    @Override // c4a
    public final d79 i(ng9 ng9Var, long j) {
        return (d79) this.j.get((int) (j - this.d));
    }

    @Override // c4a
    public final boolean j() {
        return true;
    }
}
