// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class lhc extends xia {
    public boolean i2;
    public final /* synthetic */ mhc j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lhc(mhc mhcVar, mhc mhcVar2, Activity activity) {
        super(mhcVar2, activity, false, null, 3, null);
        this.j2 = mhcVar;
        this.i2 = true;
    }

    @Override // xia
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        mhc mhcVar = this.j2;
        i = ((e) mhcVar).currentAccount;
        boolean z = false;
        if (!TextUtils.isEmpty(yuc.h(i).i0)) {
            i57 mediaDataController = mhcVar.getMediaDataController();
            i2 = ((e) mhcVar).currentAccount;
            TLRPC.TL_messages_stickerSet p0 = mediaDataController.p0(yuc.h(i2).i0);
            if ((p0 == null ? 0L : p0.set.id) == i57.s0(document)) {
                z = true;
            }
        }
        mhcVar.n0(l, z);
    }

    @Override // xia, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.i2) {
            this.i2 = false;
            this.j2.f.q(null);
        }
    }
}
