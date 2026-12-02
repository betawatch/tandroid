// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jb0 implements ed, kn2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yb0 b;

    public /* synthetic */ jb0(yb0 yb0Var, byte b) {
        this.a = b;
        this.b = yb0Var;
    }

    @Override // kn2
    public final void c(int i, int i2, boolean z) {
        yb0 yb0Var = this.b;
        if (i2 == 0) {
            tb0 tb0Var = yb0Var.Z;
            int i3 = tb0Var.c;
            if (i3 != i && (i3 == 0 || i == 0)) {
                tb0 a = tb0Var.a();
                yb0Var.Z = a;
                yb0Var.a.b(a, true);
                yb0Var.s0();
            }
            yb0Var.Z.c = i;
        } else if (i2 == 1) {
            tb0 tb0Var2 = yb0Var.Z;
            int i4 = tb0Var2.d;
            if (i4 != i && (i4 == 0 || i == 0)) {
                tb0 a2 = tb0Var2.a();
                yb0Var.Z = a2;
                yb0Var.a.b(a2, true);
                yb0Var.s0();
            }
            yb0Var.Z.d = i;
        } else if (i2 == 2) {
            tb0 tb0Var3 = yb0Var.Z;
            int i5 = tb0Var3.e;
            if (i5 != i && (i5 == 0 || i == 0)) {
                tb0 a3 = tb0Var3.a();
                yb0Var.Z = a3;
                yb0Var.a.b(a3, true);
                yb0Var.s0();
            }
            yb0Var.Z.e = i;
        } else if (i2 == 3) {
            tb0 tb0Var4 = yb0Var.Z;
            int i6 = tb0Var4.f;
            if (i6 != i && (i6 == 0 || i == 0)) {
                tb0 a4 = tb0Var4.a();
                yb0Var.Z = a4;
                yb0Var.a.b(a4, true);
                yb0Var.s0();
            }
            yb0Var.Z.f = i;
        }
        or7.e().k(or7.u4, new Object[0]);
        yb0Var.a.invalidate();
    }

    @Override // kn2
    public final int d(int i) {
        return 0;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        yb0 yb0Var = this.b;
        switch (b) {
            case 0:
                yb0Var.finishFragment();
                break;
            default:
                yb0Var.finishFragment();
                break;
        }
    }

    @Override // kn2
    public final void b() {
    }

    @Override // kn2
    public final void a(boolean z) {
    }
}
