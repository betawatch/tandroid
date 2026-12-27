// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class kj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pj4 b;

    public /* synthetic */ kj4(pj4 pj4Var, byte b) {
        this.a = b;
        this.b = pj4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pj4 pj4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = pj4Var.l;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                Runnable runnable2 = pj4Var.l;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
