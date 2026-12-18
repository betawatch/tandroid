// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class bd0 extends iia {
    public boolean i2;
    public final /* synthetic */ id0 j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd0(id0 id0Var, id0 id0Var2, Activity activity, int i) {
        super(id0Var2, activity, false, null, 4, true, null, 16, i);
        this.j2 = id0Var;
        this.i2 = true;
    }

    @Override // iia
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        TLRPC.TL_emojiList tL_emojiList;
        boolean z;
        int i2;
        boolean z2 = this.V;
        id0 id0Var = this.j2;
        if (z2) {
            i2 = ((e) id0Var).currentAccount;
            tL_emojiList = l47.d0(i2).P1;
        } else {
            i = ((e) id0Var).currentAccount;
            tL_emojiList = l47.d0(i).Q1;
        }
        if (tL_emojiList != null) {
            z = tL_emojiList.document_id.contains(Long.valueOf(document != null ? document.id : l != null ? l.longValue() : 0L));
        } else {
            z = false;
        }
        id0Var.v0(z, l != null ? l.longValue() : 0L, document);
    }

    @Override // iia, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.i2) {
            this.i2 = false;
            this.j2.b.q(null);
        }
    }
}
