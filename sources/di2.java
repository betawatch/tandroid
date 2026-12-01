// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class di2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ei2 b;

    public /* synthetic */ di2(ei2 ei2Var, byte b) {
        this.a = b;
        this.b = ei2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ei2 ei2Var = this.b;
        switch (b) {
            case 0:
                va vaVar = ei2Var.a;
                if (vaVar != null) {
                    vaVar.g3.O(true);
                    break;
                }
                break;
            default:
                va vaVar2 = ei2Var.a;
                if (vaVar2 != null) {
                    vaVar2.g3.O(true);
                    break;
                }
                break;
        }
    }
}
