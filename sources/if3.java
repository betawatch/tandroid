// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class if3 {
    public final String a;
    public int b;
    public long c;
    public final a67 d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ jf3 g;

    public if3(jf3 jf3Var, String str, int i, a67 a67Var) {
        this.g = jf3Var;
        this.a = str;
        this.b = i;
        this.c = a67Var == null ? -1L : a67Var.d;
        if (a67Var == null || !a67Var.c()) {
            return;
        }
        this.d = a67Var;
    }

    public final boolean a(ok okVar) {
        a67 a67Var = okVar.d;
        j2c j2cVar = okVar.b;
        if (a67Var == null) {
            return this.b != okVar.c;
        }
        long j = this.c;
        if (j == -1) {
            return false;
        }
        if (a67Var.d > j) {
            return true;
        }
        a67 a67Var2 = this.d;
        if (a67Var2 == null) {
            return false;
        }
        int i = a67Var2.b;
        int b = j2cVar.b(a67Var.a);
        int b2 = j2cVar.b(a67Var2.a);
        if (a67Var.d < a67Var2.d || b < b2) {
            return false;
        }
        if (b > b2) {
            return true;
        }
        if (!a67Var.c()) {
            int i2 = a67Var.e;
            return i2 == -1 || i2 > i;
        }
        int i3 = a67Var.b;
        int i4 = a67Var.c;
        if (i3 <= i) {
            return i3 == i && i4 > a67Var2.c;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if (r0 < r8.o()) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(j2c j2cVar, j2c j2cVar2) {
        a67 a67Var;
        int i = this.b;
        if (i < j2cVar.o()) {
            jf3 jf3Var = this.g;
            i2c i2cVar = jf3Var.a;
            j2cVar.n(i, i2cVar);
            for (int i2 = i2cVar.m; i2 <= i2cVar.n; i2++) {
                int b = j2cVar2.b(j2cVar.l(i2));
                if (b != -1) {
                    i = j2cVar2.f(b, jf3Var.b, false).c;
                    break;
                }
            }
            i = -1;
        }
        this.b = i;
        return i != -1 && ((a67Var = this.d) == null || j2cVar2.b(a67Var.a) != -1);
    }
}
