// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m96 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t96 b;

    public /* synthetic */ m96(t96 t96Var, byte b) {
        this.a = b;
        this.b = t96Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t96 t96Var = this.b;
        switch (b) {
            case 0:
                k11.u(t96Var.getParentActivity(), pf6.M0(2131745870, null));
                break;
            case 1:
                t96Var.r.d.requestFocus();
                ol.F3(t96Var.r.d);
                break;
            default:
                t96Var.r.d.clearFocus();
                ol.u1(t96Var.r.d);
                break;
        }
    }
}
