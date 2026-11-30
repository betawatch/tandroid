// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nha implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pha b;

    public /* synthetic */ nha(pha phaVar, byte b) {
        this.a = b;
        this.b = phaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        pha phaVar = this.b;
        switch (b) {
            case 0:
                phaVar.post(new nha(phaVar, b2));
                break;
            default:
                phaVar.c0.N0 = true;
                phaVar.I.clear();
                phaVar.J.clear();
                phaVar.K.clear();
                phaVar.invalidate();
                break;
        }
    }
}
