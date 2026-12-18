// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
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
