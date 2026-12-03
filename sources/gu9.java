// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class gu9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tu9 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ gu9(tu9 tu9Var, Exception exc, byte b) {
        this.a = b;
        this.b = tu9Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        tu9 tu9Var = this.b;
        switch (b) {
            case 0:
                tu9Var.h(exc);
                break;
            case 1:
                tu9Var.h(exc);
                break;
            case 2:
                tu9Var.h(exc);
                break;
            default:
                tu9Var.h(exc);
                break;
        }
    }
}
