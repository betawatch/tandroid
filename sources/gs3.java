// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gs3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ks3 b;
    public final /* synthetic */ int c;

    public /* synthetic */ gs3(ks3 ks3Var, int i, byte b) {
        this.a = b;
        this.b = ks3Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                ks3 ks3Var = this.b;
                ks3Var.postOnAnimation(new gs3(ks3Var, this.c, b));
                break;
            default:
                ks3 ks3Var2 = this.b;
                int i = this.c;
                if (ks3Var2.e && !ks3Var2.r && i == ks3Var2.I) {
                    ks3Var2.y = true;
                    ks3Var2.requestRender();
                    break;
                }
                break;
        }
    }
}
