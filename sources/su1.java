// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class su1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jv1 b;

    public /* synthetic */ su1(jv1 jv1Var, byte b) {
        this.a = b;
        this.b = jv1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jv1 jv1Var = this.b;
        switch (b) {
            case 0:
                zv1 zv1Var = jv1Var.a;
                zv1Var.w5 = null;
                zv1Var.x5 = null;
                break;
            case 1:
                zv1 zv1Var2 = jv1Var.a;
                new lv8((e) zv1Var2, 8, true).show();
                zv1Var2.getMessagesController().R3();
                break;
            case 2:
                zv1 zv1Var3 = jv1Var.a;
                new lv8((e) zv1Var3, 8, true).show();
                zv1Var3.getMessagesController().R3();
                break;
            case 3:
                zv1 zv1Var4 = jv1Var.a;
                new lv8((e) zv1Var4, 8, true).show();
                zv1Var4.getMessagesController().R3();
                break;
            case 4:
                jv1Var.a.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                break;
            case 5:
                zv1 zv1Var5 = jv1Var.a;
                zv1Var5.w5 = null;
                zv1Var5.x5 = null;
                break;
            case 6:
                jv1Var.a.b0.o1();
                break;
            case 7:
                jv1Var.a.b0.o1();
                break;
            case 8:
                zv1 zv1Var6 = jv1Var.a;
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.Y0 = true;
                zv1Var6.presentFragment(themeActivity);
                break;
            default:
                zv1 zv1Var7 = jv1Var.a;
                zv1Var7.showDialog(new lv8((e) zv1Var7, 39, false));
                break;
        }
    }
}
