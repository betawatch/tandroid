// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class koa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ moa b;

    public /* synthetic */ koa(moa moaVar, byte b) {
        this.a = b;
        this.b = moaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        moa moaVar = this.b;
        switch (b) {
            case 0:
                moaVar.post(new koa(moaVar, b2));
                break;
            default:
                moaVar.c0.N0 = true;
                moaVar.I.clear();
                moaVar.J.clear();
                moaVar.K.clear();
                moaVar.invalidate();
                break;
        }
    }
}
