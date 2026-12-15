// default package

import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class in0 implements cb4 {
    public final /* synthetic */ byte a;
    public final dwa b;

    public in0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new dwa(35152, 2, "image/png");
                break;
            default:
                this.b = new dwa(16973, 2, "image/bmp");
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
        dwa dwaVar = this.b;
        switch (b) {
        }
        return dwaVar.b(db4Var, e31Var);
    }

    @Override // cb4
    public final boolean c(db4 db4Var) {
        byte b = this.a;
        dwa dwaVar = this.b;
        switch (b) {
        }
        return dwaVar.c(db4Var);
    }

    @Override // cb4
    public final void d(long j, long j2) {
        byte b = this.a;
        dwa dwaVar = this.b;
        switch (b) {
            case 0:
                dwaVar.d(j, j2);
                break;
            default:
                dwaVar.d(j, j2);
                break;
        }
    }

    @Override // cb4
    public final List e() {
        byte b = this.a;
        xu5 xu5Var = zu5.b;
        return ji9.e;
    }

    @Override // cb4
    public final void f(eb4 eb4Var) {
        byte b = this.a;
        dwa dwaVar = this.b;
        switch (b) {
            case 0:
                dwaVar.f(eb4Var);
                break;
            default:
                dwaVar.f(eb4Var);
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
