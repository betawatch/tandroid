// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class c3c extends i6a {
    public boolean f2;
    public final /* synthetic */ d3c g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3c(d3c d3cVar, d3c d3cVar2, Activity activity) {
        super(d3cVar2, activity, false, null, 3, null);
        this.g2 = d3cVar;
        this.f2 = true;
    }

    @Override // i6a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        d3c d3cVar = this.g2;
        i = ((e) d3cVar).currentAccount;
        boolean z = false;
        if (!TextUtils.isEmpty(dgc.h(i).f0)) {
            nv6 mediaDataController = d3cVar.getMediaDataController();
            i2 = ((e) d3cVar).currentAccount;
            TLRPC.TL_messages_stickerSet o0 = mediaDataController.o0(dgc.h(i2).f0);
            if ((o0 == null ? 0L : o0.set.id) == nv6.r0(document)) {
                z = true;
            }
        }
        d3cVar.g0(l, z);
    }

    @Override // i6a, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f2) {
            this.f2 = false;
            this.g2.f.r(null);
        }
    }
}
