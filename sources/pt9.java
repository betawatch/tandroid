// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pt9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ut9 b;

    public /* synthetic */ pt9(ut9 ut9Var, byte b) {
        this.a = b;
        this.b = ut9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ut9 ut9Var = this.b;
        switch (b) {
            case 0:
                ut9Var.U0();
                break;
            default:
                ut9Var.g2.O(true);
                an.i3(new pt9(ut9Var, (byte) 0), 150L);
                break;
        }
    }
}
