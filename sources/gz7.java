// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gz7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ueb b;

    public /* synthetic */ gz7(ueb uebVar, byte b) {
        this.a = b;
        this.b = uebVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ueb uebVar = this.b;
        switch (b) {
            case 0:
                wz7 wz7Var = uebVar.e2;
                if (wz7Var != null) {
                    wz7Var.J0();
                    break;
                }
                break;
            default:
                uebVar.u2.q1.setVisibility(8);
                break;
        }
    }
}
