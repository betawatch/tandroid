// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class e9a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hba b;
    public final /* synthetic */ g8d c;

    public /* synthetic */ e9a(hba hbaVar, g8d g8dVar, byte b) {
        this.a = b;
        this.b = hbaVar;
        this.c = g8dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g8d g8dVar = this.c;
        hba hbaVar = this.b;
        switch (b) {
            case 0:
                hbaVar.getMessagesController().d4(g8dVar, false);
                break;
            default:
                hbaVar.getMessagesController().d4(g8dVar, false);
                break;
        }
    }
}
