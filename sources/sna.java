// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sna implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uqa b;
    public final /* synthetic */ int c;

    public /* synthetic */ sna(uqa uqaVar, int i, byte b) {
        this.a = b;
        this.b = uqaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        uqa uqaVar = this.b;
        switch (b) {
            case 0:
                uqaVar.b1(i, uqaVar.c1, uqaVar.k1);
                break;
            case 1:
                uqaVar.u1(i, false);
                break;
            case 2:
                uqaVar.v1(i);
                break;
            case 3:
                uqaVar.c1(i, uqaVar.c1, uqaVar.k1);
                break;
            default:
                uqaVar.v1(i);
                break;
        }
    }
}
