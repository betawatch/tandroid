// default package

import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qn0 implements e84 {
    public final /* synthetic */ byte a;
    public final vka b;

    public qn0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new vka(35152, 2, "image/png");
                break;
            default:
                this.b = new vka(16973, 2, "image/bmp");
                break;
        }
    }

    @Override // e84
    public final e84 a() {
        byte b = this.a;
        return this;
    }

    @Override // e84
    public final int b(f84 f84Var, y21 y21Var) {
        byte b = this.a;
        vka vkaVar = this.b;
        switch (b) {
        }
        return vkaVar.b(f84Var, y21Var);
    }

    @Override // e84
    public final boolean c(f84 f84Var) {
        byte b = this.a;
        vka vkaVar = this.b;
        switch (b) {
        }
        return vkaVar.c(f84Var);
    }

    @Override // e84
    public final void d(long j, long j2) {
        byte b = this.a;
        vka vkaVar = this.b;
        switch (b) {
            case 0:
                vkaVar.d(j, j2);
                break;
            default:
                vkaVar.d(j, j2);
                break;
        }
    }

    @Override // e84
    public final List e() {
        byte b = this.a;
        sn4 sn4Var = xp5.b;
        return da9.e;
    }

    @Override // e84
    public final void f(g84 g84Var) {
        byte b = this.a;
        vka vkaVar = this.b;
        switch (b) {
            case 0:
                vkaVar.f(g84Var);
                break;
            default:
                vkaVar.f(g84Var);
                break;
        }
    }

    @Override // e84
    public final void release() {
        byte b = this.a;
    }

    private final void g() {
    }

    private final void h() {
    }
}
