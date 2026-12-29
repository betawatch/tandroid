// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class tpa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nsa b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ tpa(nsa nsaVar, boolean z, byte b) {
        this.a = b;
        this.b = nsaVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        nsa nsaVar = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    nsaVar.d0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    nsaVar.h0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
