// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class le3 {
    public final String a;
    public int b;
    public long c;
    public final d47 d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ me3 g;

    public le3(me3 me3Var, String str, int i, d47 d47Var) {
        this.g = me3Var;
        this.a = str;
        this.b = i;
        this.c = d47Var == null ? -1L : d47Var.d;
        if (d47Var == null || !d47Var.c()) {
            return;
        }
        this.d = d47Var;
    }

    public final boolean a(ck ckVar) {
        d47 d47Var = ckVar.d;
        nzb nzbVar = ckVar.b;
        if (d47Var == null) {
            return this.b != ckVar.c;
        }
        long j = this.c;
        if (j == -1) {
            return false;
        }
        if (d47Var.d > j) {
            return true;
        }
        d47 d47Var2 = this.d;
        if (d47Var2 == null) {
            return false;
        }
        int i = d47Var2.b;
        int b = nzbVar.b(d47Var.a);
        int b2 = nzbVar.b(d47Var2.a);
        if (d47Var.d < d47Var2.d || b < b2) {
            return false;
        }
        if (b > b2) {
            return true;
        }
        if (!d47Var.c()) {
            int i2 = d47Var.e;
            return i2 == -1 || i2 > i;
        }
        int i3 = d47Var.b;
        int i4 = d47Var.c;
        if (i3 <= i) {
            return i3 == i && i4 > d47Var2.c;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if (r0 < r8.o()) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(nzb nzbVar, nzb nzbVar2) {
        d47 d47Var;
        int i = this.b;
        if (i < nzbVar.o()) {
            me3 me3Var = this.g;
            mzb mzbVar = me3Var.a;
            nzbVar.n(i, mzbVar);
            for (int i2 = mzbVar.m; i2 <= mzbVar.n; i2++) {
                int b = nzbVar2.b(nzbVar.l(i2));
                if (b != -1) {
                    i = nzbVar2.f(b, me3Var.b, false).c;
                    break;
                }
            }
            i = -1;
        }
        this.b = i;
        return i != -1 && ((d47Var = this.d) == null || nzbVar2.b(d47Var.a) != -1);
    }
}
