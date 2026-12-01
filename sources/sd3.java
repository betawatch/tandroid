// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class sd3 {
    public final String a;
    public int b;
    public long c;
    public final z27 d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ td3 g;

    public sd3(td3 td3Var, String str, int i, z27 z27Var) {
        this.g = td3Var;
        this.a = str;
        this.b = i;
        this.c = z27Var == null ? -1L : z27Var.d;
        if (z27Var == null || !z27Var.c()) {
            return;
        }
        this.d = z27Var;
    }

    public final boolean a(tj tjVar) {
        z27 z27Var = tjVar.d;
        cxb cxbVar = tjVar.b;
        if (z27Var == null) {
            return this.b != tjVar.c;
        }
        long j = this.c;
        if (j == -1) {
            return false;
        }
        if (z27Var.d > j) {
            return true;
        }
        z27 z27Var2 = this.d;
        if (z27Var2 == null) {
            return false;
        }
        int i = z27Var2.b;
        int b = cxbVar.b(z27Var.a);
        int b2 = cxbVar.b(z27Var2.a);
        if (z27Var.d < z27Var2.d || b < b2) {
            return false;
        }
        if (b > b2) {
            return true;
        }
        if (!z27Var.c()) {
            int i2 = z27Var.e;
            return i2 == -1 || i2 > i;
        }
        int i3 = z27Var.b;
        int i4 = z27Var.c;
        if (i3 <= i) {
            return i3 == i && i4 > z27Var2.c;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if (r0 < r8.o()) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(cxb cxbVar, cxb cxbVar2) {
        z27 z27Var;
        int i = this.b;
        if (i < cxbVar.o()) {
            td3 td3Var = this.g;
            bxb bxbVar = td3Var.a;
            cxbVar.n(i, bxbVar);
            for (int i2 = bxbVar.m; i2 <= bxbVar.n; i2++) {
                int b = cxbVar2.b(cxbVar.l(i2));
                if (b != -1) {
                    i = cxbVar2.f(b, td3Var.b, false).c;
                    break;
                }
            }
            i = -1;
        }
        this.b = i;
        return i != -1 && ((z27Var = this.d) == null || cxbVar2.b(z27Var.a) != -1);
    }
}
