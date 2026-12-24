// default package

import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class gn0 implements za4 {
    public final /* synthetic */ byte a;
    public final eya b;

    public gn0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new eya(35152, 2, "image/png");
                break;
            default:
                this.b = new eya(16973, 2, "image/bmp");
                break;
        }
    }

    @Override // za4
    public final za4 a() {
        byte b = this.a;
        return this;
    }

    @Override // za4
    public final int b(ab4 ab4Var, b31 b31Var) {
        byte b = this.a;
        eya eyaVar = this.b;
        switch (b) {
        }
        return eyaVar.b(ab4Var, b31Var);
    }

    @Override // za4
    public final boolean c(ab4 ab4Var) {
        byte b = this.a;
        eya eyaVar = this.b;
        switch (b) {
        }
        return eyaVar.c(ab4Var);
    }

    @Override // za4
    public final void d(long j, long j2) {
        byte b = this.a;
        eya eyaVar = this.b;
        switch (b) {
            case 0:
                eyaVar.d(j, j2);
                break;
            default:
                eyaVar.d(j, j2);
                break;
        }
    }

    @Override // za4
    public final List e() {
        byte b = this.a;
        jv5 jv5Var = lv5.b;
        return gk9.e;
    }

    @Override // za4
    public final void f(bb4 bb4Var) {
        byte b = this.a;
        eya eyaVar = this.b;
        switch (b) {
            case 0:
                eyaVar.f(bb4Var);
                break;
            default:
                eyaVar.f(bb4Var);
                break;
        }
    }

    @Override // za4
    public final void release() {
        byte b = this.a;
    }

    private final void g() {
    }

    private final void h() {
    }
}
