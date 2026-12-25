// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class be0 extends xia {
    public boolean i2;
    public final /* synthetic */ ie0 j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public be0(ie0 ie0Var, ie0 ie0Var2, Activity activity, int i) {
        super(ie0Var2, activity, false, null, 4, true, null, 16, i);
        this.j2 = ie0Var;
        this.i2 = true;
    }

    @Override // xia
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        TLRPC.TL_emojiList tL_emojiList;
        boolean z;
        int i2;
        boolean z2 = this.V;
        ie0 ie0Var = this.j2;
        if (z2) {
            i2 = ((e) ie0Var).currentAccount;
            tL_emojiList = i57.e0(i2).P1;
        } else {
            i = ((e) ie0Var).currentAccount;
            tL_emojiList = i57.e0(i).Q1;
        }
        if (tL_emojiList != null) {
            z = tL_emojiList.document_id.contains(Long.valueOf(document != null ? document.id : l != null ? l.longValue() : 0L));
        } else {
            z = false;
        }
        ie0Var.w0(z, l != null ? l.longValue() : 0L, document);
    }

    @Override // xia, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.i2) {
            this.i2 = false;
            this.j2.b.q(null);
        }
    }
}
