// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class tha extends sha {
    public final ArrayList j;

    public tha(ik9 ik9Var, long j, long j2, long j3, long j4, ArrayList arrayList, long j5, ArrayList arrayList2, long j6, long j7) {
        super(ik9Var, j, j2, j3, j4, arrayList, j5, j6, j7);
        this.j = arrayList2;
    }

    @Override // xha
    public final xha a() {
        return new tha(this.a, this.b, 0L, this.d, this.e, this.f, this.i, this.j, this.g, this.h);
    }

    @Override // sha
    public final long e(long j) {
        return this.j.size();
    }

    @Override // sha
    public final ik9 i(lt9 lt9Var, long j) {
        return (ik9) this.j.get((int) (j - this.d));
    }

    @Override // sha
    public final boolean j() {
        return true;
    }
}
