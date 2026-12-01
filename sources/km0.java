// default package

import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class km0 implements l94 {
    public final /* synthetic */ byte a;
    public final kra b;

    public km0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new kra(35152, 2, "image/png");
                break;
            default:
                this.b = new kra(16973, 2, "image/bmp");
                break;
        }
    }

    @Override // l94
    public final l94 a() {
        byte b = this.a;
        return this;
    }

    @Override // l94
    public final int b(m94 m94Var, h21 h21Var) {
        byte b = this.a;
        kra kraVar = this.b;
        switch (b) {
        }
        return kraVar.b(m94Var, h21Var);
    }

    @Override // l94
    public final boolean c(m94 m94Var) {
        byte b = this.a;
        kra kraVar = this.b;
        switch (b) {
        }
        return kraVar.c(m94Var);
    }

    @Override // l94
    public final void d(long j, long j2) {
        byte b = this.a;
        kra kraVar = this.b;
        switch (b) {
            case 0:
                kraVar.d(j, j2);
                break;
            default:
                kraVar.d(j, j2);
                break;
        }
    }

    @Override // l94
    public final List e() {
        byte b = this.a;
        nr5 nr5Var = pr5.b;
        return ce9.e;
    }

    @Override // l94
    public final void f(n94 n94Var) {
        byte b = this.a;
        kra kraVar = this.b;
        switch (b) {
            case 0:
                kraVar.f(n94Var);
                break;
            default:
                kraVar.f(n94Var);
                break;
        }
    }

    @Override // l94
    public final void release() {
        byte b = this.a;
    }

    private final void g() {
    }

    private final void h() {
    }
}
