// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
