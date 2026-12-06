// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class re3 {
    public final String a;
    public int b;
    public long c;
    public final j47 d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ se3 g;

    public re3(se3 se3Var, String str, int i, j47 j47Var) {
        this.g = se3Var;
        this.a = str;
        this.b = i;
        this.c = j47Var == null ? -1L : j47Var.d;
        if (j47Var == null || !j47Var.c()) {
            return;
        }
        this.d = j47Var;
    }

    public final boolean a(ik ikVar) {
        j47 j47Var = ikVar.d;
        uzb uzbVar = ikVar.b;
        if (j47Var == null) {
            return this.b != ikVar.c;
        }
        long j = this.c;
        if (j == -1) {
            return false;
        }
        if (j47Var.d > j) {
            return true;
        }
        j47 j47Var2 = this.d;
        if (j47Var2 == null) {
            return false;
        }
        int i = j47Var2.b;
        int b = uzbVar.b(j47Var.a);
        int b2 = uzbVar.b(j47Var2.a);
        if (j47Var.d < j47Var2.d || b < b2) {
            return false;
        }
        if (b > b2) {
            return true;
        }
        if (!j47Var.c()) {
            int i2 = j47Var.e;
            return i2 == -1 || i2 > i;
        }
        int i3 = j47Var.b;
        int i4 = j47Var.c;
        if (i3 <= i) {
            return i3 == i && i4 > j47Var2.c;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if (r0 < r8.o()) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(uzb uzbVar, uzb uzbVar2) {
        j47 j47Var;
        int i = this.b;
        if (i < uzbVar.o()) {
            se3 se3Var = this.g;
            tzb tzbVar = se3Var.a;
            uzbVar.n(i, tzbVar);
            for (int i2 = tzbVar.m; i2 <= tzbVar.n; i2++) {
                int b = uzbVar2.b(uzbVar.l(i2));
                if (b != -1) {
                    i = uzbVar2.f(b, se3Var.b, false).c;
                    break;
                }
            }
            i = -1;
        }
        this.b = i;
        return i != -1 && ((j47Var = this.d) == null || uzbVar2.b(j47Var.a) != -1);
    }
}
