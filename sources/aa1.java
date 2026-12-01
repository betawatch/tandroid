// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
