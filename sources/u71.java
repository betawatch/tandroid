// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class u71 {
    public long a;
    public int b;
    public long c;
    public final SparseArray d = new SparseArray();

    public u71(long j) {
        this.a = j;
    }

    public final void a(e81 e81Var, int i) {
        SparseArray sparseArray = this.d;
        v71 v71Var = (v71) sparseArray.get(i, null);
        if (v71Var == null) {
            v71Var = new v71();
            sparseArray.put(i, v71Var);
        }
        long j = e81Var.c;
        v71Var.a += j;
        this.c += j;
        this.b++;
        v71Var.b.add(e81Var);
    }

    public final void b(e81 e81Var) {
        v71 v71Var = (v71) this.d.get(e81Var.d, null);
        if (v71Var == null || !v71Var.b.remove(e81Var)) {
            return;
        }
        long j = v71Var.a;
        long j2 = e81Var.c;
        v71Var.a = j - j2;
        this.c -= j2;
        this.b--;
    }
}
