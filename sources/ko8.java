// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ko8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mo8 b;

    public /* synthetic */ ko8(mo8 mo8Var, byte b) {
        this.a = b;
        this.b = mo8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mo8 mo8Var = this.b;
        switch (b) {
            case 0:
                mo8Var.d.a(false);
                break;
            default:
                Runnable runnable = mo8Var.I;
                mo8Var.I = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = mo8Var.J;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
