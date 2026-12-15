// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class if3 {
    public final String a;
    public int b;
    public long c;
    public final z57 d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ jf3 g;

    public if3(jf3 jf3Var, String str, int i, z57 z57Var) {
        this.g = jf3Var;
        this.a = str;
        this.b = i;
        this.c = z57Var == null ? -1L : z57Var.d;
        if (z57Var == null || !z57Var.c()) {
            return;
        }
        this.d = z57Var;
    }

    public final boolean a(ok okVar) {
        z57 z57Var = okVar.d;
        h2c h2cVar = okVar.b;
        if (z57Var == null) {
            return this.b != okVar.c;
        }
        long j = this.c;
        if (j == -1) {
            return false;
        }
        if (z57Var.d > j) {
            return true;
        }
        z57 z57Var2 = this.d;
        if (z57Var2 == null) {
            return false;
        }
        int i = z57Var2.b;
        int b = h2cVar.b(z57Var.a);
        int b2 = h2cVar.b(z57Var2.a);
        if (z57Var.d < z57Var2.d || b < b2) {
            return false;
        }
        if (b > b2) {
            return true;
        }
        if (!z57Var.c()) {
            int i2 = z57Var.e;
            return i2 == -1 || i2 > i;
        }
        int i3 = z57Var.b;
        int i4 = z57Var.c;
        if (i3 <= i) {
            return i3 == i && i4 > z57Var2.c;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if (r0 < r8.o()) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(h2c h2cVar, h2c h2cVar2) {
        z57 z57Var;
        int i = this.b;
        if (i < h2cVar.o()) {
            jf3 jf3Var = this.g;
            g2c g2cVar = jf3Var.a;
            h2cVar.n(i, g2cVar);
            for (int i2 = g2cVar.m; i2 <= g2cVar.n; i2++) {
                int b = h2cVar2.b(h2cVar.l(i2));
                if (b != -1) {
                    i = h2cVar2.f(b, jf3Var.b, false).c;
                    break;
                }
            }
            i = -1;
        }
        this.b = i;
        return i != -1 && ((z57Var = this.d) == null || h2cVar2.b(z57Var.a) != -1);
    }
}
