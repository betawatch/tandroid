// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ibb implements dkc, ekc {
    public final /* synthetic */ StickersActivity a;

    @Override // ekc
    public final Boolean e(rfc rfcVar, View view, Integer num, Float f, Float f2) {
        StickersActivity stickersActivity = this.a;
        boolean z = false;
        if (stickersActivity.x.isEmpty() && (rfcVar.H instanceof TLRPC.TL_messages_stickerSet)) {
            stickersActivity.r0((xab) view);
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // dkc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.l0((rfc) obj, (View) obj2);
    }
}
