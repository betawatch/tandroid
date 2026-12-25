// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class td0 implements we, yq2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ie0 b;

    public /* synthetic */ td0(ie0 ie0Var, byte b) {
        this.a = b;
        this.b = ie0Var;
    }

    @Override // yq2
    public final void c(int i, int i2, boolean z) {
        ie0 ie0Var = this.b;
        if (i2 == 0) {
            de0 de0Var = ie0Var.h0;
            int i3 = de0Var.c;
            if (i3 != i && (i3 == 0 || i == 0)) {
                de0 a = de0Var.a();
                ie0Var.h0 = a;
                ie0Var.a.b(a, true);
                ie0Var.B0();
            }
            ie0Var.h0.c = i;
        } else if (i2 == 1) {
            de0 de0Var2 = ie0Var.h0;
            int i4 = de0Var2.d;
            if (i4 != i && (i4 == 0 || i == 0)) {
                de0 a2 = de0Var2.a();
                ie0Var.h0 = a2;
                ie0Var.a.b(a2, true);
                ie0Var.B0();
            }
            ie0Var.h0.d = i;
        } else if (i2 == 2) {
            de0 de0Var3 = ie0Var.h0;
            int i5 = de0Var3.e;
            if (i5 != i && (i5 == 0 || i == 0)) {
                de0 a3 = de0Var3.a();
                ie0Var.h0 = a3;
                ie0Var.a.b(a3, true);
                ie0Var.B0();
            }
            ie0Var.h0.e = i;
        } else if (i2 == 3) {
            de0 de0Var4 = ie0Var.h0;
            int i6 = de0Var4.f;
            if (i6 != i && (i6 == 0 || i == 0)) {
                de0 a4 = de0Var4.a();
                ie0Var.h0 = a4;
                ie0Var.a.b(a4, true);
                ie0Var.B0();
            }
            ie0Var.h0.f = i;
        }
        v28.e().k(v28.A4, new Object[0]);
        ie0Var.a.invalidate();
    }

    @Override // yq2
    public final int d(int i) {
        return 0;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        ie0 ie0Var = this.b;
        switch (b) {
            case 0:
                ie0Var.finishFragment();
                break;
            default:
                ie0Var.finishFragment();
                break;
        }
    }

    @Override // yq2
    public final void b() {
    }

    @Override // yq2
    public final void a(boolean z) {
    }
}
