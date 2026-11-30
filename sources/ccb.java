// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ccb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ icb b;

    public /* synthetic */ ccb(icb icbVar, byte b) {
        this.a = b;
        this.b = icbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        icb icbVar = this.b;
        switch (b) {
            case 0:
                icbVar.b();
                break;
            case 1:
                hl.d3(new ccb(icbVar, (byte) 0));
                break;
            case 2:
                icbVar.dismiss();
                break;
            default:
                hl9 hl9Var = icbVar.I;
                if (hl9Var != null) {
                    hl9Var.a(null);
                    icbVar.I = null;
                }
                icbVar.dismiss();
                break;
        }
    }
}
