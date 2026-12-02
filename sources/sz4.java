// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
