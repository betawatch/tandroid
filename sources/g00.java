// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g00 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q00 b;

    public /* synthetic */ g00(q00 q00Var, byte b) {
        this.a = b;
        this.b = q00Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q00 q00Var = this.b;
        switch (b) {
            case 0:
                q00Var.onBackPressed();
                break;
            default:
                q00Var.W0();
                break;
        }
    }
}
