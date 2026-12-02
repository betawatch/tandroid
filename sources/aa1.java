// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aa1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ca1 b;

    public /* synthetic */ aa1(ca1 ca1Var, byte b) {
        this.a = b;
        this.b = ca1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ca1 ca1Var = this.b;
        switch (b) {
            case 0:
                ca1Var.x = false;
                ca1Var.c();
                break;
            default:
                ca1Var.a.setVisibility(4);
                break;
        }
    }
}
