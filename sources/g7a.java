// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class g7a extends f7a {
    public final ArrayList j;

    public g7a(ua9 ua9Var, long j, long j2, long j3, long j4, ArrayList arrayList, long j5, ArrayList arrayList2, long j6, long j7) {
        super(ua9Var, j, j2, j3, j4, arrayList, j5, j6, j7);
        this.j = arrayList2;
    }

    @Override // k7a
    public final k7a a() {
        return new g7a(this.a, this.b, 0L, this.d, this.e, this.f, this.i, this.j, this.g, this.h);
    }

    @Override // f7a
    public final long e(long j) {
        return this.j.size();
    }

    @Override // f7a
    public final ua9 i(yj9 yj9Var, long j) {
        return (ua9) this.j.get((int) (j - this.d));
    }

    @Override // f7a
    public final boolean j() {
        return true;
    }
}
