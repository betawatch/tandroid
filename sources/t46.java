// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t46 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kba b;

    public /* synthetic */ t46(kba kbaVar, byte b) {
        this.a = b;
        this.b = kbaVar;
    }

    @Override // fkc
    public final void a(Object obj) {
        byte b = this.a;
        kba kbaVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.C1;
                if (kbaVar != null && "paid".equals(str)) {
                    kbaVar.run();
                    break;
                }
                break;
            default:
                if (kbaVar != null && "paid".equals(str)) {
                    kbaVar.run();
                    break;
                }
                break;
        }
    }
}
