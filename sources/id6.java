// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class id6 implements sj8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wma b;

    public /* synthetic */ id6(wma wmaVar, byte b) {
        this.a = b;
        this.b = wmaVar;
    }

    @Override // sj8
    public final void c(int i) {
        byte b = this.a;
        wma wmaVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                if (i == 1) {
                    wmaVar.run();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    wmaVar.run();
                    break;
                }
                break;
        }
    }
}
