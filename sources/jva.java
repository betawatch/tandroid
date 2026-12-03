// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jva implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kva b;
    public final /* synthetic */ int c;

    public /* synthetic */ jva(kva kvaVar, int i, byte b) {
        this.a = b;
        this.b = kvaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        int i = this.c;
        kva kvaVar = this.b;
        switch (b) {
            case 0:
                kvaVar.post(new jva(kvaVar, i, b2));
                break;
            default:
                if (i == kvaVar.h) {
                    kvaVar.f = false;
                    kvaVar.d = true;
                    kvaVar.b();
                    break;
                }
                break;
        }
    }
}
