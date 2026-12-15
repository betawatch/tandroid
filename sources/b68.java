// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b68 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e68 b;

    public /* synthetic */ b68(e68 e68Var, byte b) {
        this.a = b;
        this.b = e68Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e68 e68Var = this.b;
        switch (b) {
            case 0:
                e68Var.c = null;
                lv8 lv8Var = e68Var.a;
                if (lv8Var != null) {
                    lv8Var.o2();
                    break;
                }
                break;
            default:
                e68Var.b();
                break;
        }
    }
}
