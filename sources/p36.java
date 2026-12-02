// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
