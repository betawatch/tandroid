// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gdb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ deb b;

    public /* synthetic */ gdb(deb debVar, byte b) {
        this.a = b;
        this.b = debVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        deb debVar = this.b;
        switch (b) {
            case 0:
                debVar.s = true;
                debVar.l.edit().putBoolean("read_loaded", true).apply();
                break;
            case 1:
            default:
                debVar.R = false;
                debVar.S = null;
                break;
        }
    }
}
