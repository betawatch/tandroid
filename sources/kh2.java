// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
                ji2Var.getMessagesController().g3(0, ji2Var.N, true);
                break;
        }
    }
}
