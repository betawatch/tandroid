// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class c99 extends i6a {
    public final /* synthetic */ e99 f2;
    public final /* synthetic */ y5a[] g2;
    public final /* synthetic */ f99 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c99(f99 f99Var, f99 f99Var2, Activity activity, Integer num, e99 e99Var, y5a[] y5aVarArr) {
        super(f99Var2, activity, false, num, 2, null);
        this.h2 = f99Var;
        this.f2 = e99Var;
        this.g2 = y5aVarArr;
    }

    @Override // i6a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        if (l != null) {
            f99 f99Var = this.h2;
            i = ((e) f99Var).currentAccount;
            nv6.d0(i).d2("animated_" + l);
            this.f2.a(true);
            y5a y5aVar = this.g2[0];
            if (y5aVar != null) {
                f99Var.n = null;
                y5aVar.dismiss();
            }
        }
    }

    @Override // i6a
    public final void q(r5a r5aVar, o99 o99Var) {
        int i;
        f99 f99Var = this.h2;
        i = ((e) f99Var).currentAccount;
        nv6.d0(i).d2(o99Var.f);
        this.f2.a(true);
        y5a y5aVar = this.g2[0];
        if (y5aVar != null) {
            f99Var.n = null;
            y5aVar.dismiss();
        }
    }
}
