// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
