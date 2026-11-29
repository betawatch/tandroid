// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class c8b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z8b b;

    public /* synthetic */ c8b(z8b z8bVar, byte b) {
        this.a = b;
        this.b = z8bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z8b z8bVar = this.b;
        switch (b) {
            case 0:
                z8bVar.s = true;
                z8bVar.l.edit().putBoolean("read_loaded", true).apply();
                break;
            case 1:
            default:
                z8bVar.R = false;
                z8bVar.S = null;
                break;
        }
    }
}
