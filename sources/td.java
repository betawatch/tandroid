// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class td implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ud b;

    public /* synthetic */ td(ud udVar, byte b) {
        this.a = b;
        this.b = udVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ud udVar = this.b;
        switch (b) {
            case 0:
                udVar.invalidateSelf();
                break;
            case 1:
            default:
                udVar.a();
                break;
        }
    }
}
