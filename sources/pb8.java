// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pb8 implements ez3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sc8 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ pb8(sc8 sc8Var, boolean z, byte b) {
        this.a = b;
        this.b = sc8Var;
        this.c = z;
    }

    @Override // ez3
    public final void a(a8b a8bVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        sc8 sc8Var = this.b;
        switch (b) {
            case 0:
                dc8 dc8Var = sc8Var.c1;
                if (a8bVar == sc8Var.i1) {
                    sc8Var.i1 = null;
                    if (!z2) {
                        dc8Var.setVisibility(8);
                        rm8.e(sc8Var.l1).g();
                        dc8Var.getAdapter().f();
                        break;
                    }
                }
                break;
            default:
                lb8 lb8Var = sc8Var.Q0;
                if (a8bVar == sc8Var.b1) {
                    sc8Var.b1 = null;
                    if (!z2) {
                        lb8Var.setVisibility(8);
                    }
                    lb8Var.setMaskProvider(null);
                    break;
                }
                break;
        }
    }
}
