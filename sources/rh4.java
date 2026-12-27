// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rh4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wh4 b;

    public /* synthetic */ rh4(wh4 wh4Var, byte b) {
        this.a = b;
        this.b = wh4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        wh4 wh4Var = this.b;
        switch (b) {
            case 0:
                wh4Var.a0 = false;
                wh4Var.W = true;
                wh4Var.h();
                break;
            default:
                wh4Var.post(new rh4(wh4Var, b2));
                break;
        }
    }
}
