// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ky7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wdb b;

    public /* synthetic */ ky7(wdb wdbVar, byte b) {
        this.a = b;
        this.b = wdbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wdb wdbVar = this.b;
        switch (b) {
            case 0:
                az7 az7Var = wdbVar.e2;
                if (az7Var != null) {
                    az7Var.J0();
                    break;
                }
                break;
            default:
                wdbVar.u2.q1.setVisibility(8);
                break;
        }
    }
}
