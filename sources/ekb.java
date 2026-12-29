// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class ekb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rlb b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ ekb(rlb rlbVar, boolean z, byte b) {
        this.a = b;
        this.b = rlbVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        rlb rlbVar = this.b;
        switch (b) {
            case 0:
                rlbVar.V = null;
                rlbVar.e = false;
                rlbVar.p(z);
                break;
            case 1:
                rlbVar.d(z);
                break;
            default:
                if (!z) {
                    rlbVar.N0.b(false, false);
                    break;
                }
                break;
        }
    }
}
