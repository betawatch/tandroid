// default package

import android.os.Bundle;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cl3 b;

    public /* synthetic */ aj3(cl3 cl3Var, byte b) {
        this.a = b;
        this.b = cl3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        cl3 cl3Var = this.b;
        switch (b) {
            case 0:
                om3 om3Var = cl3Var.P0;
                if (!om3Var.M || !om3Var.v3().H()) {
                    om3Var.S4(true, true);
                    break;
                } else {
                    om3Var.F0.h();
                    break;
                }
                break;
            case 1:
                cl3Var.P0.F0.j(0L);
                break;
            case 2:
                Bundle bundle = new Bundle();
                om3 om3Var2 = cl3Var.P0;
                i = ((e) om3Var2).currentAccount;
                bundle.putLong("dialog_id", znc.h(i).e());
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                bundle.putInt("start_from", 9);
                om3Var2.presentFragment(new bu6(bundle, null));
                break;
            default:
                Bundle bundle2 = new Bundle();
                om3 om3Var3 = cl3Var.P0;
                i2 = ((e) om3Var3).currentAccount;
                bundle2.putLong("dialog_id", znc.h(i2).e());
                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                om3Var3.presentFragment(new bu6(bundle2, null));
                break;
        }
    }
}
