// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ld9 extends maa {
    public final /* synthetic */ nd9 f2;
    public final /* synthetic */ baa[] g2;
    public final /* synthetic */ od9 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld9(od9 od9Var, od9 od9Var2, Activity activity, Integer num, nd9 nd9Var, baa[] baaVarArr) {
        super(od9Var2, activity, false, num, 2, null);
        this.h2 = od9Var;
        this.f2 = nd9Var;
        this.g2 = baaVarArr;
    }

    @Override // maa
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        if (l != null) {
            od9 od9Var = this.h2;
            i = ((e) od9Var).currentAccount;
            py6.d0(i).d2("animated_" + l);
            this.f2.a(true);
            baa baaVar = this.g2[0];
            if (baaVar != null) {
                od9Var.n = null;
                baaVar.dismiss();
            }
        }
    }

    @Override // maa
    public final void q(u9a u9aVar, xd9 xd9Var) {
        int i;
        od9 od9Var = this.h2;
        i = ((e) od9Var).currentAccount;
        py6.d0(i).d2(xd9Var.f);
        this.f2.a(true);
        baa baaVar = this.g2[0];
        if (baaVar != null) {
            od9Var.n = null;
            baaVar.dismiss();
        }
    }
}
