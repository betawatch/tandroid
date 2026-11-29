// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k26 implements i58 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j7a b;

    public /* synthetic */ k26(j7a j7aVar, byte b) {
        this.a = b;
        this.b = j7aVar;
    }

    @Override // i58
    public final void c(int i) {
        byte b = this.a;
        j7a j7aVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                if (i == 1) {
                    j7aVar.run();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    j7aVar.run();
                    break;
                }
                break;
        }
    }
}
