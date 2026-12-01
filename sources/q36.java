// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q36 implements j78 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m9a b;

    public /* synthetic */ q36(m9a m9aVar, byte b) {
        this.a = b;
        this.b = m9aVar;
    }

    @Override // j78
    public final void c(int i) {
        byte b = this.a;
        m9a m9aVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                if (i == 1) {
                    m9aVar.run();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    m9aVar.run();
                    break;
                }
                break;
        }
    }
}
