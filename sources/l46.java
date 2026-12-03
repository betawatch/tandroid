// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l46 implements a88 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ caa b;

    public /* synthetic */ l46(caa caaVar, byte b) {
        this.a = b;
        this.b = caaVar;
    }

    @Override // a88
    public final void c(int i) {
        byte b = this.a;
        caa caaVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                if (i == 1) {
                    caaVar.run();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    caaVar.run();
                    break;
                }
                break;
        }
    }
}
