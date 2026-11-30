// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class t1c extends f5a {
    public boolean f2;
    public final /* synthetic */ u1c g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1c(u1c u1cVar, u1c u1cVar2, Activity activity) {
        super(u1cVar2, activity, false, null, 3, null);
        this.g2 = u1cVar;
        this.f2 = true;
    }

    @Override // f5a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        u1c u1cVar = this.g2;
        i = ((e) u1cVar).currentAccount;
        boolean z = false;
        if (!TextUtils.isEmpty(wec.h(i).f0)) {
            qu6 mediaDataController = u1cVar.getMediaDataController();
            i2 = ((e) u1cVar).currentAccount;
            TLRPC.TL_messages_stickerSet o0 = mediaDataController.o0(wec.h(i2).f0);
            if ((o0 == null ? 0L : o0.set.id) == qu6.r0(document)) {
                z = true;
            }
        }
        u1cVar.f0(l, z);
    }

    @Override // f5a, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f2) {
            this.f2 = false;
            this.g2.f.r(null);
        }
    }
}
