// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cpa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tsa b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ cpa(tsa tsaVar, boolean z, byte b) {
        this.a = b;
        this.b = tsaVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        tsa tsaVar = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    tsaVar.p0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    tsaVar.t0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
