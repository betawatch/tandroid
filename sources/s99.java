// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class s99 extends x6a {
    public final /* synthetic */ u99 f2;
    public final /* synthetic */ n6a[] g2;
    public final /* synthetic */ v99 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s99(v99 v99Var, v99 v99Var2, Activity activity, Integer num, u99 u99Var, n6a[] n6aVarArr) {
        super(v99Var2, activity, false, num, 2, null);
        this.h2 = v99Var;
        this.f2 = u99Var;
        this.g2 = n6aVarArr;
    }

    @Override // x6a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        if (l != null) {
            v99 v99Var = this.h2;
            i = ((e) v99Var).currentAccount;
            gw6.d0(i).d2("animated_" + l);
            this.f2.a(true);
            n6a n6aVar = this.g2[0];
            if (n6aVar != null) {
                v99Var.n = null;
                n6aVar.dismiss();
            }
        }
    }

    @Override // x6a
    public final void q(g6a g6aVar, ea9 ea9Var) {
        int i;
        v99 v99Var = this.h2;
        i = ((e) v99Var).currentAccount;
        gw6.d0(i).d2(ea9Var.f);
        this.f2.a(true);
        n6a n6aVar = this.g2[0];
        if (n6aVar != null) {
            v99Var.n = null;
            n6aVar.dismiss();
        }
    }
}
