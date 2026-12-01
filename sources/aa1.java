// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
