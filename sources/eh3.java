// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class eh3 {
    public final String a;
    public int b;
    public long c;
    public final sb7 d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ fh3 g;

    public eh3(fh3 fh3Var, String str, int i, sb7 sb7Var) {
        this.g = fh3Var;
        this.a = str;
        this.b = i;
        this.c = sb7Var == null ? -1L : sb7Var.d;
        if (sb7Var == null || !sb7Var.c()) {
            return;
        }
        this.d = sb7Var;
    }

    public final boolean a(pk pkVar) {
        sb7 sb7Var = pkVar.d;
        uac uacVar = pkVar.b;
        if (sb7Var == null) {
            return this.b != pkVar.c;
        }
        long j = this.c;
        if (j == -1) {
            return false;
        }
        if (sb7Var.d > j) {
            return true;
        }
        sb7 sb7Var2 = this.d;
        if (sb7Var2 == null) {
            return false;
        }
        int i = sb7Var2.b;
        int b = uacVar.b(sb7Var.a);
        int b2 = uacVar.b(sb7Var2.a);
        if (sb7Var.d < sb7Var2.d || b < b2) {
            return false;
        }
        if (b > b2) {
            return true;
        }
        if (!sb7Var.c()) {
            int i2 = sb7Var.e;
            return i2 == -1 || i2 > i;
        }
        int i3 = sb7Var.b;
        int i4 = sb7Var.c;
        if (i3 <= i) {
            return i3 == i && i4 > sb7Var2.c;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if (r0 < r8.o()) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(uac uacVar, uac uacVar2) {
        sb7 sb7Var;
        int i = this.b;
        if (i < uacVar.o()) {
            fh3 fh3Var = this.g;
            tac tacVar = fh3Var.a;
            uacVar.n(i, tacVar);
            for (int i2 = tacVar.m; i2 <= tacVar.n; i2++) {
                int b = uacVar2.b(uacVar.l(i2));
                if (b != -1) {
                    i = uacVar2.f(b, fh3Var.b, false).c;
                    break;
                }
            }
            i = -1;
        }
        this.b = i;
        return i != -1 && ((sb7Var = this.d) == null || uacVar2.b(sb7Var.a) != -1);
    }
}
