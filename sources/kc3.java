// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kc3 {
    public final String a;
    public int b;
    public long c;
    public final c17 d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ lc3 g;

    public kc3(lc3 lc3Var, String str, int i, c17 c17Var) {
        this.g = lc3Var;
        this.a = str;
        this.b = i;
        this.c = c17Var == null ? -1L : c17Var.d;
        if (c17Var == null || !c17Var.c()) {
            return;
        }
        this.d = c17Var;
    }

    public final boolean a(cl clVar) {
        c17 c17Var = clVar.d;
        dze dzeVar = clVar.b;
        if (c17Var == null) {
            return this.b != clVar.c;
        }
        long j = this.c;
        if (j == -1) {
            return false;
        }
        if (c17Var.d > j) {
            return true;
        }
        c17 c17Var2 = this.d;
        if (c17Var2 == null) {
            return false;
        }
        int i = c17Var2.b;
        int b = dzeVar.b(c17Var.a);
        int b2 = dzeVar.b(c17Var2.a);
        if (c17Var.d < c17Var2.d || b < b2) {
            return false;
        }
        if (b > b2) {
            return true;
        }
        if (!c17Var.c()) {
            int i2 = c17Var.e;
            return i2 == -1 || i2 > i;
        }
        int i3 = c17Var.b;
        int i4 = c17Var.c;
        if (i3 <= i) {
            return i3 == i && i4 > c17Var2.c;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if (r0 < r8.o()) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(dze dzeVar, dze dzeVar2) {
        c17 c17Var;
        int i = this.b;
        if (i < dzeVar.o()) {
            lc3 lc3Var = this.g;
            cze czeVar = lc3Var.a;
            dzeVar.n(i, czeVar);
            for (int i2 = czeVar.m; i2 <= czeVar.n; i2++) {
                int b = dzeVar2.b(dzeVar.l(i2));
                if (b != -1) {
                    i = dzeVar2.f(b, lc3Var.b, false).c;
                    break;
                }
            }
            i = -1;
        }
        this.b = i;
        return i != -1 && ((c17Var = this.d) == null || dzeVar2.b(c17Var.a) != -1);
    }
}
