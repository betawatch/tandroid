// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cc9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gc9 b;

    public /* synthetic */ cc9(gc9 gc9Var, byte b) {
        this.a = b;
        this.b = gc9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gc9 gc9Var = this.b;
        switch (b) {
            case 0:
                if (!gc9Var.W && !gc9Var.V) {
                    gc9Var.a(1.0f);
                    break;
                }
                break;
            default:
                if (!gc9Var.W && !gc9Var.V) {
                    rn0.d(gc9Var.I, gc9Var.h);
                    gc9Var.J.d();
                    nwe nweVar = gc9Var.r;
                    cc9 cc9Var = new cc9(gc9Var, (byte) 0);
                    hwe hweVar = nweVar.H;
                    if (hweVar == null) {
                        cc9Var.run();
                        break;
                    } else if (hweVar.b == null) {
                        hweVar.d = cc9Var;
                        break;
                    } else {
                        cc9Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
