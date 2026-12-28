// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vxa b;
    public final /* synthetic */ int c;

    public /* synthetic */ uxa(vxa vxaVar, int i, byte b) {
        this.a = b;
        this.b = vxaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        int i = this.c;
        vxa vxaVar = this.b;
        switch (b) {
            case 0:
                vxaVar.post(new uxa(vxaVar, i, b2));
                break;
            default:
                if (i == vxaVar.h) {
                    vxaVar.f = false;
                    vxaVar.d = true;
                    vxaVar.b();
                    break;
                }
                break;
        }
    }
}
