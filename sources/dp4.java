// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dp4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fyb b;

    public /* synthetic */ dp4(fyb fybVar, byte b) {
        this.a = b;
        this.b = fybVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fyb fybVar = this.b;
        switch (b) {
            case 0:
                uv7.e().k(uv7.y4, fybVar, Boolean.TRUE, null, -1);
                break;
            default:
                fybVar.r();
                break;
        }
    }
}
