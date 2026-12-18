// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kwa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mwa b;

    public /* synthetic */ kwa(mwa mwaVar, byte b) {
        this.a = b;
        this.b = mwaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        mwa mwaVar = this.b;
        switch (b) {
            case 0:
                mwaVar.post(new kwa(mwaVar, b2));
                break;
            default:
                mwaVar.f0.N0 = true;
                mwaVar.L.clear();
                mwaVar.M.clear();
                mwaVar.N.clear();
                mwaVar.invalidate();
                break;
        }
    }
}
