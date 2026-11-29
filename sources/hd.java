// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ id b;

    public /* synthetic */ hd(id idVar, byte b) {
        this.a = b;
        this.b = idVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        id idVar = this.b;
        switch (b) {
            case 0:
                idVar.invalidateSelf();
                break;
            case 1:
            default:
                idVar.a();
                break;
        }
    }
}
