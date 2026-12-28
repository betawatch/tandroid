// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bkf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gkf b;
    public final /* synthetic */ int c;

    public /* synthetic */ bkf(gkf gkfVar, int i, byte b) {
        this.a = b;
        this.b = gkfVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        gkf gkfVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new bkf(gkfVar, i, (byte) 2));
                break;
            case 1:
                nm.h3(new bkf(gkfVar, i, (byte) 3));
                break;
            case 2:
                gkfVar.c(i);
                break;
            default:
                gkfVar.a(i);
                break;
        }
    }
}
