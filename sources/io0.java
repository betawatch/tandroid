// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class io0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mo0 b;

    public /* synthetic */ io0(mo0 mo0Var, byte b) {
        this.a = b;
        this.b = mo0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mo0 mo0Var = this.b;
        switch (b) {
            case 0:
                mo0Var.dismiss();
                break;
            default:
                mo0Var.onBackPressed();
                break;
        }
    }
}
