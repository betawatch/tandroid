// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class uab implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xab b;

    public /* synthetic */ uab(xab xabVar, byte b) {
        this.a = b;
        this.b = xabVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xab xabVar = this.b;
        switch (b) {
            case 0:
                xabVar.u = false;
                xabVar.w = true;
                or7.f(xabVar.c).k(or7.A5, xabVar, Boolean.FALSE);
                break;
            case 1:
                xabVar.z = false;
                break;
            case 2:
                xabVar.k.clear();
                xabVar.d(true);
                break;
            default:
                or7.f(xabVar.c).k(or7.A5, xabVar);
                break;
        }
    }
}
