// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class p91 {
    public long a;
    public int b;
    public long c;
    public final SparseArray d = new SparseArray();

    public p91(long j) {
        this.a = j;
    }

    public final void a(z91 z91Var, int i) {
        SparseArray sparseArray = this.d;
        q91 q91Var = (q91) sparseArray.get(i, null);
        if (q91Var == null) {
            q91Var = new q91();
            sparseArray.put(i, q91Var);
        }
        long j = z91Var.c;
        q91Var.a += j;
        this.c += j;
        this.b++;
        q91Var.b.add(z91Var);
    }

    public final void b(z91 z91Var) {
        q91 q91Var = (q91) this.d.get(z91Var.d, null);
        if (q91Var == null || !q91Var.b.remove(z91Var)) {
            return;
        }
        long j = q91Var.a;
        long j2 = z91Var.c;
        q91Var.a = j - j2;
        this.c -= j2;
        this.b--;
    }
}
