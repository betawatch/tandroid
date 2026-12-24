// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d76 implements id8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ofa b;

    public /* synthetic */ d76(ofa ofaVar, byte b) {
        this.a = b;
        this.b = ofaVar;
    }

    @Override // id8
    public final void c(int i) {
        byte b = this.a;
        ofa ofaVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.G1;
                if (i == 1) {
                    ofaVar.run();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    ofaVar.run();
                    break;
                }
                break;
        }
    }
}
