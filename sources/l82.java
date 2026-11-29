// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class l82 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iv3 b;

    public /* synthetic */ l82(iv3 iv3Var, byte b) {
        this.a = b;
        this.b = iv3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iv3 iv3Var = this.b;
        switch (b) {
            case 0:
                hv3 hv3Var = iv3Var.d;
                hv3Var.requestFocus();
                hm.E3(hv3Var);
                break;
            default:
                hm.t1(iv3Var.d);
                break;
        }
    }
}
