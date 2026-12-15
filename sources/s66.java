// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s66 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qda b;

    public /* synthetic */ s66(qda qdaVar, byte b) {
        this.a = b;
        this.b = qdaVar;
    }

    @Override // zmc
    public final void a(Object obj) {
        byte b = this.a;
        qda qdaVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.D1;
                if (qdaVar != null && "paid".equals(str)) {
                    qdaVar.run();
                    break;
                }
                break;
            default:
                if (qdaVar != null && "paid".equals(str)) {
                    qdaVar.run();
                    break;
                }
                break;
        }
    }
}
