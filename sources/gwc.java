// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
