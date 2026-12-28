// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ff3 {
    public final String a;
    public int b;
    public long c;
    public final a67 d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ gf3 g;

    public ff3(gf3 gf3Var, String str, int i, a67 a67Var) {
        this.g = gf3Var;
        this.a = str;
        this.b = i;
        this.c = a67Var == null ? -1L : a67Var.d;
        if (a67Var == null || !a67Var.c()) {
            return;
        }
        this.d = a67Var;
    }

    public final boolean a(al alVar) {
        a67 a67Var = alVar.d;
        cne cneVar = alVar.b;
        if (a67Var == null) {
            return this.b != alVar.c;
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
        int b = cneVar.b(a67Var.a);
        int b2 = cneVar.b(a67Var2.a);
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
    public final boolean b(cne cneVar, cne cneVar2) {
        a67 a67Var;
        int i = this.b;
        if (i < cneVar.o()) {
            gf3 gf3Var = this.g;
            bne bneVar = gf3Var.a;
            cneVar.n(i, bneVar);
            for (int i2 = bneVar.m; i2 <= bneVar.n; i2++) {
                int b = cneVar2.b(cneVar.l(i2));
                if (b != -1) {
                    i = cneVar2.f(b, gf3Var.b, false).c;
                    break;
                }
            }
            i = -1;
        }
        this.b = i;
        return i != -1 && ((a67Var = this.d) == null || cneVar2.b(a67Var.a) != -1);
    }
}
