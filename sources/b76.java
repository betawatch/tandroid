// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b76 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n86 b;

    public /* synthetic */ b76(n86 n86Var, byte b) {
        this.a = b;
        this.b = n86Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n86 n86Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.G1;
                try {
                    n86Var.run();
                    break;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.G1;
                try {
                    n86Var.run();
                    break;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.G1;
                try {
                    n86Var.run();
                    break;
                } catch (Exception e3) {
                    zf4.g(e3, true);
                }
        }
    }
}
