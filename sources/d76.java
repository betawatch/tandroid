// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
