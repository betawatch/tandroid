// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mea b;

    public /* synthetic */ bea(mea meaVar, byte b) {
        this.a = b;
        this.b = meaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mea meaVar = this.b;
        switch (b) {
            case 0:
                meaVar.c0();
                break;
            case 1:
                m11.u(meaVar.getParentActivity(), nd6.M0(2131752087, null));
                break;
            default:
                meaVar.c.g3.O(true);
                break;
        }
    }
}
