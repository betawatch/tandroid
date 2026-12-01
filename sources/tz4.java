// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tz4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n05 b;
    public final /* synthetic */ shc c;

    public /* synthetic */ tz4(n05 n05Var, shc shcVar, byte b) {
        this.a = b;
        this.b = n05Var;
        this.c = shcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        shc shcVar = this.c;
        n05 n05Var = this.b;
        switch (b) {
            case 0:
                if (shcVar != null) {
                    shcVar.a(Boolean.FALSE);
                }
                n05Var.dismiss();
                break;
            case 1:
                if (shcVar != null) {
                    shcVar.a(Boolean.FALSE);
                }
                n05Var.dismiss();
                break;
            default:
                if (shcVar != null) {
                    shcVar.a(Boolean.FALSE);
                }
                n05Var.dismiss();
                break;
        }
    }
}
