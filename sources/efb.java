// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class efb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bgb b;

    public /* synthetic */ efb(bgb bgbVar, byte b) {
        this.a = b;
        this.b = bgbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bgb bgbVar = this.b;
        switch (b) {
            case 0:
                bgbVar.s = true;
                bgbVar.l.edit().putBoolean("read_loaded", true).apply();
                break;
            case 1:
            default:
                bgbVar.R = false;
                bgbVar.S = null;
                break;
        }
    }
}
