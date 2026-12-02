// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qt9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ du9 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ qt9(du9 du9Var, Exception exc, byte b) {
        this.a = b;
        this.b = du9Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        du9 du9Var = this.b;
        switch (b) {
            case 0:
                du9Var.h(exc);
                break;
            case 1:
                du9Var.h(exc);
                break;
            case 2:
                du9Var.h(exc);
                break;
            default:
                du9Var.h(exc);
                break;
        }
    }
}
