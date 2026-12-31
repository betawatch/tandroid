// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class hja implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tla b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ hja(tla tlaVar, boolean z, byte b) {
        this.a = b;
        this.b = tlaVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        tla tlaVar = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    tlaVar.d0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    tlaVar.h0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
