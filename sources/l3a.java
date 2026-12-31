// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class l3a extends k3a {
    public final ArrayList j;

    public l3a(n79 n79Var, long j, long j2, long j3, long j4, ArrayList arrayList, long j5, ArrayList arrayList2, long j6, long j7) {
        super(n79Var, j, j2, j3, j4, arrayList, j5, j6, j7);
        this.j = arrayList2;
    }

    @Override // p3a
    public final p3a a() {
        return new l3a(this.a, this.b, 0L, this.d, this.e, this.f, this.i, this.j, this.g, this.h);
    }

    @Override // k3a
    public final long e(long j) {
        return this.j.size();
    }

    @Override // k3a
    public final n79 i(gg9 gg9Var, long j) {
        return (n79) this.j.get((int) (j - this.d));
    }

    @Override // k3a
    public final boolean j() {
        return true;
    }
}
