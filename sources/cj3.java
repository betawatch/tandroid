// default package

import android.os.Bundle;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dl3 b;

    public /* synthetic */ cj3(dl3 dl3Var, byte b) {
        this.a = b;
        this.b = dl3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        dl3 dl3Var = this.b;
        switch (b) {
            case 0:
                om3 om3Var = dl3Var.P0;
                if (!om3Var.M || !om3Var.v3().H()) {
                    om3Var.S4(true, true);
                    break;
                } else {
                    om3Var.F0.h();
                    break;
                }
                break;
            case 1:
                dl3Var.P0.F0.j(0L);
                break;
            case 2:
                Bundle bundle = new Bundle();
                om3 om3Var2 = dl3Var.P0;
                i = ((e) om3Var2).currentAccount;
                bundle.putLong("dialog_id", ilc.h(i).e());
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                bundle.putInt("start_from", 9);
                om3Var2.presentFragment(new zs6(bundle, null));
                break;
            default:
                Bundle bundle2 = new Bundle();
                om3 om3Var3 = dl3Var.P0;
                i2 = ((e) om3Var3).currentAccount;
                bundle2.putLong("dialog_id", ilc.h(i2).e());
                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                om3Var3.presentFragment(new zs6(bundle2, null));
                break;
        }
    }
}
