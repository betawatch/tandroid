// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class oe9 extends qba {
    public final /* synthetic */ qe9 i2;
    public final /* synthetic */ hba[] j2;
    public final /* synthetic */ re9 k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oe9(re9 re9Var, re9 re9Var2, Activity activity, Integer num, qe9 qe9Var, hba[] hbaVarArr) {
        super(re9Var2, activity, false, num, 2, null);
        this.k2 = re9Var;
        this.i2 = qe9Var;
        this.j2 = hbaVarArr;
    }

    @Override // qba
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        if (l != null) {
            re9 re9Var = this.k2;
            i = ((e) re9Var).currentAccount;
            zz6.e0(i).e2("animated_" + l);
            this.i2.a(true);
            hba hbaVar = this.j2[0];
            if (hbaVar != null) {
                re9Var.n = null;
                hbaVar.dismiss();
            }
        }
    }

    @Override // qba
    public final void p(aba abaVar, af9 af9Var) {
        int i;
        re9 re9Var = this.k2;
        i = ((e) re9Var).currentAccount;
        zz6.e0(i).e2(af9Var.f);
        this.i2.a(true);
        hba hbaVar = this.j2[0];
        if (hbaVar != null) {
            re9Var.n = null;
            hbaVar.dismiss();
        }
    }
}
