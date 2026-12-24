// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bna b;

    public /* synthetic */ oma(bna bnaVar, byte b) {
        this.a = b;
        this.b = bnaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bna bnaVar = this.b;
        switch (b) {
            case 0:
                bnaVar.c0();
                break;
            case 1:
                s11.u(bnaVar.getParentActivity(), wi6.M0(2131752110, null));
                break;
            default:
                bnaVar.c.g3.O(true);
                break;
        }
    }
}
