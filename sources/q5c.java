// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class q5c extends r8a {
    public boolean f2;
    public final /* synthetic */ r5c g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q5c(r5c r5cVar, r5c r5cVar2, Activity activity) {
        super(r5cVar2, activity, false, null, 3, null);
        this.g2 = r5cVar;
        this.f2 = true;
    }

    @Override // r8a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        r5c r5cVar = this.g2;
        i = ((e) r5cVar).currentAccount;
        boolean z = false;
        if (!TextUtils.isEmpty(uic.h(i).f0)) {
            yw6 mediaDataController = r5cVar.getMediaDataController();
            i2 = ((e) r5cVar).currentAccount;
            TLRPC.TL_messages_stickerSet o0 = mediaDataController.o0(uic.h(i2).f0);
            if ((o0 == null ? 0L : o0.set.id) == yw6.r0(document)) {
                z = true;
            }
        }
        r5cVar.g0(l, z);
    }

    @Override // r8a, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f2) {
            this.f2 = false;
            this.g2.f.r(null);
        }
    }
}
