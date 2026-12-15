// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sc b;

    public /* synthetic */ rc(sc scVar, byte b) {
        this.a = b;
        this.b = scVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sc scVar = this.b;
        switch (b) {
            case 0:
                scVar.invalidateSelf();
                break;
            case 1:
            default:
                scVar.a();
                break;
        }
    }
}
