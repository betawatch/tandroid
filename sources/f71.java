// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class f71 {
    public long a;
    public int b;
    public long c;
    public final SparseArray d = new SparseArray();

    public f71(long j) {
        this.a = j;
    }

    public final void a(o71 o71Var, int i) {
        SparseArray sparseArray = this.d;
        g71 g71Var = (g71) sparseArray.get(i, null);
        if (g71Var == null) {
            g71Var = new g71();
            sparseArray.put(i, g71Var);
        }
        long j = o71Var.c;
        g71Var.a += j;
        this.c += j;
        this.b++;
        g71Var.b.add(o71Var);
    }

    public final void b(o71 o71Var) {
        g71 g71Var = (g71) this.d.get(o71Var.d, null);
        if (g71Var == null || !g71Var.b.remove(o71Var)) {
            return;
        }
        long j = g71Var.a;
        long j2 = o71Var.c;
        g71Var.a = j - j2;
        this.c -= j2;
        this.b--;
    }
}
