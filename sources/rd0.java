// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rd0 implements ve, sq2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ge0 b;

    public /* synthetic */ rd0(ge0 ge0Var, byte b) {
        this.a = b;
        this.b = ge0Var;
    }

    @Override // sq2
    public final void c(int i, int i2, boolean z) {
        ge0 ge0Var = this.b;
        if (i2 == 0) {
            be0 be0Var = ge0Var.h0;
            int i3 = be0Var.c;
            if (i3 != i && (i3 == 0 || i == 0)) {
                be0 a = be0Var.a();
                ge0Var.h0 = a;
                ge0Var.a.b(a, true);
                ge0Var.B0();
            }
            ge0Var.h0.c = i;
        } else if (i2 == 1) {
            be0 be0Var2 = ge0Var.h0;
            int i4 = be0Var2.d;
            if (i4 != i && (i4 == 0 || i == 0)) {
                be0 a2 = be0Var2.a();
                ge0Var.h0 = a2;
                ge0Var.a.b(a2, true);
                ge0Var.B0();
            }
            ge0Var.h0.d = i;
        } else if (i2 == 2) {
            be0 be0Var3 = ge0Var.h0;
            int i5 = be0Var3.e;
            if (i5 != i && (i5 == 0 || i == 0)) {
                be0 a3 = be0Var3.a();
                ge0Var.h0 = a3;
                ge0Var.a.b(a3, true);
                ge0Var.B0();
            }
            ge0Var.h0.e = i;
        } else if (i2 == 3) {
            be0 be0Var4 = ge0Var.h0;
            int i6 = be0Var4.f;
            if (i6 != i && (i6 == 0 || i == 0)) {
                be0 a4 = be0Var4.a();
                ge0Var.h0 = a4;
                ge0Var.a.b(a4, true);
                ge0Var.B0();
            }
            ge0Var.h0.f = i;
        }
        e38.e().k(e38.A4, new Object[0]);
        ge0Var.a.invalidate();
    }

    @Override // sq2
    public final int d(int i) {
        return 0;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        ge0 ge0Var = this.b;
        switch (b) {
            case 0:
                ge0Var.finishFragment();
                break;
            default:
                ge0Var.finishFragment();
                break;
        }
    }

    @Override // sq2
    public final void b() {
    }

    @Override // sq2
    public final void a(boolean z) {
    }
}
