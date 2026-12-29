// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class m81 {
    public long a;
    public int b;
    public long c;
    public final SparseArray d = new SparseArray();

    public m81(long j) {
        this.a = j;
    }

    public final void a(w81 w81Var, int i) {
        SparseArray sparseArray = this.d;
        n81 n81Var = (n81) sparseArray.get(i, null);
        if (n81Var == null) {
            n81Var = new n81();
            sparseArray.put(i, n81Var);
        }
        long j = w81Var.c;
        n81Var.a += j;
        this.c += j;
        this.b++;
        n81Var.b.add(w81Var);
    }

    public final void b(w81 w81Var) {
        n81 n81Var = (n81) this.d.get(w81Var.d, null);
        if (n81Var == null || !n81Var.b.remove(w81Var)) {
            return;
        }
        long j = n81Var.a;
        long j2 = w81Var.c;
        n81Var.a = j - j2;
        this.c -= j2;
        this.b--;
    }
}
