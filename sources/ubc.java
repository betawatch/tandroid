// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ubc extends dcc {
    public final /* synthetic */ so1 P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ubc(Activity activity, String str, String str2, TLRPC.InputPeer inputPeer, int i, TL_iv.RichMessage richMessage, so1 so1Var) {
        super(activity, str, str2, null, inputPeer, i, false, richMessage);
        this.P1 = so1Var;
    }

    @Override // dcc, vy0, android.app.Dialog, android.content.DialogInterface, ih0
    public final void dismiss() {
        super.dismiss();
        this.P1.run();
    }
}
