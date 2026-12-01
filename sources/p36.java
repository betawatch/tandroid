// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p36 implements k78 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n9a b;

    public /* synthetic */ p36(n9a n9aVar, byte b) {
        this.a = b;
        this.b = n9aVar;
    }

    @Override // k78
    public final void c(int i) {
        byte b = this.a;
        n9a n9aVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                if (i == 1) {
                    n9aVar.run();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    n9aVar.run();
                    break;
                }
                break;
        }
    }
}
