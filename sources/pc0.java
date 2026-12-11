// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class pc0 extends e9a {
    public boolean f2;
    public final /* synthetic */ wc0 g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pc0(wc0 wc0Var, wc0 wc0Var2, Activity activity, int i) {
        super(wc0Var2, activity, false, null, 4, true, null, 16, i);
        this.g2 = wc0Var;
        this.f2 = true;
    }

    @Override // e9a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        TLRPC.TL_emojiList tL_emojiList;
        boolean z;
        int i2;
        boolean z2 = this.S;
        wc0 wc0Var = this.g2;
        if (z2) {
            i2 = ((e) wc0Var).currentAccount;
            tL_emojiList = rx6.d0(i2).M1;
        } else {
            i = ((e) wc0Var).currentAccount;
            tL_emojiList = rx6.d0(i).N1;
        }
        if (tL_emojiList != null) {
            z = tL_emojiList.document_id.contains(Long.valueOf(document != null ? document.id : l != null ? l.longValue() : 0L));
        } else {
            z = false;
        }
        wc0Var.p0(z, l != null ? l.longValue() : 0L, document);
    }

    @Override // e9a, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f2) {
            this.f2 = false;
            this.g2.b.r(null);
        }
    }
}
