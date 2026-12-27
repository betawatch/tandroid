// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jc1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lc1 b;

    public /* synthetic */ jc1(lc1 lc1Var, byte b) {
        this.a = b;
        this.b = lc1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lc1 lc1Var = this.b;
        switch (b) {
            case 0:
                lc1Var.x = false;
                lc1Var.c();
                break;
            default:
                lc1Var.a.setVisibility(4);
                break;
        }
    }
}
