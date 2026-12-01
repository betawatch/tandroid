// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sz4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m05 b;
    public final /* synthetic */ vhc c;

    public /* synthetic */ sz4(m05 m05Var, vhc vhcVar, byte b) {
        this.a = b;
        this.b = m05Var;
        this.c = vhcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vhc vhcVar = this.c;
        m05 m05Var = this.b;
        switch (b) {
            case 0:
                if (vhcVar != null) {
                    vhcVar.a(Boolean.FALSE);
                }
                m05Var.dismiss();
                break;
            case 1:
                if (vhcVar != null) {
                    vhcVar.a(Boolean.FALSE);
                }
                m05Var.dismiss();
                break;
            default:
                if (vhcVar != null) {
                    vhcVar.a(Boolean.FALSE);
                }
                m05Var.dismiss();
                break;
        }
    }
}
