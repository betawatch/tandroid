// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
