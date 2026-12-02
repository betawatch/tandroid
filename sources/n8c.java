// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class n8c extends w8c {
    public final /* synthetic */ un1 P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n8c(Activity activity, String str, String str2, TLRPC.InputPeer inputPeer, int i, TL_iv.RichMessage richMessage, un1 un1Var) {
        super(activity, str, str2, null, inputPeer, i, false, richMessage);
        this.P1 = un1Var;
    }

    @Override // w8c, yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public final void dismiss() {
        super.dismiss();
        this.P1.run();
    }
}
