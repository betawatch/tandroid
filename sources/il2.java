// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class il2 implements x0a {
    public final x0a a;
    public final boolean b;
    public boolean c;
    public final /* synthetic */ jl2 d;

    public il2(jl2 jl2Var, x0a x0aVar, boolean z) {
        this.d = jl2Var;
        this.a = x0aVar;
        this.b = z;
    }

    @Override // x0a
    public final int a() {
        int a = this.a.a();
        if (this.d.r != Long.MIN_VALUE) {
            a |= 1;
        }
        return this.b ? (a & (-3)) | 4 : a;
    }

    @Override // x0a
    public final void f() {
        this.a.f();
    }

    @Override // x0a
    public final boolean j() {
        return !this.d.b() && this.a.j();
    }

    @Override // x0a
    public final int n(long j) {
        if (this.d.b()) {
            return -3;
        }
        return this.a.n(j);
    }

    @Override // x0a
    public final int o(dq4 dq4Var, bc3 bc3Var, int i) {
        jl2 jl2Var = this.d;
        if (jl2Var.b()) {
            return -3;
        }
        if (this.c) {
            bc3Var.setFlags(4);
            return -4;
        }
        long t = jl2Var.t();
        int o = this.a.o(dq4Var, bc3Var, i);
        if (jl2Var.h != -9223372036854775807L && o != -3) {
            jl2Var.h = -9223372036854775807L;
        }
        if (o != -5) {
            long j = jl2Var.r;
            if (j == Long.MIN_VALUE || ((o != -4 || bc3Var.e < j) && !(o == -3 && t == Long.MIN_VALUE && !bc3Var.d))) {
                return o;
            }
            bc3Var.clear();
            bc3Var.setFlags(4);
            this.c = true;
            return -4;
        }
        long j2 = jl2Var.n;
        long j3 = jl2Var.r;
        ur4 ur4Var = (ur4) dq4Var.c;
        ur4Var.getClass();
        int i2 = ur4Var.S;
        int i3 = ur4Var.R;
        if (i3 != 0 || i2 != 0) {
            if (j2 != 0) {
                i3 = 0;
            }
            if (j3 != Long.MIN_VALUE) {
                i2 = 0;
            }
            tr4 a = ur4Var.a();
            a.Q = i3;
            a.R = i2;
            dq4Var.c = new ur4(a);
        }
        return -5;
    }
}
