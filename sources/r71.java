// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class r71 {
    public long a;
    public int b;
    public long c;
    public final SparseArray d = new SparseArray();

    public r71(long j) {
        this.a = j;
    }

    public final void a(a81 a81Var, int i) {
        SparseArray sparseArray = this.d;
        s71 s71Var = (s71) sparseArray.get(i, null);
        if (s71Var == null) {
            s71Var = new s71();
            sparseArray.put(i, s71Var);
        }
        long j = a81Var.c;
        s71Var.a += j;
        this.c += j;
        this.b++;
        s71Var.b.add(a81Var);
    }

    public final void b(a81 a81Var) {
        s71 s71Var = (s71) this.d.get(a81Var.d, null);
        if (s71Var == null || !s71Var.b.remove(a81Var)) {
            return;
        }
        long j = s71Var.a;
        long j2 = a81Var.c;
        s71Var.a = j - j2;
        this.c -= j2;
        this.b--;
    }
}
