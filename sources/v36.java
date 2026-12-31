// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class v36 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m8a b;

    public /* synthetic */ v36(m8a m8aVar, byte b) {
        this.a = b;
        this.b = m8aVar;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        m8a m8aVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.I1;
                if (m8aVar != null && "paid".equals(str)) {
                    m8aVar.run();
                    break;
                }
                break;
            default:
                if (m8aVar != null && "paid".equals(str)) {
                    m8aVar.run();
                    break;
                }
                break;
        }
    }
}
