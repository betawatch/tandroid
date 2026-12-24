// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c76 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ofa b;

    public /* synthetic */ c76(ofa ofaVar, byte b) {
        this.a = b;
        this.b = ofaVar;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        ofa ofaVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.G1;
                if (ofaVar != null && "paid".equals(str)) {
                    ofaVar.run();
                    break;
                }
                break;
            default:
                if (ofaVar != null && "paid".equals(str)) {
                    ofaVar.run();
                    break;
                }
                break;
        }
    }
}
