// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class j5c extends g8a {
    public boolean f2;
    public final /* synthetic */ k5c g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j5c(k5c k5cVar, k5c k5cVar2, Activity activity) {
        super(k5cVar2, activity, false, null, 3, null);
        this.g2 = k5cVar;
        this.f2 = true;
    }

    @Override // g8a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        k5c k5cVar = this.g2;
        i = ((e) k5cVar).currentAccount;
        boolean z = false;
        if (!TextUtils.isEmpty(nic.h(i).f0)) {
            sw6 mediaDataController = k5cVar.getMediaDataController();
            i2 = ((e) k5cVar).currentAccount;
            TLRPC.TL_messages_stickerSet o0 = mediaDataController.o0(nic.h(i2).f0);
            if ((o0 == null ? 0L : o0.set.id) == sw6.r0(document)) {
                z = true;
            }
        }
        k5cVar.g0(l, z);
    }

    @Override // g8a, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f2) {
            this.f2 = false;
            this.g2.f.r(null);
        }
    }
}
