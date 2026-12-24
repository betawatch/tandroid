// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class p53 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w43 b;
    public final /* synthetic */ vz4 c;

    public /* synthetic */ p53(w43 w43Var, vz4 vz4Var, byte b) {
        this.a = b;
        this.b = w43Var;
        this.c = vz4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        w43 w43Var = this.b;
        switch (b) {
            case 0:
                w43Var.b(obj);
                break;
            case 1:
                if (obj == null) {
                    obj = new uz4("No provider data returned", (byte) 2);
                }
                w43Var.b(obj);
                break;
            default:
                w43Var.b(obj);
                break;
        }
    }
}
