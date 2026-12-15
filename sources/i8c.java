// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class i8c extends paa {
    public boolean f2;
    public final /* synthetic */ j8c g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i8c(j8c j8cVar, j8c j8cVar2, Activity activity) {
        super(j8cVar2, activity, false, null, 3, null);
        this.g2 = j8cVar;
        this.f2 = true;
    }

    @Override // paa
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        j8c j8cVar = this.g2;
        i = ((e) j8cVar).currentAccount;
        boolean z = false;
        if (!TextUtils.isEmpty(ilc.h(i).f0)) {
            sy6 mediaDataController = j8cVar.getMediaDataController();
            i2 = ((e) j8cVar).currentAccount;
            TLRPC.TL_messages_stickerSet o0 = mediaDataController.o0(ilc.h(i2).f0);
            if ((o0 == null ? 0L : o0.set.id) == sy6.r0(document)) {
                z = true;
            }
        }
        j8cVar.h0(l, z);
    }

    @Override // paa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f2) {
            this.f2 = false;
            this.g2.f.r(null);
        }
    }
}
