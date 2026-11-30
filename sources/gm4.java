// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gm4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wrb b;

    public /* synthetic */ gm4(wrb wrbVar, byte b) {
        this.a = b;
        this.b = wrbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wrb wrbVar = this.b;
        switch (b) {
            case 0:
                lq7.e().k(lq7.w4, wrbVar, Boolean.TRUE, null, -1);
                break;
            default:
                wrbVar.r();
                break;
        }
    }
}
