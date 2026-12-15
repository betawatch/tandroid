// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class qc0 extends maa {
    public boolean f2;
    public final /* synthetic */ xc0 g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qc0(xc0 xc0Var, xc0 xc0Var2, Activity activity, int i) {
        super(xc0Var2, activity, false, null, 4, true, null, 16, i);
        this.g2 = xc0Var;
        this.f2 = true;
    }

    @Override // maa
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        TLRPC.TL_emojiList tL_emojiList;
        boolean z;
        int i2;
        boolean z2 = this.S;
        xc0 xc0Var = this.g2;
        if (z2) {
            i2 = ((e) xc0Var).currentAccount;
            tL_emojiList = py6.d0(i2).M1;
        } else {
            i = ((e) xc0Var).currentAccount;
            tL_emojiList = py6.d0(i).N1;
        }
        if (tL_emojiList != null) {
            z = tL_emojiList.document_id.contains(Long.valueOf(document != null ? document.id : l != null ? l.longValue() : 0L));
        } else {
            z = false;
        }
        xc0Var.p0(z, l != null ? l.longValue() : 0L, document);
    }

    @Override // maa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f2) {
            this.f2 = false;
            this.g2.b.r(null);
        }
    }
}
