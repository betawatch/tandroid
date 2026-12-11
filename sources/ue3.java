// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ue3 {
    public final String a;
    public int b;
    public long c;
    public final b57 d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ ve3 g;

    public ue3(ve3 ve3Var, String str, int i, b57 b57Var) {
        this.g = ve3Var;
        this.a = str;
        this.b = i;
        this.c = b57Var == null ? -1L : b57Var.d;
        if (b57Var == null || !b57Var.c()) {
            return;
        }
        this.d = b57Var;
    }

    public final boolean a(nk nkVar) {
        b57 b57Var = nkVar.d;
        j0c j0cVar = nkVar.b;
        if (b57Var == null) {
            return this.b != nkVar.c;
        }
        long j = this.c;
        if (j == -1) {
            return false;
        }
        if (b57Var.d > j) {
            return true;
        }
        b57 b57Var2 = this.d;
        if (b57Var2 == null) {
            return false;
        }
        int i = b57Var2.b;
        int b = j0cVar.b(b57Var.a);
        int b2 = j0cVar.b(b57Var2.a);
        if (b57Var.d < b57Var2.d || b < b2) {
            return false;
        }
        if (b > b2) {
            return true;
        }
        if (!b57Var.c()) {
            int i2 = b57Var.e;
            return i2 == -1 || i2 > i;
        }
        int i3 = b57Var.b;
        int i4 = b57Var.c;
        if (i3 <= i) {
            return i3 == i && i4 > b57Var2.c;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if (r0 < r8.o()) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(j0c j0cVar, j0c j0cVar2) {
        b57 b57Var;
        int i = this.b;
        if (i < j0cVar.o()) {
            ve3 ve3Var = this.g;
            i0c i0cVar = ve3Var.a;
            j0cVar.n(i, i0cVar);
            for (int i2 = i0cVar.m; i2 <= i0cVar.n; i2++) {
                int b = j0cVar2.b(j0cVar.l(i2));
                if (b != -1) {
                    i = j0cVar2.f(b, ve3Var.b, false).c;
                    break;
                }
            }
            i = -1;
        }
        this.b = i;
        return i != -1 && ((b57Var = this.d) == null || j0cVar2.b(b57Var.a) != -1);
    }
}
