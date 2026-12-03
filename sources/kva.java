// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kva implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lva b;
    public final /* synthetic */ int c;

    public /* synthetic */ kva(lva lvaVar, int i, byte b) {
        this.a = b;
        this.b = lvaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        int i = this.c;
        lva lvaVar = this.b;
        switch (b) {
            case 0:
                lvaVar.post(new kva(lvaVar, i, b2));
                break;
            default:
                if (i == lvaVar.h) {
                    lvaVar.f = false;
                    lvaVar.d = true;
                    lvaVar.b();
                    break;
                }
                break;
        }
    }
}
