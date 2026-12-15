// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class od9 extends paa {
    public final /* synthetic */ qd9 f2;
    public final /* synthetic */ eaa[] g2;
    public final /* synthetic */ rd9 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public od9(rd9 rd9Var, rd9 rd9Var2, Activity activity, Integer num, qd9 qd9Var, eaa[] eaaVarArr) {
        super(rd9Var2, activity, false, num, 2, null);
        this.h2 = rd9Var;
        this.f2 = qd9Var;
        this.g2 = eaaVarArr;
    }

    @Override // paa
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        if (l != null) {
            rd9 rd9Var = this.h2;
            i = ((e) rd9Var).currentAccount;
            sy6.d0(i).d2("animated_" + l);
            this.f2.a(true);
            eaa eaaVar = this.g2[0];
            if (eaaVar != null) {
                rd9Var.n = null;
                eaaVar.dismiss();
            }
        }
    }

    @Override // paa
    public final void q(x9a x9aVar, ae9 ae9Var) {
        int i;
        rd9 rd9Var = this.h2;
        i = ((e) rd9Var).currentAccount;
        sy6.d0(i).d2(ae9Var.f);
        this.f2.a(true);
        eaa eaaVar = this.g2[0];
        if (eaaVar != null) {
            rd9Var.n = null;
            eaaVar.dismiss();
        }
    }
}
