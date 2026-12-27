// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qb8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rtb b;

    public /* synthetic */ qb8(rtb rtbVar, byte b) {
        this.a = b;
        this.b = rtbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rtb rtbVar = this.b;
        switch (b) {
            case 0:
                ic8 ic8Var = rtbVar.U1;
                if (ic8Var != null) {
                    ic8Var.E0();
                    break;
                }
                break;
            default:
                rtbVar.k2.t1.setVisibility(8);
                break;
        }
    }
}
