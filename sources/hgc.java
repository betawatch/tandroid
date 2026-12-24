// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class hgc extends qgc {
    public final /* synthetic */ ko1 P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hgc(Activity activity, String str, String str2, TLRPC.InputPeer inputPeer, int i, TL_iv.RichMessage richMessage, ko1 ko1Var) {
        super(activity, str, str2, null, inputPeer, i, false, richMessage);
        this.P1 = ko1Var;
    }

    @Override // qgc, ry0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        this.P1.run();
    }
}
