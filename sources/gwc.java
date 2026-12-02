// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gwc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jwc b;

    public /* synthetic */ gwc(jwc jwcVar, byte b) {
        this.a = b;
        this.b = jwcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jwc jwcVar = this.b;
        switch (b) {
            case 0:
                jwcVar.performClick();
                break;
            default:
                jwcVar.h.invalidate();
                jwcVar.n.invalidate();
                jwcVar.e.invalidate();
                break;
        }
    }
}
