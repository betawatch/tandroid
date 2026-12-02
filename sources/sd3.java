// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class sd3 {
    public final String a;
    public int b;
    public long c;
    public final y27 d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ td3 g;

    public sd3(td3 td3Var, String str, int i, y27 y27Var) {
        this.g = td3Var;
        this.a = str;
        this.b = i;
        this.c = y27Var == null ? -1L : y27Var.d;
        if (y27Var == null || !y27Var.c()) {
            return;
        }
        this.d = y27Var;
    }

    public final boolean a(tj tjVar) {
        y27 y27Var = tjVar.d;
        exb exbVar = tjVar.b;
        if (y27Var == null) {
            return this.b != tjVar.c;
        }
        long j = this.c;
        if (j == -1) {
            return false;
        }
        if (y27Var.d > j) {
            return true;
        }
        y27 y27Var2 = this.d;
        if (y27Var2 == null) {
            return false;
        }
        int i = y27Var2.b;
        int b = exbVar.b(y27Var.a);
        int b2 = exbVar.b(y27Var2.a);
        if (y27Var.d < y27Var2.d || b < b2) {
            return false;
        }
        if (b > b2) {
            return true;
        }
        if (!y27Var.c()) {
            int i2 = y27Var.e;
            return i2 == -1 || i2 > i;
        }
        int i3 = y27Var.b;
        int i4 = y27Var.c;
        if (i3 <= i) {
            return i3 == i && i4 > y27Var2.c;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if (r0 < r8.o()) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(exb exbVar, exb exbVar2) {
        y27 y27Var;
        int i = this.b;
        if (i < exbVar.o()) {
            td3 td3Var = this.g;
            dxb dxbVar = td3Var.a;
            exbVar.n(i, dxbVar);
            for (int i2 = dxbVar.m; i2 <= dxbVar.n; i2++) {
                int b = exbVar2.b(exbVar.l(i2));
                if (b != -1) {
                    i = exbVar2.f(b, td3Var.b, false).c;
                    break;
                }
            }
            i = -1;
        }
        this.b = i;
        return i != -1 && ((y27Var = this.d) == null || exbVar2.b(y27Var.a) != -1);
    }
}
