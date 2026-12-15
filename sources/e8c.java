// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class e8c extends maa {
    public boolean f2;
    public final /* synthetic */ f8c g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e8c(f8c f8cVar, f8c f8cVar2, Activity activity) {
        super(f8cVar2, activity, false, null, 3, null);
        this.g2 = f8cVar;
        this.f2 = true;
    }

    @Override // maa
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        f8c f8cVar = this.g2;
        i = ((e) f8cVar).currentAccount;
        boolean z = false;
        if (!TextUtils.isEmpty(dlc.h(i).f0)) {
            py6 mediaDataController = f8cVar.getMediaDataController();
            i2 = ((e) f8cVar).currentAccount;
            TLRPC.TL_messages_stickerSet o0 = mediaDataController.o0(dlc.h(i2).f0);
            if ((o0 == null ? 0L : o0.set.id) == py6.r0(document)) {
                z = true;
            }
        }
        f8cVar.h0(l, z);
    }

    @Override // maa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f2) {
            this.f2 = false;
            this.g2.f.r(null);
        }
    }
}
