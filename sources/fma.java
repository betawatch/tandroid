// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xoa b;
    public final /* synthetic */ int c;

    public /* synthetic */ fma(xoa xoaVar, int i, byte b) {
        this.a = b;
        this.b = xoaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        xoa xoaVar = this.b;
        switch (b) {
            case 0:
                xoaVar.h.scrollBy(0, i);
                break;
            case 1:
                xoaVar.h.scrollBy(0, i);
                break;
            default:
                xoaVar.h.scrollBy(0, i);
                break;
        }
    }
}
