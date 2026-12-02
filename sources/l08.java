// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class l08 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zfb b;

    public /* synthetic */ l08(zfb zfbVar, byte b) {
        this.a = b;
        this.b = zfbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zfb zfbVar = this.b;
        switch (b) {
            case 0:
                b18 b18Var = zfbVar.e2;
                if (b18Var != null) {
                    b18Var.D0();
                    break;
                }
                break;
            default:
                zfbVar.u2.q1.setVisibility(8);
                break;
        }
    }
}
