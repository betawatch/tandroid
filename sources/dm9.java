// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class dm9 extends xja {
    public final /* synthetic */ fm9 i2;
    public final /* synthetic */ oja[] j2;
    public final /* synthetic */ gm9 k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dm9(gm9 gm9Var, gm9 gm9Var2, Activity activity, Integer num, fm9 fm9Var, oja[] ojaVarArr) {
        super(gm9Var2, activity, false, num, 2, null);
        this.k2 = gm9Var;
        this.i2 = fm9Var;
        this.j2 = ojaVarArr;
    }

    @Override // xja
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        if (l != null) {
            gm9 gm9Var = this.k2;
            i = ((e) gm9Var).currentAccount;
            x57.e0(i).e2("animated_" + l);
            this.i2.a(true);
            oja ojaVar = this.j2[0];
            if (ojaVar != null) {
                gm9Var.n = null;
                ojaVar.dismiss();
            }
        }
    }

    @Override // xja
    public final void p(hja hjaVar, pm9 pm9Var) {
        int i;
        gm9 gm9Var = this.k2;
        i = ((e) gm9Var).currentAccount;
        x57.e0(i).e2(pm9Var.f);
        this.i2.a(true);
        oja ojaVar = this.j2[0];
        if (ojaVar != null) {
            gm9Var.n = null;
            ojaVar.dismiss();
        }
    }
}
