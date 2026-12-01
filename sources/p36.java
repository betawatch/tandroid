// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p36 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m9a b;

    public /* synthetic */ p36(m9a m9aVar, byte b) {
        this.a = b;
        this.b = m9aVar;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        m9a m9aVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.C1;
                if (m9aVar != null && "paid".equals(str)) {
                    m9aVar.run();
                    break;
                }
                break;
            default:
                if (m9aVar != null && "paid".equals(str)) {
                    m9aVar.run();
                    break;
                }
                break;
        }
    }
}
