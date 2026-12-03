// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class fc0 extends y6a {
    public boolean f2;
    public final /* synthetic */ mc0 g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fc0(mc0 mc0Var, mc0 mc0Var2, Activity activity, int i) {
        super(mc0Var2, activity, false, null, 4, true, null, 16, i);
        this.g2 = mc0Var;
        this.f2 = true;
    }

    @Override // y6a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        TLRPC.TL_emojiList tL_emojiList;
        boolean z;
        int i2;
        boolean z2 = this.S;
        mc0 mc0Var = this.g2;
        if (z2) {
            i2 = ((e) mc0Var).currentAccount;
            tL_emojiList = iw6.d0(i2).M1;
        } else {
            i = ((e) mc0Var).currentAccount;
            tL_emojiList = iw6.d0(i).N1;
        }
        if (tL_emojiList != null) {
            z = tL_emojiList.document_id.contains(Long.valueOf(document != null ? document.id : l != null ? l.longValue() : 0L));
        } else {
            z = false;
        }
        mc0Var.m0(z, l != null ? l.longValue() : 0L, document);
    }

    @Override // y6a, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f2) {
            this.f2 = false;
            this.g2.b.r(null);
        }
    }
}
