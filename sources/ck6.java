// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ck6 extends x1 {
    public final ak6 a;
    public boolean b;
    public int c;

    public ck6(ak6 ak6Var) {
        this.a = ak6Var;
    }

    @Override // x1
    public final boolean b(en0 en0Var) {
        if (!(en0Var instanceof hk6)) {
            return false;
        }
        if (this.b && this.c == 1) {
            this.b = false;
        }
        return true;
    }

    @Override // x1
    public final en0 e() {
        return this.a;
    }

    @Override // x1
    public final boolean f() {
        return true;
    }

    @Override // x1
    public final yo2 h(bw3 bw3Var) {
        if (bw3Var.h) {
            this.b = true;
            this.c = 0;
        } else if (this.b) {
            this.c++;
        }
        return yo2.a(bw3Var.b);
    }
}
