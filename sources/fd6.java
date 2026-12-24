// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fd6 implements xj8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ena b;

    public /* synthetic */ fd6(ena enaVar, byte b) {
        this.a = b;
        this.b = enaVar;
    }

    @Override // xj8
    public final void c(int i) {
        byte b = this.a;
        ena enaVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.J1;
                if (i == 1) {
                    enaVar.run();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    enaVar.run();
                    break;
                }
                break;
        }
    }
}
