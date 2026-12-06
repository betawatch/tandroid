// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class cc0 implements td, co2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rc0 b;

    public /* synthetic */ cc0(rc0 rc0Var, byte b) {
        this.a = b;
        this.b = rc0Var;
    }

    @Override // co2
    public final void c(int i, int i2, boolean z) {
        rc0 rc0Var = this.b;
        if (i2 == 0) {
            mc0 mc0Var = rc0Var.Z;
            int i3 = mc0Var.c;
            if (i3 != i && (i3 == 0 || i == 0)) {
                mc0 a = mc0Var.a();
                rc0Var.Z = a;
                rc0Var.a.b(a, true);
                rc0Var.s0();
            }
            rc0Var.Z.c = i;
        } else if (i2 == 1) {
            mc0 mc0Var2 = rc0Var.Z;
            int i4 = mc0Var2.d;
            if (i4 != i && (i4 == 0 || i == 0)) {
                mc0 a2 = mc0Var2.a();
                rc0Var.Z = a2;
                rc0Var.a.b(a2, true);
                rc0Var.s0();
            }
            rc0Var.Z.d = i;
        } else if (i2 == 2) {
            mc0 mc0Var3 = rc0Var.Z;
            int i5 = mc0Var3.e;
            if (i5 != i && (i5 == 0 || i == 0)) {
                mc0 a3 = mc0Var3.a();
                rc0Var.Z = a3;
                rc0Var.a.b(a3, true);
                rc0Var.s0();
            }
            rc0Var.Z.e = i;
        } else if (i2 == 3) {
            mc0 mc0Var4 = rc0Var.Z;
            int i6 = mc0Var4.f;
            if (i6 != i && (i6 == 0 || i == 0)) {
                mc0 a4 = mc0Var4.a();
                rc0Var.Z = a4;
                rc0Var.a.b(a4, true);
                rc0Var.s0();
            }
            rc0Var.Z.f = i;
        }
        yt7.e().k(yt7.w4, new Object[0]);
        rc0Var.a.invalidate();
    }

    @Override // co2
    public final int d(int i) {
        return 0;
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        rc0 rc0Var = this.b;
        switch (b) {
            case 0:
                rc0Var.finishFragment();
                break;
            default:
                rc0Var.finishFragment();
                break;
        }
    }

    @Override // co2
    public final void a(boolean z) {
    }

    @Override // co2
    public final void b() {
    }
}
