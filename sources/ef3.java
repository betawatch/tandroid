// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ef3 {
    public final String a;
    public int b;
    public long c;
    public final f77 d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ ff3 g;

    public ef3(ff3 ff3Var, String str, int i, f77 f77Var) {
        this.g = ff3Var;
        this.a = str;
        this.b = i;
        this.c = f77Var == null ? -1L : f77Var.d;
        if (f77Var == null || !f77Var.c()) {
            return;
        }
        this.d = f77Var;
    }

    public final boolean a(ok okVar) {
        f77 f77Var = okVar.d;
        y4c y4cVar = okVar.b;
        if (f77Var == null) {
            return this.b != okVar.c;
        }
        long j = this.c;
        if (j == -1) {
            return false;
        }
        if (f77Var.d > j) {
            return true;
        }
        f77 f77Var2 = this.d;
        if (f77Var2 == null) {
            return false;
        }
        int i = f77Var2.b;
        int b = y4cVar.b(f77Var.a);
        int b2 = y4cVar.b(f77Var2.a);
        if (f77Var.d < f77Var2.d || b < b2) {
            return false;
        }
        if (b > b2) {
            return true;
        }
        if (!f77Var.c()) {
            int i2 = f77Var.e;
            return i2 == -1 || i2 > i;
        }
        int i3 = f77Var.b;
        int i4 = f77Var.c;
        if (i3 <= i) {
            return i3 == i && i4 > f77Var2.c;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if (r0 < r8.o()) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(y4c y4cVar, y4c y4cVar2) {
        f77 f77Var;
        int i = this.b;
        if (i < y4cVar.o()) {
            ff3 ff3Var = this.g;
            x4c x4cVar = ff3Var.a;
            y4cVar.n(i, x4cVar);
            for (int i2 = x4cVar.m; i2 <= x4cVar.n; i2++) {
                int b = y4cVar2.b(y4cVar.l(i2));
                if (b != -1) {
                    i = y4cVar2.f(b, ff3Var.b, false).c;
                    break;
                }
            }
            i = -1;
        }
        this.b = i;
        return i != -1 && ((f77Var = this.d) == null || y4cVar2.b(f77Var.a) != -1);
    }
}
