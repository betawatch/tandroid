// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class k8a extends j8a {
    public final ArrayList j;

    public k8a(sb9 sb9Var, long j, long j2, long j3, long j4, ArrayList arrayList, long j5, ArrayList arrayList2, long j6, long j7) {
        super(sb9Var, j, j2, j3, j4, arrayList, j5, j6, j7);
        this.j = arrayList2;
    }

    @Override // o8a
    public final o8a a() {
        return new k8a(this.a, this.b, 0L, this.d, this.e, this.f, this.i, this.j, this.g, this.h);
    }

    @Override // j8a
    public final long e(long j) {
        return this.j.size();
    }

    @Override // j8a
    public final sb9 i(wk9 wk9Var, long j) {
        return (sb9) this.j.get((int) (j - this.d));
    }

    @Override // j8a
    public final boolean j() {
        return true;
    }
}
