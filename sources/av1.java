// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class av1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rv1 b;

    public /* synthetic */ av1(rv1 rv1Var, byte b) {
        this.a = b;
        this.b = rv1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rv1 rv1Var = this.b;
        switch (b) {
            case 0:
                hw1 hw1Var = rv1Var.a;
                hw1Var.v5 = null;
                hw1Var.w5 = null;
                break;
            case 1:
                hw1 hw1Var2 = rv1Var.a;
                new os8((e) hw1Var2, 8, true).show();
                hw1Var2.getMessagesController().P3();
                break;
            case 2:
                hw1 hw1Var3 = rv1Var.a;
                new os8((e) hw1Var3, 8, true).show();
                hw1Var3.getMessagesController().P3();
                break;
            case 3:
                hw1 hw1Var4 = rv1Var.a;
                new os8((e) hw1Var4, 8, true).show();
                hw1Var4.getMessagesController().P3();
                break;
            case 4:
                rv1Var.a.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                break;
            case 5:
                hw1 hw1Var5 = rv1Var.a;
                hw1Var5.v5 = null;
                hw1Var5.w5 = null;
                break;
            case 6:
                rv1Var.a.a0.n1();
                break;
            case 7:
                rv1Var.a.a0.n1();
                break;
            case 8:
                hw1 hw1Var6 = rv1Var.a;
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.U0 = true;
                hw1Var6.presentFragment(themeActivity);
                break;
            default:
                hw1 hw1Var7 = rv1Var.a;
                hw1Var7.showDialog(new os8((e) hw1Var7, 39, false));
                break;
        }
    }
}
