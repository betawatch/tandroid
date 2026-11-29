// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h72 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d82 b;
    public final /* synthetic */ int c;

    public /* synthetic */ h72(d82 d82Var, int i, byte b) {
        this.a = b;
        this.b = d82Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        d82 d82Var = this.b;
        switch (b) {
            case 0:
                d82Var.h0(i, null);
                break;
            case 1:
                d82Var.d0(i);
                break;
            default:
                d82Var.h0(i, null);
                break;
        }
    }
}
