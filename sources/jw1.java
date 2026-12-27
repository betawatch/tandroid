// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jw1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bx1 b;

    public /* synthetic */ jw1(bx1 bx1Var, byte b) {
        this.a = b;
        this.b = bx1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bx1 bx1Var = this.b;
        switch (b) {
            case 0:
                rx1 rx1Var = bx1Var.a;
                rx1Var.A5 = null;
                rx1Var.B5 = null;
                break;
            case 1:
                rx1 rx1Var2 = bx1Var.a;
                new w19((e) rx1Var2, 8, true).show();
                rx1Var2.getMessagesController().V3();
                break;
            case 2:
                rx1 rx1Var3 = bx1Var.a;
                new w19((e) rx1Var3, 8, true).show();
                rx1Var3.getMessagesController().V3();
                break;
            case 3:
                rx1 rx1Var4 = bx1Var.a;
                new w19((e) rx1Var4, 8, true).show();
                rx1Var4.getMessagesController().V3();
                break;
            case 4:
                bx1Var.a.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                break;
            case 5:
                rx1 rx1Var5 = bx1Var.a;
                rx1Var5.showDialog(new w19((e) rx1Var5, 39, false));
                break;
            case 6:
                rx1 rx1Var6 = bx1Var.a;
                rx1Var6.A5 = null;
                rx1Var6.B5 = null;
                break;
            case 7:
                bx1Var.a.e0.u1();
                break;
            case 8:
                bx1Var.a.e0.u1();
                break;
            default:
                rx1 rx1Var7 = bx1Var.a;
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.b1 = true;
                rx1Var7.presentFragment(themeActivity);
                break;
        }
    }
}
