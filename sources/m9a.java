// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class m9a extends l9a {
    public final ArrayList j;

    public m9a(vc9 vc9Var, long j, long j2, long j3, long j4, ArrayList arrayList, long j5, ArrayList arrayList2, long j6, long j7) {
        super(vc9Var, j, j2, j3, j4, arrayList, j5, j6, j7);
        this.j = arrayList2;
    }

    @Override // q9a
    public final q9a a() {
        return new m9a(this.a, this.b, 0L, this.d, this.e, this.f, this.i, this.j, this.g, this.h);
    }

    @Override // l9a
    public final long e(long j) {
        return this.j.size();
    }

    @Override // l9a
    public final vc9 i(rl9 rl9Var, long j) {
        return (vc9) this.j.get((int) (j - this.d));
    }

    @Override // l9a
    public final boolean j() {
        return true;
    }
}
