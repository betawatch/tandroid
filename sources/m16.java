// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class m16 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y06 b;

    public /* synthetic */ m16(y06 y06Var, byte b) {
        this.a = b;
        this.b = y06Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y06 y06Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                try {
                    y06Var.run();
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.I1;
                try {
                    y06Var.run();
                    break;
                } catch (Exception e2) {
                    xc4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.I1;
                try {
                    y06Var.run();
                    break;
                } catch (Exception e3) {
                    xc4.g(e3, true);
                }
        }
    }
}
