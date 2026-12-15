// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q66 implements nb8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mda b;

    public /* synthetic */ q66(mda mdaVar, byte b) {
        this.a = b;
        this.b = mdaVar;
    }

    @Override // nb8
    public final void c(int i) {
        byte b = this.a;
        mda mdaVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.D1;
                if (i == 1) {
                    mdaVar.run();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    mdaVar.run();
                    break;
                }
                break;
        }
    }
}
