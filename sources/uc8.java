// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class uc8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xub b;

    public /* synthetic */ uc8(xub xubVar, byte b) {
        this.a = b;
        this.b = xubVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xub xubVar = this.b;
        switch (b) {
            case 0:
                nd8 nd8Var = xubVar.U1;
                if (nd8Var != null) {
                    nd8Var.E0();
                    break;
                }
                break;
            default:
                xubVar.k2.t1.setVisibility(8);
                break;
        }
    }
}
