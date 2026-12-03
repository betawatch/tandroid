// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class le3 {
    public final String a;
    public int b;
    public long c;
    public final r37 d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ me3 g;

    public le3(me3 me3Var, String str, int i, r37 r37Var) {
        this.g = me3Var;
        this.a = str;
        this.b = i;
        this.c = r37Var == null ? -1L : r37Var.d;
        if (r37Var == null || !r37Var.c()) {
            return;
        }
        this.d = r37Var;
    }

    public final boolean a(bk bkVar) {
        r37 r37Var = bkVar.d;
        wxb wxbVar = bkVar.b;
        if (r37Var == null) {
            return this.b != bkVar.c;
        }
        long j = this.c;
        if (j == -1) {
            return false;
        }
        if (r37Var.d > j) {
            return true;
        }
        r37 r37Var2 = this.d;
        if (r37Var2 == null) {
            return false;
        }
        int i = r37Var2.b;
        int b = wxbVar.b(r37Var.a);
        int b2 = wxbVar.b(r37Var2.a);
        if (r37Var.d < r37Var2.d || b < b2) {
            return false;
        }
        if (b > b2) {
            return true;
        }
        if (!r37Var.c()) {
            int i2 = r37Var.e;
            return i2 == -1 || i2 > i;
        }
        int i3 = r37Var.b;
        int i4 = r37Var.c;
        if (i3 <= i) {
            return i3 == i && i4 > r37Var2.c;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if (r0 < r8.o()) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(wxb wxbVar, wxb wxbVar2) {
        r37 r37Var;
        int i = this.b;
        if (i < wxbVar.o()) {
            me3 me3Var = this.g;
            vxb vxbVar = me3Var.a;
            wxbVar.n(i, vxbVar);
            for (int i2 = vxbVar.m; i2 <= vxbVar.n; i2++) {
                int b = wxbVar2.b(wxbVar.l(i2));
                if (b != -1) {
                    i = wxbVar2.f(b, me3Var.b, false).c;
                    break;
                }
            }
            i = -1;
        }
        this.b = i;
        return i != -1 && ((r37Var = this.d) == null || wxbVar2.b(r37Var.a) != -1);
    }
}
