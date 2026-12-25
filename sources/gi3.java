// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class gi3 {
    public final String a;
    public int b;
    public long c;
    public final qc7 d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ hi3 g;

    public gi3(hi3 hi3Var, String str, int i, qc7 qc7Var) {
        this.g = hi3Var;
        this.a = str;
        this.b = i;
        this.c = qc7Var == null ? -1L : qc7Var.d;
        if (qc7Var == null || !qc7Var.c()) {
            return;
        }
        this.d = qc7Var;
    }

    public final boolean a(pl plVar) {
        qc7 qc7Var = plVar.d;
        lbc lbcVar = plVar.b;
        if (qc7Var == null) {
            return this.b != plVar.c;
        }
        long j = this.c;
        if (j == -1) {
            return false;
        }
        if (qc7Var.d > j) {
            return true;
        }
        qc7 qc7Var2 = this.d;
        if (qc7Var2 == null) {
            return false;
        }
        int i = qc7Var2.b;
        int b = lbcVar.b(qc7Var.a);
        int b2 = lbcVar.b(qc7Var2.a);
        if (qc7Var.d < qc7Var2.d || b < b2) {
            return false;
        }
        if (b > b2) {
            return true;
        }
        if (!qc7Var.c()) {
            int i2 = qc7Var.e;
            return i2 == -1 || i2 > i;
        }
        int i3 = qc7Var.b;
        int i4 = qc7Var.c;
        if (i3 <= i) {
            return i3 == i && i4 > qc7Var2.c;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if (r0 < r8.o()) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(lbc lbcVar, lbc lbcVar2) {
        qc7 qc7Var;
        int i = this.b;
        if (i < lbcVar.o()) {
            hi3 hi3Var = this.g;
            kbc kbcVar = hi3Var.a;
            lbcVar.n(i, kbcVar);
            for (int i2 = kbcVar.m; i2 <= kbcVar.n; i2++) {
                int b = lbcVar2.b(lbcVar.l(i2));
                if (b != -1) {
                    i = lbcVar2.f(b, hi3Var.b, false).c;
                    break;
                }
            }
            i = -1;
        }
        this.b = i;
        return i != -1 && ((qc7Var = this.d) == null || lbcVar2.b(qc7Var.a) != -1);
    }
}
