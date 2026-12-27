// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ch4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ph4 b;

    public /* synthetic */ ch4(ph4 ph4Var, byte b) {
        this.a = b;
        this.b = ph4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ph4 ph4Var = this.b;
        switch (b) {
            case 0:
                ph4Var.C();
                break;
            default:
                ph4Var.requestLayout();
                break;
        }
    }
}
