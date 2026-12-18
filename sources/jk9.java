// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jk9 extends iia {
    public final /* synthetic */ lk9 i2;
    public final /* synthetic */ zha[] j2;
    public final /* synthetic */ mk9 k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jk9(mk9 mk9Var, mk9 mk9Var2, Activity activity, Integer num, lk9 lk9Var, zha[] zhaVarArr) {
        super(mk9Var2, activity, false, num, 2, null);
        this.k2 = mk9Var;
        this.i2 = lk9Var;
        this.j2 = zhaVarArr;
    }

    @Override // iia
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        if (l != null) {
            mk9 mk9Var = this.k2;
            i = ((e) mk9Var).currentAccount;
            l47.d0(i).d2("animated_" + l);
            this.i2.a(true);
            zha zhaVar = this.j2[0];
            if (zhaVar != null) {
                mk9Var.n = null;
                zhaVar.dismiss();
            }
        }
    }

    @Override // iia
    public final void p(rha rhaVar, vk9 vk9Var) {
        int i;
        mk9 mk9Var = this.k2;
        i = ((e) mk9Var).currentAccount;
        l47.d0(i).d2(vk9Var.f);
        this.i2.a(true);
        zha zhaVar = this.j2[0];
        if (zhaVar != null) {
            mk9Var.n = null;
            zhaVar.dismiss();
        }
    }
}
