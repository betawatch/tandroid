// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class t48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dlb b;

    public /* synthetic */ t48(dlb dlbVar, byte b) {
        this.a = b;
        this.b = dlbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dlb dlbVar = this.b;
        switch (b) {
            case 0:
                j58 j58Var = dlbVar.P1;
                if (j58Var != null) {
                    j58Var.D0();
                    break;
                }
                break;
            default:
                dlbVar.f2.q1.setVisibility(8);
                break;
        }
    }
}
