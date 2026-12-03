// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mbb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pbb b;

    public /* synthetic */ mbb(pbb pbbVar, byte b) {
        this.a = b;
        this.b = pbbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pbb pbbVar = this.b;
        switch (b) {
            case 0:
                pbbVar.u = false;
                pbbVar.w = true;
                ds7.f(pbbVar.c).k(ds7.A5, pbbVar, Boolean.FALSE);
                break;
            case 1:
                pbbVar.z = false;
                break;
            case 2:
                pbbVar.k.clear();
                pbbVar.d(true);
                break;
            default:
                ds7.f(pbbVar.c).k(ds7.A5, pbbVar);
                break;
        }
    }
}
