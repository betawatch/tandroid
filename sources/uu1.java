// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uu1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lv1 b;

    public /* synthetic */ uu1(lv1 lv1Var, byte b) {
        this.a = b;
        this.b = lv1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lv1 lv1Var = this.b;
        switch (b) {
            case 0:
                bw1 bw1Var = lv1Var.a;
                bw1Var.v5 = null;
                bw1Var.w5 = null;
                break;
            case 1:
                bw1 bw1Var2 = lv1Var.a;
                new cq8((e) bw1Var2, 8, true).show();
                bw1Var2.getMessagesController().N3();
                break;
            case 2:
                bw1 bw1Var3 = lv1Var.a;
                new cq8((e) bw1Var3, 8, true).show();
                bw1Var3.getMessagesController().N3();
                break;
            case 3:
                bw1 bw1Var4 = lv1Var.a;
                new cq8((e) bw1Var4, 8, true).show();
                bw1Var4.getMessagesController().N3();
                break;
            case 4:
                lv1Var.a.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                break;
            case 5:
                bw1 bw1Var5 = lv1Var.a;
                bw1Var5.v5 = null;
                bw1Var5.w5 = null;
                break;
            case 6:
                lv1Var.a.a0.o1();
                break;
            case 7:
                lv1Var.a.a0.o1();
                break;
            case 8:
                bw1 bw1Var6 = lv1Var.a;
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.V0 = true;
                bw1Var6.presentFragment(themeActivity);
                break;
            default:
                bw1 bw1Var7 = lv1Var.a;
                bw1Var7.showDialog(new cq8((e) bw1Var7, 39, false));
                break;
        }
    }
}
