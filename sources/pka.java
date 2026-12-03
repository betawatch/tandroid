// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class pka implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rka b;

    public /* synthetic */ pka(rka rkaVar, byte b) {
        this.a = b;
        this.b = rkaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        rka rkaVar = this.b;
        switch (b) {
            case 0:
                rkaVar.post(new pka(rkaVar, b2));
                break;
            default:
                rkaVar.c0.N0 = true;
                rkaVar.I.clear();
                rkaVar.J.clear();
                rkaVar.K.clear();
                rkaVar.invalidate();
                break;
        }
    }
}
