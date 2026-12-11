// default package

import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class in0 implements la4 {
    public final /* synthetic */ byte a;
    public final rua b;

    public in0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new rua(35152, 2, "image/png");
                break;
            default:
                this.b = new rua(16973, 2, "image/bmp");
                break;
        }
    }

    @Override // la4
    public final la4 a() {
        byte b = this.a;
        return this;
    }

    @Override // la4
    public final int b(ma4 ma4Var, e31 e31Var) {
        byte b = this.a;
        rua ruaVar = this.b;
        switch (b) {
        }
        return ruaVar.b(ma4Var, e31Var);
    }

    @Override // la4
    public final boolean c(ma4 ma4Var) {
        byte b = this.a;
        rua ruaVar = this.b;
        switch (b) {
        }
        return ruaVar.c(ma4Var);
    }

    @Override // la4
    public final void d(long j, long j2) {
        byte b = this.a;
        rua ruaVar = this.b;
        switch (b) {
            case 0:
                ruaVar.d(j, j2);
                break;
            default:
                ruaVar.d(j, j2);
                break;
        }
    }

    @Override // la4
    public final List e() {
        byte b = this.a;
        zt5 zt5Var = bu5.b;
        return dh9.e;
    }

    @Override // la4
    public final void f(na4 na4Var) {
        byte b = this.a;
        rua ruaVar = this.b;
        switch (b) {
            case 0:
                ruaVar.f(na4Var);
                break;
            default:
                ruaVar.f(na4Var);
                break;
        }
    }

    @Override // la4
    public final void release() {
        byte b = this.a;
    }

    private final void g() {
    }

    private final void h() {
    }
}
