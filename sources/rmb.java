// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rmb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xnb b;

    public /* synthetic */ rmb(xnb xnbVar, byte b) {
        this.a = b;
        this.b = xnbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xnb xnbVar = this.b;
        switch (b) {
            case 0:
                xnbVar.j0(false);
                xnbVar.f2 = null;
                break;
            default:
                xnbVar.T();
                break;
        }
    }
}
