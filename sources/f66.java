// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f66 implements ua8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pca b;

    public /* synthetic */ f66(pca pcaVar, byte b) {
        this.a = b;
        this.b = pcaVar;
    }

    @Override // ua8
    public final void d(int i) {
        byte b = this.a;
        pca pcaVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                if (i == 1) {
                    pcaVar.run();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    pcaVar.run();
                    break;
                }
                break;
        }
    }
}
