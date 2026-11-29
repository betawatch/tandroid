// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class hc0 extends g4a {
    public boolean f2;
    public final /* synthetic */ oc0 g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hc0(oc0 oc0Var, oc0 oc0Var2, Activity activity, int i) {
        super(oc0Var2, activity, false, null, 4, true, null, 16, i);
        this.g2 = oc0Var;
        this.f2 = true;
    }

    @Override // g4a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        TLRPC.TL_emojiList tL_emojiList;
        boolean z;
        int i2;
        boolean z2 = this.S;
        oc0 oc0Var = this.g2;
        if (z2) {
            i2 = ((e) oc0Var).currentAccount;
            tL_emojiList = iu6.d0(i2).M1;
        } else {
            i = ((e) oc0Var).currentAccount;
            tL_emojiList = iu6.d0(i).N1;
        }
        if (tL_emojiList != null) {
            z = tL_emojiList.document_id.contains(Long.valueOf(document != null ? document.id : l != null ? l.longValue() : 0L));
        } else {
            z = false;
        }
        oc0Var.m0(z, l != null ? l.longValue() : 0L, document);
    }

    @Override // g4a, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f2) {
            this.f2 = false;
            this.g2.b.r(null);
        }
    }
}
