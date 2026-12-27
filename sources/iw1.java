// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iw1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ax1 b;

    public /* synthetic */ iw1(ax1 ax1Var, byte b) {
        this.a = b;
        this.b = ax1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ax1 ax1Var = this.b;
        switch (b) {
            case 0:
                qx1 qx1Var = ax1Var.a;
                qx1Var.A5 = null;
                qx1Var.B5 = null;
                break;
            case 1:
                qx1 qx1Var2 = ax1Var.a;
                new w09((e) qx1Var2, 8, true).show();
                qx1Var2.getMessagesController().V3();
                break;
            case 2:
                qx1 qx1Var3 = ax1Var.a;
                new w09((e) qx1Var3, 8, true).show();
                qx1Var3.getMessagesController().V3();
                break;
            case 3:
                qx1 qx1Var4 = ax1Var.a;
                new w09((e) qx1Var4, 8, true).show();
                qx1Var4.getMessagesController().V3();
                break;
            case 4:
                ax1Var.a.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                break;
            case 5:
                qx1 qx1Var5 = ax1Var.a;
                qx1Var5.showDialog(new w09((e) qx1Var5, 39, false));
                break;
            case 6:
                qx1 qx1Var6 = ax1Var.a;
                qx1Var6.A5 = null;
                qx1Var6.B5 = null;
                break;
            case 7:
                ax1Var.a.e0.u1();
                break;
            case 8:
                ax1Var.a.e0.u1();
                break;
            default:
                qx1 qx1Var7 = ax1Var.a;
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.b1 = true;
                qx1Var7.presentFragment(themeActivity);
                break;
        }
    }
}
