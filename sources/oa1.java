// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oa1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qa1 b;

    public /* synthetic */ oa1(qa1 qa1Var, byte b) {
        this.a = b;
        this.b = qa1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qa1 qa1Var = this.b;
        switch (b) {
            case 0:
                qa1Var.x = false;
                qa1Var.c();
                break;
            default:
                qa1Var.a.setVisibility(4);
                break;
        }
    }
}
