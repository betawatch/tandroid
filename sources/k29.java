// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class k29 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p29 b;

    public /* synthetic */ k29(p29 p29Var, byte b) {
        this.a = b;
        this.b = p29Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p29 p29Var = this.b;
        switch (b) {
            case 0:
                rn2 rn2Var = p29Var.h;
                if (rn2Var != null) {
                    rn2Var.close();
                    break;
                }
                break;
            default:
                p29Var.a();
                break;
        }
    }
}
