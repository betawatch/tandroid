// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class m6a extends l6a {
    public final ArrayList j;

    public m6a(p99 p99Var, long j, long j2, long j3, long j4, ArrayList arrayList, long j5, ArrayList arrayList2, long j6, long j7) {
        super(p99Var, j, j2, j3, j4, arrayList, j5, j6, j7);
        this.j = arrayList2;
    }

    @Override // q6a
    public final q6a a() {
        return new m6a(this.a, this.b, 0L, this.d, this.e, this.f, this.i, this.j, this.g, this.h);
    }

    @Override // l6a
    public final long e(long j) {
        return this.j.size();
    }

    @Override // l6a
    public final p99 i(ui9 ui9Var, long j) {
        return (p99) this.j.get((int) (j - this.d));
    }

    @Override // l6a
    public final boolean j() {
        return true;
    }
}
