// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
