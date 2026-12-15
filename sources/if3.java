// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class if3 {
    public final String a;
    public int b;
    public long c;
    public final w57 d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ jf3 g;

    public if3(jf3 jf3Var, String str, int i, w57 w57Var) {
        this.g = jf3Var;
        this.a = str;
        this.b = i;
        this.c = w57Var == null ? -1L : w57Var.d;
        if (w57Var == null || !w57Var.c()) {
            return;
        }
        this.d = w57Var;
    }

    public final boolean a(ok okVar) {
        w57 w57Var = okVar.d;
        a2c a2cVar = okVar.b;
        if (w57Var == null) {
            return this.b != okVar.c;
        }
        long j = this.c;
        if (j == -1) {
            return false;
        }
        if (w57Var.d > j) {
            return true;
        }
        w57 w57Var2 = this.d;
        if (w57Var2 == null) {
            return false;
        }
        int i = w57Var2.b;
        int b = a2cVar.b(w57Var.a);
        int b2 = a2cVar.b(w57Var2.a);
        if (w57Var.d < w57Var2.d || b < b2) {
            return false;
        }
        if (b > b2) {
            return true;
        }
        if (!w57Var.c()) {
            int i2 = w57Var.e;
            return i2 == -1 || i2 > i;
        }
        int i3 = w57Var.b;
        int i4 = w57Var.c;
        if (i3 <= i) {
            return i3 == i && i4 > w57Var2.c;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if (r0 < r8.o()) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(a2c a2cVar, a2c a2cVar2) {
        w57 w57Var;
        int i = this.b;
        if (i < a2cVar.o()) {
            jf3 jf3Var = this.g;
            z1c z1cVar = jf3Var.a;
            a2cVar.n(i, z1cVar);
            for (int i2 = z1cVar.m; i2 <= z1cVar.n; i2++) {
                int b = a2cVar2.b(a2cVar.l(i2));
                if (b != -1) {
                    i = a2cVar2.f(b, jf3Var.b, false).c;
                    break;
                }
            }
            i = -1;
        }
        this.b = i;
        return i != -1 && ((w57Var = this.d) == null || a2cVar2.b(w57Var.a) != -1);
    }
}
