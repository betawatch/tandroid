// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class m0e extends pia {
    public boolean i2;
    public final /* synthetic */ n0e j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0e(n0e n0eVar, n0e n0eVar2, Activity activity) {
        super(n0eVar2, activity, false, null, 3, null);
        this.j2 = n0eVar;
        this.i2 = true;
    }

    @Override // pia
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        n0e n0eVar = this.j2;
        i = ((e) n0eVar).currentAccount;
        boolean z = false;
        if (!TextUtils.isEmpty(aee.h(i).i0)) {
            c57 mediaDataController = n0eVar.getMediaDataController();
            i2 = ((e) n0eVar).currentAccount;
            TLRPC.TL_messages_stickerSet p0 = mediaDataController.p0(aee.h(i2).i0);
            if ((p0 == null ? 0L : p0.set.id) == c57.s0(document)) {
                z = true;
            }
        }
        n0eVar.o0(l, z);
    }

    @Override // pia, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.i2) {
            this.i2 = false;
            this.j2.f.q(null);
        }
    }
}
