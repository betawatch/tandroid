// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class kb9 extends r8a {
    public final /* synthetic */ mb9 f2;
    public final /* synthetic */ h8a[] g2;
    public final /* synthetic */ nb9 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb9(nb9 nb9Var, nb9 nb9Var2, Activity activity, Integer num, mb9 mb9Var, h8a[] h8aVarArr) {
        super(nb9Var2, activity, false, num, 2, null);
        this.h2 = nb9Var;
        this.f2 = mb9Var;
        this.g2 = h8aVarArr;
    }

    @Override // r8a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        if (l != null) {
            nb9 nb9Var = this.h2;
            i = ((e) nb9Var).currentAccount;
            yw6.d0(i).d2("animated_" + l);
            this.f2.a(true);
            h8a h8aVar = this.g2[0];
            if (h8aVar != null) {
                nb9Var.n = null;
                h8aVar.dismiss();
            }
        }
    }

    @Override // r8a
    public final void q(a8a a8aVar, wb9 wb9Var) {
        int i;
        nb9 nb9Var = this.h2;
        i = ((e) nb9Var).currentAccount;
        yw6.d0(i).d2(wb9Var.f);
        this.f2.a(true);
        h8a h8aVar = this.g2[0];
        if (h8aVar != null) {
            nb9Var.n = null;
            h8aVar.dismiss();
        }
    }
}
