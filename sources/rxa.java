// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class rxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a1b b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ rxa(a1b a1bVar, boolean z, byte b) {
        this.a = b;
        this.b = a1bVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        a1b a1bVar = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    a1bVar.d0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    a1bVar.h0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
