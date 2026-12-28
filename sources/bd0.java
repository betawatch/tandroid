// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bd0 implements re, do2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qd0 b;

    public /* synthetic */ bd0(qd0 qd0Var, byte b) {
        this.a = b;
        this.b = qd0Var;
    }

    @Override // do2
    public final void c(int i, int i2, boolean z) {
        qd0 qd0Var = this.b;
        if (i2 == 0) {
            ld0 ld0Var = qd0Var.h0;
            int i3 = ld0Var.c;
            if (i3 != i && (i3 == 0 || i == 0)) {
                ld0 a = ld0Var.a();
                qd0Var.h0 = a;
                qd0Var.a.b(a, true);
                qd0Var.B0();
            }
            qd0Var.h0.c = i;
        } else if (i2 == 1) {
            ld0 ld0Var2 = qd0Var.h0;
            int i4 = ld0Var2.d;
            if (i4 != i && (i4 == 0 || i == 0)) {
                ld0 a2 = ld0Var2.a();
                qd0Var.h0 = a2;
                qd0Var.a.b(a2, true);
                qd0Var.B0();
            }
            qd0Var.h0.d = i;
        } else if (i2 == 2) {
            ld0 ld0Var3 = qd0Var.h0;
            int i5 = ld0Var3.e;
            if (i5 != i && (i5 == 0 || i == 0)) {
                ld0 a3 = ld0Var3.a();
                qd0Var.h0 = a3;
                qd0Var.a.b(a3, true);
                qd0Var.B0();
            }
            qd0Var.h0.e = i;
        } else if (i2 == 3) {
            ld0 ld0Var4 = qd0Var.h0;
            int i6 = ld0Var4.f;
            if (i6 != i && (i6 == 0 || i == 0)) {
                ld0 a4 = ld0Var4.a();
                qd0Var.h0 = a4;
                qd0Var.a.b(a4, true);
                qd0Var.B0();
            }
            qd0Var.h0.f = i;
        }
        yv7.e().k(yv7.A4, new Object[0]);
        qd0Var.a.invalidate();
    }

    @Override // do2
    public final int d(int i) {
        return 0;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        qd0 qd0Var = this.b;
        switch (b) {
            case 0:
                qd0Var.finishFragment();
                break;
            default:
                qd0Var.finishFragment();
                break;
        }
    }

    @Override // do2
    public final void b() {
    }

    @Override // do2
    public final void a(boolean z) {
    }
}
