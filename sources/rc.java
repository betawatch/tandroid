// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
