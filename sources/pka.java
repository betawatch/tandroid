// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
