// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class rn2 implements v9a {
    public final v9a a;
    public final boolean b;
    public boolean c;
    public final /* synthetic */ sn2 d;

    public rn2(sn2 sn2Var, v9a v9aVar, boolean z) {
        this.d = sn2Var;
        this.a = v9aVar;
        this.b = z;
    }

    @Override // v9a
    public final int a() {
        int a = this.a.a();
        if (this.d.s != Long.MIN_VALUE) {
            a |= 1;
        }
        return this.b ? (a & (-3)) | 4 : a;
    }

    @Override // v9a
    public final void b() {
        this.a.b();
    }

    @Override // v9a
    public final boolean j() {
        return !this.d.a() && this.a.j();
    }

    @Override // v9a
    public final int n(long j) {
        if (this.d.a()) {
            return -3;
        }
        return this.a.n(j);
    }

    @Override // v9a
    public final int u(si4 si4Var, se3 se3Var, int i) {
        sn2 sn2Var = this.d;
        if (sn2Var.a()) {
            return -3;
        }
        boolean z = sn2Var.x;
        v9a v9aVar = this.a;
        if (z) {
            int u = v9aVar.u(si4Var, se3Var, i);
            if (u != -5) {
                return u;
            }
            sn2.d(si4Var, sn2Var.r, sn2Var.s);
            return -5;
        }
        if (this.c) {
            se3Var.setFlags(4);
            return -4;
        }
        long t = sn2Var.t();
        int u2 = v9aVar.u(si4Var, se3Var, i);
        if (sn2Var.n != -9223372036854775807L && u2 != -3) {
            sn2Var.n = -9223372036854775807L;
        }
        if (u2 == -5) {
            sn2.d(si4Var, sn2Var.r, sn2Var.s);
            return -5;
        }
        long j = sn2Var.s;
        if (j == Long.MIN_VALUE || ((u2 != -4 || se3Var.e < j) && !(u2 == -3 && t == Long.MIN_VALUE && !se3Var.d))) {
            return u2;
        }
        se3Var.clear();
        se3Var.setFlags(4);
        this.c = true;
        return -4;
    }
}
