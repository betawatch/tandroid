// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e66 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pca b;

    public /* synthetic */ e66(pca pcaVar, byte b) {
        this.a = b;
        this.b = pcaVar;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        pca pcaVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.C1;
                if (pcaVar != null && "paid".equals(str)) {
                    pcaVar.run();
                    break;
                }
                break;
            default:
                if (pcaVar != null && "paid".equals(str)) {
                    pcaVar.run();
                    break;
                }
                break;
        }
    }
}
