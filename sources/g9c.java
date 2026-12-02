// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class g9c extends p9c {
    public final /* synthetic */ ho1 P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g9c(Activity activity, String str, String str2, TLRPC.InputPeer inputPeer, int i, TL_iv.RichMessage richMessage, ho1 ho1Var) {
        super(activity, str, str2, null, inputPeer, i, false, richMessage);
        this.P1 = ho1Var;
    }

    @Override // p9c, ky0, android.app.Dialog, android.content.DialogInterface, xg0
    public final void dismiss() {
        super.dismiss();
        this.P1.run();
    }
}
