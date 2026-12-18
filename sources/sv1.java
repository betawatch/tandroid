// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sv1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jw1 b;

    public /* synthetic */ sv1(jw1 jw1Var, byte b) {
        this.a = b;
        this.b = jw1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jw1 jw1Var = this.b;
        switch (b) {
            case 0:
                zw1 zw1Var = jw1Var.a;
                zw1Var.y5 = null;
                zw1Var.z5 = null;
                break;
            case 1:
                zw1 zw1Var2 = jw1Var.a;
                new m09((e) zw1Var2, 8, true).show();
                zw1Var2.getMessagesController().P3();
                break;
            case 2:
                zw1 zw1Var3 = jw1Var.a;
                new m09((e) zw1Var3, 8, true).show();
                zw1Var3.getMessagesController().P3();
                break;
            case 3:
                zw1 zw1Var4 = jw1Var.a;
                new m09((e) zw1Var4, 8, true).show();
                zw1Var4.getMessagesController().P3();
                break;
            case 4:
                jw1Var.a.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                break;
            case 5:
                zw1 zw1Var5 = jw1Var.a;
                zw1Var5.y5 = null;
                zw1Var5.z5 = null;
                break;
            case 6:
                jw1Var.a.d0.q1();
                break;
            case 7:
                jw1Var.a.d0.q1();
                break;
            case 8:
                zw1 zw1Var6 = jw1Var.a;
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.b1 = true;
                zw1Var6.presentFragment(themeActivity);
                break;
            default:
                zw1 zw1Var7 = jw1Var.a;
                zw1Var7.showDialog(new m09((e) zw1Var7, 39, false));
                break;
        }
    }
}
