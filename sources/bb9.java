// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class bb9 extends g8a {
    public final /* synthetic */ db9 f2;
    public final /* synthetic */ w7a[] g2;
    public final /* synthetic */ eb9 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bb9(eb9 eb9Var, eb9 eb9Var2, Activity activity, Integer num, db9 db9Var, w7a[] w7aVarArr) {
        super(eb9Var2, activity, false, num, 2, null);
        this.h2 = eb9Var;
        this.f2 = db9Var;
        this.g2 = w7aVarArr;
    }

    @Override // g8a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        if (l != null) {
            eb9 eb9Var = this.h2;
            i = ((e) eb9Var).currentAccount;
            sw6.d0(i).d2("animated_" + l);
            this.f2.a(true);
            w7a w7aVar = this.g2[0];
            if (w7aVar != null) {
                eb9Var.n = null;
                w7aVar.dismiss();
            }
        }
    }

    @Override // g8a
    public final void q(p7a p7aVar, nb9 nb9Var) {
        int i;
        eb9 eb9Var = this.h2;
        i = ((e) eb9Var).currentAccount;
        sw6.d0(i).d2(nb9Var.f);
        this.f2.a(true);
        w7a w7aVar = this.g2[0];
        if (w7aVar != null) {
            eb9Var.n = null;
            w7aVar.dismiss();
        }
    }
}
