// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class fcb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gcb b;

    public /* synthetic */ fcb(gcb gcbVar, byte b) {
        this.a = b;
        this.b = gcbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gcb gcbVar = this.b;
        switch (b) {
            case 0:
                gcbVar.b();
                break;
            default:
                gcbVar.b();
                break;
        }
    }
}
