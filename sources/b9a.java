// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class b9a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hba b;
    public final /* synthetic */ h5d c;

    public /* synthetic */ b9a(hba hbaVar, h5d h5dVar, byte b) {
        this.a = b;
        this.b = hbaVar;
        this.c = h5dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h5d h5dVar = this.c;
        hba hbaVar = this.b;
        switch (b) {
            case 0:
                hbaVar.getMessagesController().b4(h5dVar.pts, -1, h5dVar.pts_count);
                break;
            case 1:
                hbaVar.getMessagesController().b4(h5dVar.pts, -1, h5dVar.pts_count);
                break;
            default:
                hbaVar.getMessagesController().b4(h5dVar.pts, -1, h5dVar.pts_count);
                break;
        }
    }
}
