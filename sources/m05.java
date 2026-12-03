// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g15 b;
    public final /* synthetic */ pic c;

    public /* synthetic */ m05(g15 g15Var, pic picVar, byte b) {
        this.a = b;
        this.b = g15Var;
        this.c = picVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pic picVar = this.c;
        g15 g15Var = this.b;
        switch (b) {
            case 0:
                if (picVar != null) {
                    picVar.a(Boolean.FALSE);
                }
                g15Var.dismiss();
                break;
            case 1:
                if (picVar != null) {
                    picVar.a(Boolean.FALSE);
                }
                g15Var.dismiss();
                break;
            default:
                if (picVar != null) {
                    picVar.a(Boolean.FALSE);
                }
                g15Var.dismiss();
                break;
        }
    }
}
