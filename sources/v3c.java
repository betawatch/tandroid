// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class v3c extends y6a {
    public boolean f2;
    public final /* synthetic */ w3c g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v3c(w3c w3cVar, w3c w3cVar2, Activity activity) {
        super(w3cVar2, activity, false, null, 3, null);
        this.g2 = w3cVar;
        this.f2 = true;
    }

    @Override // y6a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        w3c w3cVar = this.g2;
        i = ((e) w3cVar).currentAccount;
        boolean z = false;
        if (!TextUtils.isEmpty(ygc.h(i).f0)) {
            hw6 mediaDataController = w3cVar.getMediaDataController();
            i2 = ((e) w3cVar).currentAccount;
            TLRPC.TL_messages_stickerSet o0 = mediaDataController.o0(ygc.h(i2).f0);
            if ((o0 == null ? 0L : o0.set.id) == hw6.r0(document)) {
                z = true;
            }
        }
        w3cVar.g0(l, z);
    }

    @Override // y6a, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f2) {
            this.f2 = false;
            this.g2.f.r(null);
        }
    }
}
