// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jo6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zh3 b;

    public /* synthetic */ jo6(zh3 zh3Var, byte b) {
        this.a = b;
        this.b = zh3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zh3 zh3Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new jo6(zh3Var, (byte) 1));
                break;
            default:
                zh3Var.a("CANCELLED");
                break;
        }
    }
}
