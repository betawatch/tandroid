// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class dl9 extends xia {
    public final /* synthetic */ fl9 i2;
    public final /* synthetic */ oia[] j2;
    public final /* synthetic */ gl9 k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dl9(gl9 gl9Var, gl9 gl9Var2, Activity activity, Integer num, fl9 fl9Var, oia[] oiaVarArr) {
        super(gl9Var2, activity, false, num, 2, null);
        this.k2 = gl9Var;
        this.i2 = fl9Var;
        this.j2 = oiaVarArr;
    }

    @Override // xia
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        if (l != null) {
            gl9 gl9Var = this.k2;
            i = ((e) gl9Var).currentAccount;
            i57.e0(i).e2("animated_" + l);
            this.i2.a(true);
            oia oiaVar = this.j2[0];
            if (oiaVar != null) {
                gl9Var.n = null;
                oiaVar.dismiss();
            }
        }
    }

    @Override // xia
    public final void p(gia giaVar, pl9 pl9Var) {
        int i;
        gl9 gl9Var = this.k2;
        i = ((e) gl9Var).currentAccount;
        i57.e0(i).e2(pl9Var.f);
        this.i2.a(true);
        oia oiaVar = this.j2[0];
        if (oiaVar != null) {
            gl9Var.n = null;
            oiaVar.dismiss();
        }
    }
}
