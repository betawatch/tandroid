// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class t56 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ica b;

    public /* synthetic */ t56(ica icaVar, byte b) {
        this.a = b;
        this.b = icaVar;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        ica icaVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.D1;
                if (icaVar != null && "paid".equals(str)) {
                    icaVar.run();
                    break;
                }
                break;
            default:
                if (icaVar != null && "paid".equals(str)) {
                    icaVar.run();
                    break;
                }
                break;
        }
    }
}
