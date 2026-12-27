// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class lha extends kha {
    public final ArrayList j;

    public lha(dk9 dk9Var, long j, long j2, long j3, long j4, ArrayList arrayList, long j5, ArrayList arrayList2, long j6, long j7) {
        super(dk9Var, j, j2, j3, j4, arrayList, j5, j6, j7);
        this.j = arrayList2;
    }

    @Override // pha
    public final pha a() {
        return new lha(this.a, this.b, 0L, this.d, this.e, this.f, this.i, this.j, this.g, this.h);
    }

    @Override // kha
    public final long e(long j) {
        return this.j.size();
    }

    @Override // kha
    public final dk9 i(et9 et9Var, long j) {
        return (dk9) this.j.get((int) (j - this.d));
    }

    @Override // kha
    public final boolean j() {
        return true;
    }
}
