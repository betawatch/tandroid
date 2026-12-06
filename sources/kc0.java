// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class kc0 extends r8a {
    public boolean f2;
    public final /* synthetic */ rc0 g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc0(rc0 rc0Var, rc0 rc0Var2, Activity activity, int i) {
        super(rc0Var2, activity, false, null, 4, true, null, 16, i);
        this.g2 = rc0Var;
        this.f2 = true;
    }

    @Override // r8a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        TLRPC.TL_emojiList tL_emojiList;
        boolean z;
        int i2;
        boolean z2 = this.S;
        rc0 rc0Var = this.g2;
        if (z2) {
            i2 = ((e) rc0Var).currentAccount;
            tL_emojiList = yw6.d0(i2).M1;
        } else {
            i = ((e) rc0Var).currentAccount;
            tL_emojiList = yw6.d0(i).N1;
        }
        if (tL_emojiList != null) {
            z = tL_emojiList.document_id.contains(Long.valueOf(document != null ? document.id : l != null ? l.longValue() : 0L));
        } else {
            z = false;
        }
        rc0Var.m0(z, l != null ? l.longValue() : 0L, document);
    }

    @Override // r8a, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f2) {
            this.f2 = false;
            this.g2.b.r(null);
        }
    }
}
