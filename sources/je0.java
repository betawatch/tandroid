// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
