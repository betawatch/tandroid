// default package

import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class in0 implements cb4 {
    public final /* synthetic */ byte a;
    public final fwa b;

    public in0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new fwa(35152, 2, "image/png");
                break;
            default:
                this.b = new fwa(16973, 2, "image/bmp");
                break;
        }
    }

    @Override // cb4
    public final cb4 a() {
        byte b = this.a;
        return this;
    }

    @Override // cb4
    public final int b(db4 db4Var, e31 e31Var) {
        byte b = this.a;
        fwa fwaVar = this.b;
        switch (b) {
        }
        return fwaVar.b(db4Var, e31Var);
    }

    @Override // cb4
    public final boolean c(db4 db4Var) {
        byte b = this.a;
        fwa fwaVar = this.b;
        switch (b) {
        }
        return fwaVar.c(db4Var);
    }

    @Override // cb4
    public final void d(long j, long j2) {
        byte b = this.a;
        fwa fwaVar = this.b;
        switch (b) {
            case 0:
                fwaVar.d(j, j2);
                break;
            default:
                fwaVar.d(j, j2);
                break;
        }
    }

    @Override // cb4
    public final List e() {
        byte b = this.a;
        zu5 zu5Var = bv5.b;
        return li9.e;
    }

    @Override // cb4
    public final void f(eb4 eb4Var) {
        byte b = this.a;
        fwa fwaVar = this.b;
        switch (b) {
            case 0:
                fwaVar.f(eb4Var);
                break;
            default:
                fwaVar.f(eb4Var);
                break;
        }
    }

    @Override // cb4
    public final void release() {
        byte b = this.a;
    }

    private final void g() {
    }

    private final void h() {
    }
}
