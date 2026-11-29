// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class by0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ooa b;

    public /* synthetic */ by0(ooa ooaVar, byte b) {
        this.a = b;
        this.b = ooaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ooa ooaVar = this.b;
        switch (b) {
            case 0:
                ooaVar.a(true);
                break;
            case 1:
                ooaVar.a(true);
                break;
            case 2:
                if (!ooaVar.I && ooaVar.U) {
                    ooaVar.c();
                    break;
                }
                break;
            default:
                ooaVar.a(true);
                break;
        }
    }
}
