// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j46 implements z78 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ baa b;

    public /* synthetic */ j46(baa baaVar, byte b) {
        this.a = b;
        this.b = baaVar;
    }

    @Override // z78
    public final void c(int i) {
        byte b = this.a;
        baa baaVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                if (i == 1) {
                    baaVar.run();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    baaVar.run();
                    break;
                }
                break;
        }
    }
}
