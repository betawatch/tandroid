// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ii3 {
    public final String a;
    public int b;
    public long c;
    public final fd7 d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ ji3 g;

    public ii3(ji3 ji3Var, String str, int i, fd7 fd7Var) {
        this.g = ji3Var;
        this.a = str;
        this.b = i;
        this.c = fd7Var == null ? -1L : fd7Var.d;
        if (fd7Var == null || !fd7Var.c()) {
            return;
        }
        this.d = fd7Var;
    }

    public final boolean a(pl plVar) {
        fd7 fd7Var = plVar.d;
        wcc wccVar = plVar.b;
        if (fd7Var == null) {
            return this.b != plVar.c;
        }
        long j = this.c;
        if (j == -1) {
            return false;
        }
        if (fd7Var.d > j) {
            return true;
        }
        fd7 fd7Var2 = this.d;
        if (fd7Var2 == null) {
            return false;
        }
        int i = fd7Var2.b;
        int b = wccVar.b(fd7Var.a);
        int b2 = wccVar.b(fd7Var2.a);
        if (fd7Var.d < fd7Var2.d || b < b2) {
            return false;
        }
        if (b > b2) {
            return true;
        }
        if (!fd7Var.c()) {
            int i2 = fd7Var.e;
            return i2 == -1 || i2 > i;
        }
        int i3 = fd7Var.b;
        int i4 = fd7Var.c;
        if (i3 <= i) {
            return i3 == i && i4 > fd7Var2.c;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if (r0 < r8.o()) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(wcc wccVar, wcc wccVar2) {
        fd7 fd7Var;
        int i = this.b;
        if (i < wccVar.o()) {
            ji3 ji3Var = this.g;
            vcc vccVar = ji3Var.a;
            wccVar.n(i, vccVar);
            for (int i2 = vccVar.m; i2 <= vccVar.n; i2++) {
                int b = wccVar2.b(wccVar.l(i2));
                if (b != -1) {
                    i = wccVar2.f(b, ji3Var.b, false).c;
                    break;
                }
            }
            i = -1;
        }
        this.b = i;
        return i != -1 && ((fd7Var = this.d) == null || wccVar2.b(fd7Var.a) != -1);
    }
}
