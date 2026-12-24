// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class jf9 extends jca {
    public final /* synthetic */ lf9 f2;
    public final /* synthetic */ zba[] g2;
    public final /* synthetic */ mf9 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jf9(mf9 mf9Var, mf9 mf9Var2, Activity activity, Integer num, lf9 lf9Var, zba[] zbaVarArr) {
        super(mf9Var2, activity, false, num, 2, null);
        this.h2 = mf9Var;
        this.f2 = lf9Var;
        this.g2 = zbaVarArr;
    }

    @Override // jca
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        if (l != null) {
            mf9 mf9Var = this.h2;
            i = ((e) mf9Var).currentAccount;
            uz6.e0(i).e2("animated_" + l);
            this.f2.a(true);
            zba zbaVar = this.g2[0];
            if (zbaVar != null) {
                mf9Var.n = null;
                zbaVar.dismiss();
            }
        }
    }

    @Override // jca
    public final void p(sba sbaVar, vf9 vf9Var) {
        int i;
        mf9 mf9Var = this.h2;
        i = ((e) mf9Var).currentAccount;
        uz6.e0(i).e2(vf9Var.f);
        this.f2.a(true);
        zba zbaVar = this.g2[0];
        if (zbaVar != null) {
            mf9Var.n = null;
            zbaVar.dismiss();
        }
    }
}
