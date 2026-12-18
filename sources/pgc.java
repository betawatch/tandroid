// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class pgc extends iia {
    public boolean i2;
    public final /* synthetic */ qgc j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pgc(qgc qgcVar, qgc qgcVar2, Activity activity) {
        super(qgcVar2, activity, false, null, 3, null);
        this.j2 = qgcVar;
        this.i2 = true;
    }

    @Override // iia
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        qgc qgcVar = this.j2;
        i = ((e) qgcVar).currentAccount;
        boolean z = false;
        if (!TextUtils.isEmpty(ztc.h(i).i0)) {
            l47 mediaDataController = qgcVar.getMediaDataController();
            i2 = ((e) qgcVar).currentAccount;
            TLRPC.TL_messages_stickerSet o0 = mediaDataController.o0(ztc.h(i2).i0);
            if ((o0 == null ? 0L : o0.set.id) == l47.r0(document)) {
                z = true;
            }
        }
        qgcVar.n0(l, z);
    }

    @Override // iia, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.i2) {
            this.i2 = false;
            this.j2.f.q(null);
        }
    }
}
