// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class nd6 implements vi8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ema b;

    public /* synthetic */ nd6(ema emaVar, byte b) {
        this.a = b;
        this.b = emaVar;
    }

    @Override // vi8
    public final void c(int i) {
        byte b = this.a;
        ema emaVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                if (i == 1) {
                    emaVar.run();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    emaVar.run();
                    break;
                }
                break;
        }
    }
}
