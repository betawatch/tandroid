// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hu1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yu1 b;

    public /* synthetic */ hu1(yu1 yu1Var, byte b) {
        this.a = b;
        this.b = yu1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yu1 yu1Var = this.b;
        switch (b) {
            case 0:
                ov1 ov1Var = yu1Var.a;
                ov1Var.v5 = null;
                ov1Var.w5 = null;
                break;
            case 1:
                ov1 ov1Var2 = yu1Var.a;
                new op8((e) ov1Var2, 8, true).show();
                ov1Var2.getMessagesController().O3();
                break;
            case 2:
                ov1 ov1Var3 = yu1Var.a;
                new op8((e) ov1Var3, 8, true).show();
                ov1Var3.getMessagesController().O3();
                break;
            case 3:
                ov1 ov1Var4 = yu1Var.a;
                new op8((e) ov1Var4, 8, true).show();
                ov1Var4.getMessagesController().O3();
                break;
            case 4:
                yu1Var.a.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                break;
            case 5:
                ov1 ov1Var5 = yu1Var.a;
                ov1Var5.v5 = null;
                ov1Var5.w5 = null;
                break;
            case 6:
                yu1Var.a.a0.o1();
                break;
            case 7:
                yu1Var.a.a0.o1();
                break;
            case 8:
                ov1 ov1Var6 = yu1Var.a;
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.V0 = true;
                ov1Var6.presentFragment(themeActivity);
                break;
            default:
                ov1 ov1Var7 = yu1Var.a;
                ov1Var7.showDialog(new op8((e) ov1Var7, 39, false));
                break;
        }
    }
}
