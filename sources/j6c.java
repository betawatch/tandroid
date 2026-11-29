// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class j6c extends s6c {
    public final /* synthetic */ go1 T1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j6c(Activity activity, String str, String str2, TLRPC.InputPeer inputPeer, int i, TL_iv.RichMessage richMessage, go1 go1Var) {
        super(activity, str, str2, null, inputPeer, i, false, richMessage);
        this.T1 = go1Var;
    }

    @Override // s6c, my0, android.app.Dialog, android.content.DialogInterface, bh0
    public final void dismiss() {
        super.dismiss();
        this.T1.run();
    }
}
