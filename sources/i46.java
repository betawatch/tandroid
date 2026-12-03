// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i46 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ baa b;

    public /* synthetic */ i46(baa baaVar, byte b) {
        this.a = b;
        this.b = baaVar;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        baa baaVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.C1;
                if (baaVar != null && "paid".equals(str)) {
                    baaVar.run();
                    break;
                }
                break;
            default:
                if (baaVar != null && "paid".equals(str)) {
                    baaVar.run();
                    break;
                }
                break;
        }
    }
}
