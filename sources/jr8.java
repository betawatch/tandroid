// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jr8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ or8 b;

    public /* synthetic */ jr8(or8 or8Var, byte b) {
        this.a = b;
        this.b = or8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        or8 or8Var = this.b;
        switch (b) {
            case 0:
                gl2 gl2Var = or8Var.h;
                if (gl2Var != null) {
                    gl2Var.close();
                    break;
                }
                break;
            default:
                or8Var.a();
                break;
        }
    }
}
