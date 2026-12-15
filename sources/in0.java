// default package

import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class in0 implements za4 {
    public final /* synthetic */ byte a;
    public final zva b;

    public in0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new zva(35152, 2, "image/png");
                break;
            default:
                this.b = new zva(16973, 2, "image/bmp");
                break;
        }
    }

    @Override // za4
    public final za4 a() {
        byte b = this.a;
        return this;
    }

    @Override // za4
    public final int b(ab4 ab4Var, e31 e31Var) {
        byte b = this.a;
        zva zvaVar = this.b;
        switch (b) {
        }
        return zvaVar.b(ab4Var, e31Var);
    }

    @Override // za4
    public final boolean c(ab4 ab4Var) {
        byte b = this.a;
        zva zvaVar = this.b;
        switch (b) {
        }
        return zvaVar.c(ab4Var);
    }

    @Override // za4
    public final void d(long j, long j2) {
        byte b = this.a;
        zva zvaVar = this.b;
        switch (b) {
            case 0:
                zvaVar.d(j, j2);
                break;
            default:
                zvaVar.d(j, j2);
                break;
        }
    }

    @Override // za4
    public final List e() {
        byte b = this.a;
        uu5 uu5Var = wu5.b;
        return fi9.e;
    }

    @Override // za4
    public final void f(bb4 bb4Var) {
        byte b = this.a;
        zva zvaVar = this.b;
        switch (b) {
            case 0:
                zvaVar.f(bb4Var);
                break;
            default:
                zvaVar.f(bb4Var);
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
