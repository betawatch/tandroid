// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class e6c extends e9a {
    public boolean f2;
    public final /* synthetic */ f6c g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e6c(f6c f6cVar, f6c f6cVar2, Activity activity) {
        super(f6cVar2, activity, false, null, 3, null);
        this.g2 = f6cVar;
        this.f2 = true;
    }

    @Override // e9a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        f6c f6cVar = this.g2;
        i = ((e) f6cVar).currentAccount;
        boolean z = false;
        if (!TextUtils.isEmpty(djc.h(i).f0)) {
            rx6 mediaDataController = f6cVar.getMediaDataController();
            i2 = ((e) f6cVar).currentAccount;
            TLRPC.TL_messages_stickerSet o0 = mediaDataController.o0(djc.h(i2).f0);
            if ((o0 == null ? 0L : o0.set.id) == rx6.r0(document)) {
                z = true;
            }
        }
        f6cVar.h0(l, z);
    }

    @Override // e9a, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f2) {
            this.f2 = false;
            this.g2.f.r(null);
        }
    }
}
