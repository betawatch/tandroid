// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class g43 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o33 b;
    public final /* synthetic */ qw4 c;

    public /* synthetic */ g43(o33 o33Var, qw4 qw4Var, byte b) {
        this.a = b;
        this.b = o33Var;
        this.c = qw4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        o33 o33Var = this.b;
        switch (b) {
            case 0:
                o33Var.a(obj);
                break;
            case 1:
                if (obj == null) {
                    obj = new pw4("No provider data returned", (byte) 2);
                }
                o33Var.a(obj);
                break;
            default:
                o33Var.a(obj);
                break;
        }
    }
}
