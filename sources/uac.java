// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class uac extends dbc {
    public final /* synthetic */ ho1 P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uac(Activity activity, String str, String str2, TLRPC.InputPeer inputPeer, int i, TL_iv.RichMessage richMessage, ho1 ho1Var) {
        super(activity, str, str2, null, inputPeer, i, false, richMessage);
        this.P1 = ho1Var;
    }

    @Override // dbc, ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        super.dismiss();
        this.P1.run();
    }
}
