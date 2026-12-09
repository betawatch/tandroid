// default package

import android.os.Bundle;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qi3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qk3 b;

    public /* synthetic */ qi3(qk3 qk3Var, byte b) {
        this.a = b;
        this.b = qk3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        qk3 qk3Var = this.b;
        switch (b) {
            case 0:
                bm3 bm3Var = qk3Var.P0;
                if (!bm3Var.M || !bm3Var.u3().H()) {
                    bm3Var.R4(true, true);
                    break;
                } else {
                    bm3Var.F0.h();
                    break;
                }
                break;
            case 1:
                qk3Var.P0.F0.j(0L);
                break;
            case 2:
                Bundle bundle = new Bundle();
                bm3 bm3Var2 = qk3Var.P0;
                i = ((e) bm3Var2).currentAccount;
                bundle.putLong("dialog_id", njc.h(i).e());
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                bundle.putInt("start_from", 9);
                bm3Var2.presentFragment(new as6(bundle, null));
                break;
            default:
                Bundle bundle2 = new Bundle();
                bm3 bm3Var3 = qk3Var.P0;
                i2 = ((e) bm3Var3).currentAccount;
                bundle2.putLong("dialog_id", njc.h(i2).e());
                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                bm3Var3.presentFragment(new as6(bundle2, null));
                break;
        }
    }
}
