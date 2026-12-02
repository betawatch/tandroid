// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class rb0 extends i6a {
    public boolean f2;
    public final /* synthetic */ yb0 g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rb0(yb0 yb0Var, yb0 yb0Var2, Activity activity, int i) {
        super(yb0Var2, activity, false, null, 4, true, null, 16, i);
        this.g2 = yb0Var;
        this.f2 = true;
    }

    @Override // i6a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        TLRPC.TL_emojiList tL_emojiList;
        boolean z;
        int i2;
        boolean z2 = this.S;
        yb0 yb0Var = this.g2;
        if (z2) {
            i2 = ((e) yb0Var).currentAccount;
            tL_emojiList = nv6.d0(i2).M1;
        } else {
            i = ((e) yb0Var).currentAccount;
            tL_emojiList = nv6.d0(i).N1;
        }
        if (tL_emojiList != null) {
            z = tL_emojiList.document_id.contains(Long.valueOf(document != null ? document.id : l != null ? l.longValue() : 0L));
        } else {
            z = false;
        }
        yb0Var.m0(z, l != null ? l.longValue() : 0L, document);
    }

    @Override // i6a, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f2) {
            this.f2 = false;
            this.g2.b.r(null);
        }
    }
}
