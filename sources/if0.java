// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class if0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ty4 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ if0(ty4 ty4Var, Object obj, byte b) {
        this.a = b;
        this.b = ty4Var;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        ty4 ty4Var = this.b;
        switch (b) {
            case 0:
                if (ty4Var.a == 0) {
                    ty4Var.t(obj);
                    break;
                }
                break;
            default:
                int i = ty4Var.a - 1;
                ty4Var.a = i;
                if (i == 0) {
                    ty4Var.t(obj);
                    break;
                }
                break;
        }
    }
}
