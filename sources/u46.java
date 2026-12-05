// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u46 implements i98 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kba b;

    public /* synthetic */ u46(kba kbaVar, byte b) {
        this.a = b;
        this.b = kbaVar;
    }

    @Override // i98
    public final void c(int i) {
        byte b = this.a;
        kba kbaVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                if (i == 1) {
                    kbaVar.run();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    kbaVar.run();
                    break;
                }
                break;
        }
    }
}
