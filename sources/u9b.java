// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u9b implements nic, oic {
    public final /* synthetic */ StickersActivity a;

    @Override // oic
    public final Boolean e(bec becVar, View view, Integer num, Float f, Float f2) {
        StickersActivity stickersActivity = this.a;
        boolean z = false;
        if (stickersActivity.x.isEmpty() && (becVar.H instanceof TLRPC.TL_messages_stickerSet)) {
            stickersActivity.r0((j9b) view);
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // nic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.l0((bec) obj, (View) obj2);
    }
}
