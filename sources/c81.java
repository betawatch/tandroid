// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class c81 {
    public long a;
    public int b;
    public long c;
    public final SparseArray d = new SparseArray();

    public c81(long j) {
        this.a = j;
    }

    public final void a(l81 l81Var, int i) {
        SparseArray sparseArray = this.d;
        d81 d81Var = (d81) sparseArray.get(i, null);
        if (d81Var == null) {
            d81Var = new d81();
            sparseArray.put(i, d81Var);
        }
        long j = l81Var.c;
        d81Var.a += j;
        this.c += j;
        this.b++;
        d81Var.b.add(l81Var);
    }

    public final void b(l81 l81Var) {
        d81 d81Var = (d81) this.d.get(l81Var.d, null);
        if (d81Var == null || !d81Var.b.remove(l81Var)) {
            return;
        }
        long j = d81Var.a;
        long j2 = l81Var.c;
        d81Var.a = j - j2;
        this.c -= j2;
        this.b--;
    }
}
