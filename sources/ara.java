// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ara implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kua b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ ara(kua kuaVar, boolean z, byte b) {
        this.a = b;
        this.b = kuaVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        kua kuaVar = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    kuaVar.a0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    kuaVar.e0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
