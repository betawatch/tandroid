// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kh2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ji2 b;

    public /* synthetic */ kh2(ji2 ji2Var, byte b) {
        this.a = b;
        this.b = ji2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ji2 ji2Var = this.b;
        switch (b) {
            case 0:
                ji2Var.v0();
                break;
            default:
                ji2Var.getMessagesController().e3(0, ji2Var.N, true);
                break;
        }
    }
}
