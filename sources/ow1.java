// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ow1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gx1 b;

    public /* synthetic */ ow1(gx1 gx1Var, byte b) {
        this.a = b;
        this.b = gx1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gx1 gx1Var = this.b;
        switch (b) {
            case 0:
                wx1 wx1Var = gx1Var.a;
                wx1Var.z5 = null;
                wx1Var.A5 = null;
                break;
            case 1:
                wx1 wx1Var2 = gx1Var.a;
                new a19((e) wx1Var2, 8, true).show();
                wx1Var2.getMessagesController().U3();
                break;
            case 2:
                wx1 wx1Var3 = gx1Var.a;
                new a19((e) wx1Var3, 8, true).show();
                wx1Var3.getMessagesController().U3();
                break;
            case 3:
                wx1 wx1Var4 = gx1Var.a;
                new a19((e) wx1Var4, 8, true).show();
                wx1Var4.getMessagesController().U3();
                break;
            case 4:
                gx1Var.a.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                break;
            case 5:
                wx1 wx1Var5 = gx1Var.a;
                wx1Var5.z5 = null;
                wx1Var5.A5 = null;
                break;
            case 6:
                gx1Var.a.e0.u1();
                break;
            case 7:
                gx1Var.a.e0.u1();
                break;
            case 8:
                wx1 wx1Var6 = gx1Var.a;
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.b1 = true;
                wx1Var6.presentFragment(themeActivity);
                break;
            default:
                wx1 wx1Var7 = gx1Var.a;
                wx1Var7.showDialog(new a19((e) wx1Var7, 39, false));
                break;
        }
    }
}
