// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class a3c extends h6a {
    public boolean f2;
    public final /* synthetic */ b3c g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3c(b3c b3cVar, b3c b3cVar2, Activity activity) {
        super(b3cVar2, activity, false, null, 3, null);
        this.g2 = b3cVar;
        this.f2 = true;
    }

    @Override // h6a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        b3c b3cVar = this.g2;
        i = ((e) b3cVar).currentAccount;
        boolean z = false;
        if (!TextUtils.isEmpty(bgc.h(i).f0)) {
            ov6 mediaDataController = b3cVar.getMediaDataController();
            i2 = ((e) b3cVar).currentAccount;
            TLRPC.TL_messages_stickerSet o0 = mediaDataController.o0(bgc.h(i2).f0);
            if ((o0 == null ? 0L : o0.set.id) == ov6.r0(document)) {
                z = true;
            }
        }
        b3cVar.f0(l, z);
    }

    @Override // h6a, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f2) {
            this.f2 = false;
            this.g2.f.r(null);
        }
    }
}
