// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class sdc extends bec {
    public final /* synthetic */ oo1 P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sdc(Activity activity, String str, String str2, TLRPC.InputPeer inputPeer, int i, TL_iv.RichMessage richMessage, oo1 oo1Var) {
        super(activity, str, str2, null, inputPeer, i, false, richMessage);
        this.P1 = oo1Var;
    }

    @Override // bec, vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        this.P1.run();
    }
}
