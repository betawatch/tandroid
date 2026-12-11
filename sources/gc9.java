// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class gc9 extends e9a {
    public final /* synthetic */ ic9 f2;
    public final /* synthetic */ u8a[] g2;
    public final /* synthetic */ jc9 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gc9(jc9 jc9Var, jc9 jc9Var2, Activity activity, Integer num, ic9 ic9Var, u8a[] u8aVarArr) {
        super(jc9Var2, activity, false, num, 2, null);
        this.h2 = jc9Var;
        this.f2 = ic9Var;
        this.g2 = u8aVarArr;
    }

    @Override // e9a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        if (l != null) {
            jc9 jc9Var = this.h2;
            i = ((e) jc9Var).currentAccount;
            rx6.d0(i).d2("animated_" + l);
            this.f2.a(true);
            u8a u8aVar = this.g2[0];
            if (u8aVar != null) {
                jc9Var.n = null;
                u8aVar.dismiss();
            }
        }
    }

    @Override // e9a
    public final void q(n8a n8aVar, sc9 sc9Var) {
        int i;
        jc9 jc9Var = this.h2;
        i = ((e) jc9Var).currentAccount;
        rx6.d0(i).d2(sc9Var.f);
        this.f2.a(true);
        u8a u8aVar = this.g2[0];
        if (u8aVar != null) {
            jc9Var.n = null;
            u8aVar.dismiss();
        }
    }
}
