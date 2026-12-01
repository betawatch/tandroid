// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class je0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pw4 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ je0(pw4 pw4Var, Object obj, byte b) {
        this.a = b;
        this.b = pw4Var;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        pw4 pw4Var = this.b;
        switch (b) {
            case 0:
                if (pw4Var.a == 0) {
                    pw4Var.t(obj);
                    break;
                }
                break;
            default:
                int i = pw4Var.a - 1;
                pw4Var.a = i;
                if (i == 0) {
                    pw4Var.t(obj);
                    break;
                }
                break;
        }
    }
}
