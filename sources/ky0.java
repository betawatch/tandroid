// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ky0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nva b;

    public /* synthetic */ ky0(nva nvaVar, byte b) {
        this.a = b;
        this.b = nvaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nva nvaVar = this.b;
        switch (b) {
            case 0:
                nvaVar.a(true);
                break;
            case 1:
                nvaVar.a(true);
                break;
            case 2:
                nvaVar.a(true);
                break;
            case 3:
                if (!nvaVar.I && nvaVar.W) {
                    nvaVar.c();
                    break;
                }
                break;
            default:
                nvaVar.a(true);
                break;
        }
    }
}
