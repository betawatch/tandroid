// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class md6 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ema b;

    public /* synthetic */ md6(ema emaVar, byte b) {
        this.a = b;
        this.b = emaVar;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        ema emaVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.I1;
                if (emaVar != null && "paid".equals(str)) {
                    emaVar.run();
                    break;
                }
                break;
            default:
                if (emaVar != null && "paid".equals(str)) {
                    emaVar.run();
                    break;
                }
                break;
        }
    }
}
