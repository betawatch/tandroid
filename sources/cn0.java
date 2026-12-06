// default package

import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class cn0 implements ia4 {
    public final /* synthetic */ byte a;
    public final aua b;

    public cn0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new aua(35152, 2, "image/png");
                break;
            default:
                this.b = new aua(16973, 2, "image/bmp");
                break;
        }
    }

    @Override // ia4
    public final ia4 a() {
        byte b = this.a;
        return this;
    }

    @Override // ia4
    public final int b(ja4 ja4Var, z21 z21Var) {
        byte b = this.a;
        aua auaVar = this.b;
        switch (b) {
        }
        return auaVar.b(ja4Var, z21Var);
    }

    @Override // ia4
    public final boolean c(ja4 ja4Var) {
        byte b = this.a;
        aua auaVar = this.b;
        switch (b) {
        }
        return auaVar.c(ja4Var);
    }

    @Override // ia4
    public final void d(long j, long j2) {
        byte b = this.a;
        aua auaVar = this.b;
        switch (b) {
            case 0:
                auaVar.d(j, j2);
                break;
            default:
                auaVar.d(j, j2);
                break;
        }
    }

    @Override // ia4
    public final List e() {
        byte b = this.a;
        ws5 ws5Var = ys5.b;
        return ig9.e;
    }

    @Override // ia4
    public final void f(ka4 ka4Var) {
        byte b = this.a;
        aua auaVar = this.b;
        switch (b) {
            case 0:
                auaVar.f(ka4Var);
                break;
            default:
                auaVar.f(ka4Var);
                break;
        }
    }

    @Override // ia4
    public final void release() {
        byte b = this.a;
    }

    private final void g() {
    }

    private final void h() {
    }
}
