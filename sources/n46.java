// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class n46 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uh5 b;

    public /* synthetic */ n46(uh5 uh5Var, byte b) {
        this.a = b;
        this.b = uh5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uh5 uh5Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                try {
                    uh5Var.run();
                    break;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.C1;
                try {
                    uh5Var.run();
                    break;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.C1;
                try {
                    uh5Var.run();
                    break;
                } catch (Exception e3) {
                    if4.g(e3, true);
                }
        }
    }
}
