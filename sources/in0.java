// default package

import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class in0 implements bb4 {
    public final /* synthetic */ byte a;
    public final cwa b;

    public in0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new cwa(35152, 2, "image/png");
                break;
            default:
                this.b = new cwa(16973, 2, "image/bmp");
                break;
        }
    }

    @Override // bb4
    public final bb4 a() {
        byte b = this.a;
        return this;
    }

    @Override // bb4
    public final int b(cb4 cb4Var, e31 e31Var) {
        byte b = this.a;
        cwa cwaVar = this.b;
        switch (b) {
        }
        return cwaVar.b(cb4Var, e31Var);
    }

    @Override // bb4
    public final boolean c(cb4 cb4Var) {
        byte b = this.a;
        cwa cwaVar = this.b;
        switch (b) {
        }
        return cwaVar.c(cb4Var);
    }

    @Override // bb4
    public final void d(long j, long j2) {
        byte b = this.a;
        cwa cwaVar = this.b;
        switch (b) {
            case 0:
                cwaVar.d(j, j2);
                break;
            default:
                cwaVar.d(j, j2);
                break;
        }
    }

    @Override // bb4
    public final List e() {
        byte b = this.a;
        wu5 wu5Var = yu5.b;
        return ii9.e;
    }

    @Override // bb4
    public final void f(db4 db4Var) {
        byte b = this.a;
        cwa cwaVar = this.b;
        switch (b) {
            case 0:
                cwaVar.f(db4Var);
                break;
            default:
                cwaVar.f(db4Var);
                break;
        }
    }

    @Override // bb4
    public final void release() {
        byte b = this.a;
    }

    private final void g() {
    }

    private final void h() {
    }
}
