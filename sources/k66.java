// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k66 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a86 b;

    public /* synthetic */ k66(a86 a86Var, byte b) {
        this.a = b;
        this.b = a86Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a86 a86Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.D1;
                try {
                    a86Var.run();
                    break;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.D1;
                try {
                    a86Var.run();
                    break;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.D1;
                try {
                    a86Var.run();
                    break;
                } catch (Exception e3) {
                    cg4.g(e3, true);
                }
        }
    }
}
