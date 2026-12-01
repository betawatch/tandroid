// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class l8c extends u8c {
    public final /* synthetic */ un1 P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l8c(Activity activity, String str, String str2, TLRPC.InputPeer inputPeer, int i, TL_iv.RichMessage richMessage, un1 un1Var) {
        super(activity, str, str2, null, inputPeer, i, false, richMessage);
        this.P1 = un1Var;
    }

    @Override // u8c, yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public final void dismiss() {
        super.dismiss();
        this.P1.run();
    }
}
