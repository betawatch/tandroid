// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class if3 {
    public final String a;
    public int b;
    public long c;
    public final c67 d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ jf3 g;

    public if3(jf3 jf3Var, String str, int i, c67 c67Var) {
        this.g = jf3Var;
        this.a = str;
        this.b = i;
        this.c = c67Var == null ? -1L : c67Var.d;
        if (c67Var == null || !c67Var.c()) {
            return;
        }
        this.d = c67Var;
    }

    public final boolean a(ok okVar) {
        c67 c67Var = okVar.d;
        l2c l2cVar = okVar.b;
        if (c67Var == null) {
            return this.b != okVar.c;
        }
        long j = this.c;
        if (j == -1) {
            return false;
        }
        if (c67Var.d > j) {
            return true;
        }
        c67 c67Var2 = this.d;
        if (c67Var2 == null) {
            return false;
        }
        int i = c67Var2.b;
        int b = l2cVar.b(c67Var.a);
        int b2 = l2cVar.b(c67Var2.a);
        if (c67Var.d < c67Var2.d || b < b2) {
            return false;
        }
        if (b > b2) {
            return true;
        }
        if (!c67Var.c()) {
            int i2 = c67Var.e;
            return i2 == -1 || i2 > i;
        }
        int i3 = c67Var.b;
        int i4 = c67Var.c;
        if (i3 <= i) {
            return i3 == i && i4 > c67Var2.c;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if (r0 < r8.o()) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(l2c l2cVar, l2c l2cVar2) {
        c67 c67Var;
        int i = this.b;
        if (i < l2cVar.o()) {
            jf3 jf3Var = this.g;
            k2c k2cVar = jf3Var.a;
            l2cVar.n(i, k2cVar);
            for (int i2 = k2cVar.m; i2 <= k2cVar.n; i2++) {
                int b = l2cVar2.b(l2cVar.l(i2));
                if (b != -1) {
                    i = l2cVar2.f(b, jf3Var.b, false).c;
                    break;
                }
            }
            i = -1;
        }
        this.b = i;
        return i != -1 && ((c67Var = this.d) == null || l2cVar2.b(c67Var.a) != -1);
    }
}
