// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ic0 implements vd, ro2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xc0 b;

    public /* synthetic */ ic0(xc0 xc0Var, byte b) {
        this.a = b;
        this.b = xc0Var;
    }

    @Override // ro2
    public final void c(int i, int i2, boolean z) {
        xc0 xc0Var = this.b;
        if (i2 == 0) {
            sc0 sc0Var = xc0Var.e0;
            int i3 = sc0Var.c;
            if (i3 != i && (i3 == 0 || i == 0)) {
                sc0 a = sc0Var.a();
                xc0Var.e0 = a;
                xc0Var.a.b(a, true);
                xc0Var.u0();
            }
            xc0Var.e0.c = i;
        } else if (i2 == 1) {
            sc0 sc0Var2 = xc0Var.e0;
            int i4 = sc0Var2.d;
            if (i4 != i && (i4 == 0 || i == 0)) {
                sc0 a2 = sc0Var2.a();
                xc0Var.e0 = a2;
                xc0Var.a.b(a2, true);
                xc0Var.u0();
            }
            xc0Var.e0.d = i;
        } else if (i2 == 2) {
            sc0 sc0Var3 = xc0Var.e0;
            int i5 = sc0Var3.e;
            if (i5 != i && (i5 == 0 || i == 0)) {
                sc0 a3 = sc0Var3.a();
                xc0Var.e0 = a3;
                xc0Var.a.b(a3, true);
                xc0Var.u0();
            }
            xc0Var.e0.e = i;
        } else if (i2 == 3) {
            sc0 sc0Var4 = xc0Var.e0;
            int i6 = sc0Var4.f;
            if (i6 != i && (i6 == 0 || i == 0)) {
                sc0 a4 = sc0Var4.a();
                xc0Var.e0 = a4;
                xc0Var.a.b(a4, true);
                xc0Var.u0();
            }
            xc0Var.e0.f = i;
        }
        xw7.e().k(xw7.z4, new Object[0]);
        xc0Var.a.invalidate();
    }

    @Override // ro2
    public final int d(int i) {
        return 0;
    }

    @Override // vd
    public final void u(de deVar, int i) {
        byte b = this.a;
        xc0 xc0Var = this.b;
        switch (b) {
            case 0:
                xc0Var.finishFragment();
                break;
            default:
                xc0Var.finishFragment();
                break;
        }
    }

    @Override // ro2
    public final void b() {
    }

    @Override // ro2
    public final void a(boolean z) {
    }
}
