// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qna implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ spa b;
    public final /* synthetic */ int c;

    public /* synthetic */ qna(spa spaVar, int i, byte b) {
        this.a = b;
        this.b = spaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        spa spaVar = this.b;
        switch (b) {
            case 0:
                spaVar.h.scrollBy(0, i);
                break;
            case 1:
                spaVar.h.scrollBy(0, i);
                break;
            default:
                spaVar.h.scrollBy(0, i);
                break;
        }
    }
}
