// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sib implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gkb b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ sib(gkb gkbVar, boolean z, byte b) {
        this.a = b;
        this.b = gkbVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        gkb gkbVar = this.b;
        switch (b) {
            case 0:
                gkbVar.S = null;
                gkbVar.e = false;
                gkbVar.p(z);
                break;
            case 1:
                gkbVar.d(z);
                break;
            default:
                if (!z) {
                    gkbVar.K0.b(false, false);
                    break;
                }
                break;
        }
    }
}
