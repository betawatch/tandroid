// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c76 implements mb8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uca b;

    public /* synthetic */ c76(uca ucaVar, byte b) {
        this.a = b;
        this.b = ucaVar;
    }

    @Override // mb8
    public final void d(int i) {
        byte b = this.a;
        uca ucaVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                if (i == 1) {
                    ucaVar.run();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    ucaVar.run();
                    break;
                }
                break;
        }
    }
}
