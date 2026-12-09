// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ija implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tja b;

    public /* synthetic */ ija(tja tjaVar, byte b) {
        this.a = b;
        this.b = tjaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tja tjaVar = this.b;
        switch (b) {
            case 0:
                tjaVar.c0();
                break;
            case 1:
                v11.u(tjaVar.getParentActivity(), kh6.M0(2131752112, null));
                break;
            default:
                tjaVar.c.h3.O(true);
                break;
        }
    }
}
