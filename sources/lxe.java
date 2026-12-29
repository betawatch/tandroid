// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class lxe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mxe b;

    public /* synthetic */ lxe(mxe mxeVar, byte b) {
        this.a = b;
        this.b = mxeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mxe mxeVar = this.b;
        switch (b) {
            case 0:
                mxeVar.F = null;
                if (mxeVar.G != -1) {
                    mxeVar.H.getNotificationCenter().j(mxeVar.G);
                    mxeVar.G = -1;
                    break;
                }
                break;
            default:
                mxeVar.F = null;
                if (mxeVar.G != -1) {
                    mxeVar.H.getNotificationCenter().j(mxeVar.G);
                    mxeVar.G = -1;
                    break;
                }
                break;
        }
    }
}
