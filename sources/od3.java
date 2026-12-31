// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class od3 {
    public final String a;
    public int b;
    public long c;
    public final k37 d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ pd3 g;

    public od3(pd3 pd3Var, String str, int i, k37 k37Var) {
        this.g = pd3Var;
        this.a = str;
        this.b = i;
        this.c = k37Var == null ? -1L : k37Var.d;
        if (k37Var == null || !k37Var.c()) {
            return;
        }
        this.d = k37Var;
    }

    public final boolean a(cl clVar) {
        k37 k37Var = clVar.d;
        zye zyeVar = clVar.b;
        if (k37Var == null) {
            return this.b != clVar.c;
        }
        long j = this.c;
        if (j == -1) {
            return false;
        }
        if (k37Var.d > j) {
            return true;
        }
        k37 k37Var2 = this.d;
        if (k37Var2 == null) {
            return false;
        }
        int i = k37Var2.b;
        int b = zyeVar.b(k37Var.a);
        int b2 = zyeVar.b(k37Var2.a);
        if (k37Var.d < k37Var2.d || b < b2) {
            return false;
        }
        if (b > b2) {
            return true;
        }
        if (!k37Var.c()) {
            int i2 = k37Var.e;
            return i2 == -1 || i2 > i;
        }
        int i3 = k37Var.b;
        int i4 = k37Var.c;
        if (i3 <= i) {
            return i3 == i && i4 > k37Var2.c;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if (r0 < r8.o()) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(zye zyeVar, zye zyeVar2) {
        k37 k37Var;
        int i = this.b;
        if (i < zyeVar.o()) {
            pd3 pd3Var = this.g;
            yye yyeVar = pd3Var.a;
            zyeVar.n(i, yyeVar);
            for (int i2 = yyeVar.m; i2 <= yyeVar.n; i2++) {
                int b = zyeVar2.b(zyeVar.l(i2));
                if (b != -1) {
                    i = zyeVar2.f(b, pd3Var.b, false).c;
                    break;
                }
            }
            i = -1;
        }
        this.b = i;
        return i != -1 && ((k37Var = this.d) == null || zyeVar2.b(k37Var.a) != -1);
    }
}
