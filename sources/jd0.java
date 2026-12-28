// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class jd0 extends v9a {
    public boolean i2;
    public final /* synthetic */ qd0 j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jd0(qd0 qd0Var, qd0 qd0Var2, Activity activity, int i) {
        super(qd0Var2, activity, false, null, 4, true, null, 16, i);
        this.j2 = qd0Var;
        this.i2 = true;
    }

    @Override // v9a
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        jzb jzbVar;
        boolean z;
        int i2;
        boolean z2 = this.V;
        qd0 qd0Var = this.j2;
        if (z2) {
            i2 = ((e) qd0Var).currentAccount;
            jzbVar = sy6.e0(i2).P1;
        } else {
            i = ((e) qd0Var).currentAccount;
            jzbVar = sy6.e0(i).Q1;
        }
        if (jzbVar != null) {
            z = jzbVar.document_id.contains(Long.valueOf(document != null ? document.id : l != null ? l.longValue() : 0L));
        } else {
            z = false;
        }
        qd0Var.w0(z, l != null ? l.longValue() : 0L, document);
    }

    @Override // v9a, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.i2) {
            this.i2 = false;
            this.j2.b.q(null);
        }
    }
}
