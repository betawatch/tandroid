// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class g8c extends naa {
    public boolean f2;
    public final /* synthetic */ h8c g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g8c(h8c h8cVar, h8c h8cVar2, Activity activity) {
        super(h8cVar2, activity, false, null, 3, null);
        this.g2 = h8cVar;
        this.f2 = true;
    }

    @Override // naa
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        h8c h8cVar = this.g2;
        i = ((e) h8cVar).currentAccount;
        boolean z = false;
        if (!TextUtils.isEmpty(glc.h(i).f0)) {
            qy6 mediaDataController = h8cVar.getMediaDataController();
            i2 = ((e) h8cVar).currentAccount;
            TLRPC.TL_messages_stickerSet o0 = mediaDataController.o0(glc.h(i2).f0);
            if ((o0 == null ? 0L : o0.set.id) == qy6.r0(document)) {
                z = true;
            }
        }
        h8cVar.h0(l, z);
    }

    @Override // naa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f2) {
            this.f2 = false;
            this.g2.f.r(null);
        }
    }
}
