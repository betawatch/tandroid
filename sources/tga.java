// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class tga extends sga {
    public final ArrayList j;

    public tga(ij9 ij9Var, long j, long j2, long j3, long j4, ArrayList arrayList, long j5, ArrayList arrayList2, long j6, long j7) {
        super(ij9Var, j, j2, j3, j4, arrayList, j5, j6, j7);
        this.j = arrayList2;
    }

    @Override // xga
    public final xga a() {
        return new tga(this.a, this.b, 0L, this.d, this.e, this.f, this.i, this.j, this.g, this.h);
    }

    @Override // sga
    public final long e(long j) {
        return this.j.size();
    }

    @Override // sga
    public final ij9 i(ls9 ls9Var, long j) {
        return (ij9) this.j.get((int) (j - this.d));
    }

    @Override // sga
    public final boolean j() {
        return true;
    }
}
