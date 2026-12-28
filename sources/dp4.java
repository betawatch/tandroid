// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dp4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ip4 b;
    public final /* synthetic */ mo9 c;

    public /* synthetic */ dp4(ip4 ip4Var, mo9 mo9Var, byte b) {
        this.a = b;
        this.b = ip4Var;
        this.c = mo9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mo9 mo9Var = this.c;
        ip4 ip4Var = this.b;
        ip4Var.getClass();
        switch (b) {
            case 0:
                nm.i3(new dp4(ip4Var, mo9Var, (byte) 1), 320L);
                break;
            default:
                mo9Var.a(new en3(ip4Var, (byte) 9));
                break;
        }
    }
}
