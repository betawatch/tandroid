// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nt1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wt1 b;

    public /* synthetic */ nt1(wt1 wt1Var, byte b) {
        this.a = b;
        this.b = wt1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wt1 wt1Var = this.b;
        switch (b) {
            case 0:
                ku1 ku1Var = wt1Var.a;
                new gn8((e) ku1Var, 8, true).show();
                ku1Var.getMessagesController().T3();
                break;
            case 1:
                ku1 ku1Var2 = wt1Var.a;
                new gn8((e) ku1Var2, 8, true).show();
                ku1Var2.getMessagesController().T3();
                break;
            case 2:
                ku1 ku1Var3 = wt1Var.a;
                new gn8((e) ku1Var3, 8, true).show();
                ku1Var3.getMessagesController().T3();
                break;
            case 3:
                wt1Var.a.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                break;
            case 4:
                ku1 ku1Var4 = wt1Var.a;
                ku1Var4.showDialog(new gn8((e) ku1Var4, 39, false));
                break;
            case 5:
                ku1 ku1Var5 = wt1Var.a;
                ku1Var5.A5 = null;
                ku1Var5.B5 = null;
                break;
            case 6:
                ku1 ku1Var6 = wt1Var.a;
                ku1Var6.A5 = null;
                ku1Var6.B5 = null;
                break;
            case 7:
                wt1Var.a.e0.v1();
                break;
            case 8:
                wt1Var.a.e0.v1();
                break;
            default:
                ku1 ku1Var7 = wt1Var.a;
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.b1 = true;
                ku1Var7.presentFragment(themeActivity);
                break;
        }
    }
}
