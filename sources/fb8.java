// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fb8 implements dy3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ic8 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ fb8(ic8 ic8Var, boolean z, byte b) {
        this.a = b;
        this.b = ic8Var;
        this.c = z;
    }

    @Override // dy3
    public final void a(j7b j7bVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        ic8 ic8Var = this.b;
        switch (b) {
            case 0:
                sb8 sb8Var = ic8Var.a1;
                if (j7bVar == ic8Var.g1) {
                    ic8Var.g1 = null;
                    if (!z2) {
                        sb8Var.setVisibility(8);
                        jm8.e(ic8Var.j1).g();
                        sb8Var.getAdapter().f();
                        break;
                    }
                }
                break;
            default:
                bb8 bb8Var = ic8Var.Q0;
                if (j7bVar == ic8Var.Z0) {
                    ic8Var.Z0 = null;
                    if (!z2) {
                        bb8Var.setVisibility(8);
                    }
                    bb8Var.setMaskProvider(null);
                    break;
                }
                break;
        }
    }
}
