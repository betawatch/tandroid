// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fxc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jxc b;

    public /* synthetic */ fxc(jxc jxcVar, byte b) {
        this.a = b;
        this.b = jxcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jxc jxcVar = this.b;
        switch (b) {
            case 0:
                jxcVar.i();
                break;
            default:
                Runnable runnable = jxcVar.d0;
                jxcVar.d0 = null;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
