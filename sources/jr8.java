// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
