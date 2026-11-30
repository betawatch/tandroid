// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qva implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sya b;
    public final /* synthetic */ zx4 c;

    public /* synthetic */ qva(sya syaVar, zx4 zx4Var, byte b) {
        this.a = b;
        this.b = syaVar;
        this.c = zx4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zx4 zx4Var = this.c;
        sya syaVar = this.b;
        switch (b) {
            case 0:
                if (zx4Var != null) {
                    zx4Var.dismiss();
                    syaVar.O0 = true;
                }
                syaVar.dismiss();
                break;
            default:
                if (zx4Var != null) {
                    zx4Var.dismiss();
                    syaVar.O0 = true;
                }
                syaVar.dismiss();
                break;
        }
    }
}
