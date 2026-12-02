// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
