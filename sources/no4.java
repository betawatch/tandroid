// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class no4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mwb b;

    public /* synthetic */ no4(mwb mwbVar, byte b) {
        this.a = b;
        this.b = mwbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mwb mwbVar = this.b;
        switch (b) {
            case 0:
                dv7.e().k(dv7.y4, mwbVar, Boolean.TRUE, null, -1);
                break;
            default:
                mwbVar.r();
                break;
        }
    }
}
