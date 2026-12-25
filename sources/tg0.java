// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class tg0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w35 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tg0(w35 w35Var, Object obj, byte b) {
        this.a = b;
        this.b = w35Var;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        w35 w35Var = this.b;
        switch (b) {
            case 0:
                if (w35Var.a == 0) {
                    w35Var.t(obj);
                    break;
                }
                break;
            default:
                int i = w35Var.a - 1;
                w35Var.a = i;
                if (i == 0) {
                    w35Var.t(obj);
                    break;
                }
                break;
        }
    }
}
