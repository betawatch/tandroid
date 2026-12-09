// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fx9 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ sw9(fx9 fx9Var, Exception exc, byte b) {
        this.a = b;
        this.b = fx9Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        fx9 fx9Var = this.b;
        switch (b) {
            case 0:
                fx9Var.h(exc);
                break;
            case 1:
                fx9Var.h(exc);
                break;
            case 2:
                fx9Var.h(exc);
                break;
            default:
                fx9Var.h(exc);
                break;
        }
    }
}
