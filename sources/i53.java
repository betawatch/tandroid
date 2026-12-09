// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class i53 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p43 b;
    public final /* synthetic */ az4 c;

    public /* synthetic */ i53(p43 p43Var, az4 az4Var, byte b) {
        this.a = b;
        this.b = p43Var;
        this.c = az4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        p43 p43Var = this.b;
        switch (b) {
            case 0:
                p43Var.F(obj);
                break;
            case 1:
                if (obj == null) {
                    obj = new zy4("No provider data returned", (byte) 2);
                }
                p43Var.F(obj);
                break;
            default:
                p43Var.F(obj);
                break;
        }
    }
}
