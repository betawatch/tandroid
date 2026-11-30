// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class h86 extends y1 {
    public final f86 a;
    public boolean b;
    public int c;

    public h86(f86 f86Var) {
        this.a = f86Var;
    }

    @Override // y1
    public final boolean b(hk0 hk0Var) {
        if (!(hk0Var instanceof m86)) {
            return false;
        }
        if (this.b && this.c == 1) {
            this.b = false;
        }
        return true;
    }

    @Override // y1
    public final hk0 e() {
        return this.a;
    }

    @Override // y1
    public final boolean f() {
        return true;
    }

    @Override // y1
    public final zk2 h(wp3 wp3Var) {
        if (wp3Var.h) {
            this.b = true;
            this.c = 0;
        } else if (this.b) {
            this.c++;
        }
        return zk2.a(wp3Var.b);
    }
}
