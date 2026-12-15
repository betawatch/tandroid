// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ko4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ po4 b;
    public final /* synthetic */ ip9 c;

    public /* synthetic */ ko4(po4 po4Var, ip9 ip9Var, byte b) {
        this.a = b;
        this.b = po4Var;
        this.c = ip9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ip9 ip9Var = this.c;
        po4 po4Var = this.b;
        po4Var.getClass();
        switch (b) {
            case 0:
                bm.g3(new ko4(po4Var, ip9Var, (byte) 1), 320L);
                break;
            default:
                ip9Var.a(new bi3(po4Var, (byte) 10));
                break;
        }
    }
}
