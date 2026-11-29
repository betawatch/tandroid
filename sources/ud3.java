// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ud3 {
    public final String a;
    public int b;
    public long c;
    public final s17 d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ vd3 g;

    public ud3(vd3 vd3Var, String str, int i, s17 s17Var) {
        this.g = vd3Var;
        this.a = str;
        this.b = i;
        this.c = s17Var == null ? -1L : s17Var.d;
        if (s17Var == null || !s17Var.c()) {
            return;
        }
        this.d = s17Var;
    }

    public final boolean a(uk ukVar) {
        s17 s17Var = ukVar.d;
        cvb cvbVar = ukVar.b;
        if (s17Var == null) {
            return this.b != ukVar.c;
        }
        long j = this.c;
        if (j == -1) {
            return false;
        }
        if (s17Var.d > j) {
            return true;
        }
        s17 s17Var2 = this.d;
        if (s17Var2 == null) {
            return false;
        }
        int i = s17Var2.b;
        int b = cvbVar.b(s17Var.a);
        int b2 = cvbVar.b(s17Var2.a);
        if (s17Var.d < s17Var2.d || b < b2) {
            return false;
        }
        if (b > b2) {
            return true;
        }
        if (!s17Var.c()) {
            int i2 = s17Var.e;
            return i2 == -1 || i2 > i;
        }
        int i3 = s17Var.b;
        int i4 = s17Var.c;
        if (i3 <= i) {
            return i3 == i && i4 > s17Var2.c;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if (r0 < r8.o()) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(cvb cvbVar, cvb cvbVar2) {
        s17 s17Var;
        int i = this.b;
        if (i < cvbVar.o()) {
            vd3 vd3Var = this.g;
            bvb bvbVar = vd3Var.a;
            cvbVar.n(i, bvbVar);
            for (int i2 = bvbVar.m; i2 <= bvbVar.n; i2++) {
                int b = cvbVar2.b(cvbVar.l(i2));
                if (b != -1) {
                    i = cvbVar2.f(b, vd3Var.b, false).c;
                    break;
                }
            }
            i = -1;
        }
        this.b = i;
        return i != -1 && ((s17Var = this.d) == null || cvbVar2.b(s17Var.a) != -1);
    }
}
