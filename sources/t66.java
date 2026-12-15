// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t66 implements rb8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qda b;

    public /* synthetic */ t66(qda qdaVar, byte b) {
        this.a = b;
        this.b = qdaVar;
    }

    @Override // rb8
    public final void c(int i) {
        byte b = this.a;
        qda qdaVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.D1;
                if (i == 1) {
                    qdaVar.run();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    qdaVar.run();
                    break;
                }
                break;
        }
    }
}
