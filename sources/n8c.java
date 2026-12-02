// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
