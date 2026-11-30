// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k87 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z87 b;

    public /* synthetic */ k87(z87 z87Var, byte b) {
        this.a = b;
        this.b = z87Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        z87 z87Var = this.b;
        switch (b) {
            case 0:
                z87Var.l();
                break;
            case 1:
                z87Var.getClass();
                gta.f(false);
                gta gtaVar = z87Var.i0;
                if (gtaVar != null) {
                    gtaVar.b(z87Var.F);
                }
                hl.d3(new k87(z87Var, b2));
                break;
            case 2:
                gta.f(false);
                gta gtaVar2 = z87Var.i0;
                if (gtaVar2 != null) {
                    gtaVar2.b(z87Var.F);
                }
                hl.d3(new k87(z87Var, (byte) 3));
                break;
            default:
                z87Var.k();
                break;
        }
    }
}
