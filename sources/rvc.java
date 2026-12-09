// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rvc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wvc b;
    public final /* synthetic */ int c;

    public /* synthetic */ rvc(wvc wvcVar, int i, byte b) {
        this.a = b;
        this.b = wvcVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        wvc wvcVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new rvc(wvcVar, i, (byte) 2));
                break;
            case 1:
                bm.f3(new rvc(wvcVar, i, (byte) 3));
                break;
            case 2:
                wvcVar.c(i);
                break;
            default:
                wvcVar.a(i);
                break;
        }
    }
}
