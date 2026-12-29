// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class gf3 {
    public final String a;
    public int b;
    public long c;
    public final h77 d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ hf3 g;

    public gf3(hf3 hf3Var, String str, int i, h77 h77Var) {
        this.g = hf3Var;
        this.a = str;
        this.b = i;
        this.c = h77Var == null ? -1L : h77Var.d;
        if (h77Var == null || !h77Var.c()) {
            return;
        }
        this.d = h77Var;
    }

    public final boolean a(al alVar) {
        h77 h77Var = alVar.d;
        dqe dqeVar = alVar.b;
        if (h77Var == null) {
            return this.b != alVar.c;
        }
        long j = this.c;
        if (j == -1) {
            return false;
        }
        if (h77Var.d > j) {
            return true;
        }
        h77 h77Var2 = this.d;
        if (h77Var2 == null) {
            return false;
        }
        int i = h77Var2.b;
        int b = dqeVar.b(h77Var.a);
        int b2 = dqeVar.b(h77Var2.a);
        if (h77Var.d < h77Var2.d || b < b2) {
            return false;
        }
        if (b > b2) {
            return true;
        }
        if (!h77Var.c()) {
            int i2 = h77Var.e;
            return i2 == -1 || i2 > i;
        }
        int i3 = h77Var.b;
        int i4 = h77Var.c;
        if (i3 <= i) {
            return i3 == i && i4 > h77Var2.c;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if (r0 < r8.o()) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(dqe dqeVar, dqe dqeVar2) {
        h77 h77Var;
        int i = this.b;
        if (i < dqeVar.o()) {
            hf3 hf3Var = this.g;
            cqe cqeVar = hf3Var.a;
            dqeVar.n(i, cqeVar);
            for (int i2 = cqeVar.m; i2 <= cqeVar.n; i2++) {
                int b = dqeVar2.b(dqeVar.l(i2));
                if (b != -1) {
                    i = dqeVar2.f(b, hf3Var.b, false).c;
                    break;
                }
            }
            i = -1;
        }
        this.b = i;
        return i != -1 && ((h77Var = this.d) == null || dqeVar2.b(h77Var.a) != -1);
    }
}
