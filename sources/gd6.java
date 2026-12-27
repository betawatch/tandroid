// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gd6 implements qi8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wla b;

    public /* synthetic */ gd6(wla wlaVar, byte b) {
        this.a = b;
        this.b = wlaVar;
    }

    @Override // qi8
    public final void c(int i) {
        byte b = this.a;
        wla wlaVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                if (i == 1) {
                    wlaVar.run();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    wlaVar.run();
                    break;
                }
                break;
        }
    }
}
