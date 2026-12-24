// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dd6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pc6 b;

    public /* synthetic */ dd6(pc6 pc6Var, byte b) {
        this.a = b;
        this.b = pc6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pc6 pc6Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.J1;
                try {
                    pc6Var.run();
                    break;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.J1;
                try {
                    pc6Var.run();
                    break;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.J1;
                try {
                    pc6Var.run();
                    break;
                } catch (Exception e3) {
                    tk4.g(e3, true);
                }
        }
    }
}
