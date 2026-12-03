// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class k46 implements a88 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ caa b;

    public /* synthetic */ k46(caa caaVar, byte b) {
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
