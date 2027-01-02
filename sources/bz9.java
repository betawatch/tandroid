// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bz9 extends az9 {
    public final ArrayList j;

    public bz9(z39 z39Var, long j, long j2, long j3, long j4, ArrayList arrayList, long j5, ArrayList arrayList2, long j6, long j7) {
        super(z39Var, j, j2, j3, j4, arrayList, j5, j6, j7);
        this.j = arrayList2;
    }

    @Override // fz9
    public final fz9 a() {
        return new bz9(this.a, this.b, 0L, this.d, this.e, this.f, this.i, this.j, this.g, this.h);
    }

    @Override // az9
    public final long e(long j) {
        return this.j.size();
    }

    @Override // az9
    public final z39 i(nc9 nc9Var, long j) {
        return (z39) this.j.get((int) (j - this.d));
    }

    @Override // az9
    public final boolean j() {
        return true;
    }
}
