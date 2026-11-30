// default package

import android.os.Bundle;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pg3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ri3 b;

    public /* synthetic */ pg3(ri3 ri3Var, byte b) {
        this.a = b;
        this.b = ri3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        ri3 ri3Var = this.b;
        switch (b) {
            case 0:
                dk3 dk3Var = ri3Var.P0;
                if (!dk3Var.M || !dk3Var.u3().H()) {
                    dk3Var.Q4(true, true);
                    break;
                } else {
                    dk3Var.F0.h();
                    break;
                }
                break;
            case 1:
                ri3Var.P0.F0.j(0L);
                break;
            case 2:
                Bundle bundle = new Bundle();
                dk3 dk3Var2 = ri3Var.P0;
                i = ((e) dk3Var2).currentAccount;
                bundle.putLong("dialog_id", pdc.h(i).e());
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                bundle.putInt("start_from", 9);
                dk3Var2.presentFragment(new jn6(bundle, null));
                break;
            default:
                Bundle bundle2 = new Bundle();
                dk3 dk3Var3 = ri3Var.P0;
                i2 = ((e) dk3Var3).currentAccount;
                bundle2.putLong("dialog_id", pdc.h(i2).e());
                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                dk3Var3.presentFragment(new jn6(bundle2, null));
                break;
        }
    }
}
