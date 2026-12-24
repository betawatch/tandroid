// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lo0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ap0 b;

    public /* synthetic */ lo0(ap0 ap0Var, byte b) {
        this.a = b;
        this.b = ap0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ap0 ap0Var = this.b;
        switch (b) {
            case 0:
                ap0Var.a(null);
                break;
            default:
                bm.g3(new lo0(ap0Var, (byte) 0));
                break;
        }
    }
}
