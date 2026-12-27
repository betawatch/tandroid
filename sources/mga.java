// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class mga extends lga {
    public final ArrayList j;

    public mga(dj9 dj9Var, long j, long j2, long j3, long j4, ArrayList arrayList, long j5, ArrayList arrayList2, long j6, long j7) {
        super(dj9Var, j, j2, j3, j4, arrayList, j5, j6, j7);
        this.j = arrayList2;
    }

    @Override // qga
    public final qga a() {
        return new mga(this.a, this.b, 0L, this.d, this.e, this.f, this.i, this.j, this.g, this.h);
    }

    @Override // lga
    public final long e(long j) {
        return this.j.size();
    }

    @Override // lga
    public final dj9 i(fs9 fs9Var, long j) {
        return (dj9) this.j.get((int) (j - this.d));
    }

    @Override // lga
    public final boolean j() {
        return true;
    }
}
