// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class me3 {
    public final String a;
    public int b;
    public long c;
    public final t37 d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ ne3 g;

    public me3(ne3 ne3Var, String str, int i, t37 t37Var) {
        this.g = ne3Var;
        this.a = str;
        this.b = i;
        this.c = t37Var == null ? -1L : t37Var.d;
        if (t37Var == null || !t37Var.c()) {
            return;
        }
        this.d = t37Var;
    }

    public final boolean a(ck ckVar) {
        t37 t37Var = ckVar.d;
        wxb wxbVar = ckVar.b;
        if (t37Var == null) {
            return this.b != ckVar.c;
        }
        long j = this.c;
        if (j == -1) {
            return false;
        }
        if (t37Var.d > j) {
            return true;
        }
        t37 t37Var2 = this.d;
        if (t37Var2 == null) {
            return false;
        }
        int i = t37Var2.b;
        int b = wxbVar.b(t37Var.a);
        int b2 = wxbVar.b(t37Var2.a);
        if (t37Var.d < t37Var2.d || b < b2) {
            return false;
        }
        if (b > b2) {
            return true;
        }
        if (!t37Var.c()) {
            int i2 = t37Var.e;
            return i2 == -1 || i2 > i;
        }
        int i3 = t37Var.b;
        int i4 = t37Var.c;
        if (i3 <= i) {
            return i3 == i && i4 > t37Var2.c;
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
        t37 t37Var;
        int i = this.b;
        if (i < wxbVar.o()) {
            ne3 ne3Var = this.g;
            vxb vxbVar = ne3Var.a;
            wxbVar.n(i, vxbVar);
            for (int i2 = vxbVar.m; i2 <= vxbVar.n; i2++) {
                int b = wxbVar2.b(wxbVar.l(i2));
                if (b != -1) {
                    i = wxbVar2.f(b, ne3Var.b, false).c;
                    break;
                }
            }
            i = -1;
        }
        this.b = i;
        return i != -1 && ((t37Var = this.d) == null || wxbVar2.b(t37Var.a) != -1);
    }
}
