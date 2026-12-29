// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class gxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ixa b;

    public /* synthetic */ gxa(ixa ixaVar, byte b) {
        this.a = b;
        this.b = ixaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ixa ixaVar = this.b;
        switch (b) {
            case 0:
                ixaVar.X0 = false;
                if (!ixaVar.a1 && ixaVar.Y0) {
                    ixaVar.y(true);
                    break;
                }
                break;
            case 1:
                ixaVar.X0 = false;
                break;
            case 2:
                ixaVar.a1 = false;
                if (!ixaVar.X0 && ixaVar.Y0) {
                    ixaVar.y(true);
                    break;
                }
                break;
            default:
                ixaVar.a1 = false;
                break;
        }
    }
}
