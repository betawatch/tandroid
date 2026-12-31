// default package

import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class tn0 implements w94 {
    public final /* synthetic */ byte a;
    public final spa b;

    public tn0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new spa(35152, 2, "image/png");
                break;
            default:
                this.b = new spa(16973, 2, "image/bmp");
                break;
        }
    }

    @Override // w94
    public final w94 a() {
        byte b = this.a;
        return this;
    }

    @Override // w94
    public final int b(x94 x94Var, d31 d31Var) {
        byte b = this.a;
        spa spaVar = this.b;
        switch (b) {
        }
        return spaVar.b(x94Var, d31Var);
    }

    @Override // w94
    public final boolean c(x94 x94Var) {
        byte b = this.a;
        spa spaVar = this.b;
        switch (b) {
        }
        return spaVar.c(x94Var);
    }

    @Override // w94
    public final void d(long j, long j2) {
        byte b = this.a;
        spa spaVar = this.b;
        switch (b) {
            case 0:
                spaVar.d(j, j2);
                break;
            default:
                spaVar.d(j, j2);
                break;
        }
    }

    @Override // w94
    public final List e() {
        byte b = this.a;
        mp4 mp4Var = vr5.b;
        return wd9.e;
    }

    @Override // w94
    public final void f(y94 y94Var) {
        byte b = this.a;
        spa spaVar = this.b;
        switch (b) {
            case 0:
                spaVar.f(y94Var);
                break;
            default:
                spaVar.f(y94Var);
                break;
        }
    }

    @Override // w94
    public final void release() {
        byte b = this.a;
    }

    private final void g() {
    }

    private final void h() {
    }
}
