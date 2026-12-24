// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gy0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mxa b;

    public /* synthetic */ gy0(mxa mxaVar, byte b) {
        this.a = b;
        this.b = mxaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mxa mxaVar = this.b;
        switch (b) {
            case 0:
                mxaVar.a(true);
                break;
            case 1:
                mxaVar.a(true);
                break;
            case 2:
                mxaVar.a(true);
                break;
            case 3:
                if (!mxaVar.I && mxaVar.W) {
                    mxaVar.c();
                    break;
                }
                break;
            default:
                mxaVar.a(true);
                break;
        }
    }
}
