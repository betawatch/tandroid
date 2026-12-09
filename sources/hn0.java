// default package

import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class hn0 implements ma4 {
    public final /* synthetic */ byte a;
    public final xua b;

    public hn0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new xua(35152, 2, "image/png");
                break;
            default:
                this.b = new xua(16973, 2, "image/bmp");
                break;
        }
    }

    @Override // ma4
    public final ma4 a() {
        byte b = this.a;
        return this;
    }

    @Override // ma4
    public final int b(na4 na4Var, e31 e31Var) {
        byte b = this.a;
        xua xuaVar = this.b;
        switch (b) {
        }
        return xuaVar.b(na4Var, e31Var);
    }

    @Override // ma4
    public final boolean c(na4 na4Var) {
        byte b = this.a;
        xua xuaVar = this.b;
        switch (b) {
        }
        return xuaVar.c(na4Var);
    }

    @Override // ma4
    public final void d(long j, long j2) {
        byte b = this.a;
        xua xuaVar = this.b;
        switch (b) {
            case 0:
                xuaVar.d(j, j2);
                break;
            default:
                xuaVar.d(j, j2);
                break;
        }
    }

    @Override // ma4
    public final List e() {
        byte b = this.a;
        au5 au5Var = cu5.b;
        return mh9.e;
    }

    @Override // ma4
    public final void f(oa4 oa4Var) {
        byte b = this.a;
        xua xuaVar = this.b;
        switch (b) {
            case 0:
                xuaVar.f(oa4Var);
                break;
            default:
                xuaVar.f(oa4Var);
                break;
        }
    }

    @Override // ma4
    public final void release() {
        byte b = this.a;
    }

    private final void g() {
    }

    private final void h() {
    }
}
