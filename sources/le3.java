// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class le3 {
    public final String a;
    public int b;
    public long c;
    public final s37 d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ me3 g;

    public le3(me3 me3Var, String str, int i, s37 s37Var) {
        this.g = me3Var;
        this.a = str;
        this.b = i;
        this.c = s37Var == null ? -1L : s37Var.d;
        if (s37Var == null || !s37Var.c()) {
            return;
        }
        this.d = s37Var;
    }

    public final boolean a(bk bkVar) {
        s37 s37Var = bkVar.d;
        xxb xxbVar = bkVar.b;
        if (s37Var == null) {
            return this.b != bkVar.c;
        }
        long j = this.c;
        if (j == -1) {
            return false;
        }
        if (s37Var.d > j) {
            return true;
        }
        s37 s37Var2 = this.d;
        if (s37Var2 == null) {
            return false;
        }
        int i = s37Var2.b;
        int b = xxbVar.b(s37Var.a);
        int b2 = xxbVar.b(s37Var2.a);
        if (s37Var.d < s37Var2.d || b < b2) {
            return false;
        }
        if (b > b2) {
            return true;
        }
        if (!s37Var.c()) {
            int i2 = s37Var.e;
            return i2 == -1 || i2 > i;
        }
        int i3 = s37Var.b;
        int i4 = s37Var.c;
        if (i3 <= i) {
            return i3 == i && i4 > s37Var2.c;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if (r0 < r8.o()) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(xxb xxbVar, xxb xxbVar2) {
        s37 s37Var;
        int i = this.b;
        if (i < xxbVar.o()) {
            me3 me3Var = this.g;
            wxb wxbVar = me3Var.a;
            xxbVar.n(i, wxbVar);
            for (int i2 = wxbVar.m; i2 <= wxbVar.n; i2++) {
                int b = xxbVar2.b(xxbVar.l(i2));
                if (b != -1) {
                    i = xxbVar2.f(b, me3Var.b, false).c;
                    break;
                }
            }
            i = -1;
        }
        this.b = i;
        return i != -1 && ((s37Var = this.d) == null || xxbVar2.b(s37Var.a) != -1);
    }
}
