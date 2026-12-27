// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class r73 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z63 b;
    public final /* synthetic */ q45 c;

    public /* synthetic */ r73(z63 z63Var, q45 q45Var, byte b) {
        this.a = b;
        this.b = z63Var;
        this.c = q45Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        z63 z63Var = this.b;
        switch (b) {
            case 0:
                z63Var.v(obj);
                break;
            case 1:
                if (obj == null) {
                    obj = new p45("No provider data returned", (byte) 2);
                }
                z63Var.v(obj);
                break;
            default:
                z63Var.v(obj);
                break;
        }
    }
}
