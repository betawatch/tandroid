// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ul2 implements u1a {
    public final u1a a;
    public final boolean b;
    public boolean c;
    public final /* synthetic */ vl2 d;

    public ul2(vl2 vl2Var, u1a u1aVar, boolean z) {
        this.d = vl2Var;
        this.a = u1aVar;
        this.b = z;
    }

    @Override // u1a
    public final int a() {
        int a = this.a.a();
        if (this.d.r != Long.MIN_VALUE) {
            a |= 1;
        }
        return this.b ? (a & (-3)) | 4 : a;
    }

    @Override // u1a
    public final void b() {
        this.a.b();
    }

    @Override // u1a
    public final boolean j() {
        return !this.d.b() && this.a.j();
    }

    @Override // u1a
    public final int o(long j) {
        if (this.d.b()) {
            return -3;
        }
        return this.a.o(j);
    }

    @Override // u1a
    public final int t(oq4 oq4Var, nc3 nc3Var, int i) {
        vl2 vl2Var = this.d;
        if (vl2Var.b()) {
            return -3;
        }
        if (this.c) {
            nc3Var.setFlags(4);
            return -4;
        }
        long v = vl2Var.v();
        int t = this.a.t(oq4Var, nc3Var, i);
        if (vl2Var.h != -9223372036854775807L && t != -3) {
            vl2Var.h = -9223372036854775807L;
        }
        if (t != -5) {
            long j = vl2Var.r;
            if (j == Long.MIN_VALUE || ((t != -4 || nc3Var.e < j) && !(t == -3 && v == Long.MIN_VALUE && !nc3Var.d))) {
                return t;
            }
            nc3Var.clear();
            nc3Var.setFlags(4);
            this.c = true;
            return -4;
        }
        long j2 = vl2Var.n;
        long j3 = vl2Var.r;
        fs4 fs4Var = (fs4) oq4Var.c;
        fs4Var.getClass();
        int i2 = fs4Var.S;
        int i3 = fs4Var.R;
        if (i3 != 0 || i2 != 0) {
            if (j2 != 0) {
                i3 = 0;
            }
            if (j3 != Long.MIN_VALUE) {
                i2 = 0;
            }
            es4 a = fs4Var.a();
            a.Q = i3;
            a.R = i2;
            oq4Var.c = new fs4(a);
        }
        return -5;
    }
}
