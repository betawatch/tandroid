// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gga implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rga b;

    public /* synthetic */ gga(rga rgaVar, byte b) {
        this.a = b;
        this.b = rgaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rga rgaVar = this.b;
        switch (b) {
            case 0:
                rgaVar.c0();
                break;
            case 1:
                y01.u(rgaVar.getParentActivity(), ue6.M0(2131752111, null));
                break;
            default:
                rgaVar.c.g3.O(true);
                break;
        }
    }
}
