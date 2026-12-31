// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class q36 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b36 b;

    public /* synthetic */ q36(b36 b36Var, byte b) {
        this.a = b;
        this.b = b36Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b36 b36Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                try {
                    b36Var.run();
                    break;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.I1;
                try {
                    b36Var.run();
                    break;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.I1;
                try {
                    b36Var.run();
                    break;
                } catch (Exception e3) {
                    qe4.g(e3, true);
                }
        }
    }
}
