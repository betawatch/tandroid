// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class a7a extends z6a {
    public final ArrayList j;

    public a7a(la9 la9Var, long j, long j2, long j3, long j4, ArrayList arrayList, long j5, ArrayList arrayList2, long j6, long j7) {
        super(la9Var, j, j2, j3, j4, arrayList, j5, j6, j7);
        this.j = arrayList2;
    }

    @Override // e7a
    public final e7a a() {
        return new a7a(this.a, this.b, 0L, this.d, this.e, this.f, this.i, this.j, this.g, this.h);
    }

    @Override // z6a
    public final long e(long j) {
        return this.j.size();
    }

    @Override // z6a
    public final la9 i(pj9 pj9Var, long j) {
        return (la9) this.j.get((int) (j - this.d));
    }

    @Override // z6a
    public final boolean j() {
        return true;
    }
}
