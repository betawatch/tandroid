// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class je0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ow4 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ je0(ow4 ow4Var, Object obj, byte b) {
        this.a = b;
        this.b = ow4Var;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        ow4 ow4Var = this.b;
        switch (b) {
            case 0:
                if (ow4Var.a == 0) {
                    ow4Var.t(obj);
                    break;
                }
                break;
            default:
                int i = ow4Var.a - 1;
                ow4Var.a = i;
                if (i == 0) {
                    ow4Var.t(obj);
                    break;
                }
                break;
        }
    }
}
