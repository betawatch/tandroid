// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class odc extends xdc {
    public final /* synthetic */ oo1 P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public odc(Activity activity, String str, String str2, TLRPC.InputPeer inputPeer, int i, TL_iv.RichMessage richMessage, oo1 oo1Var) {
        super(activity, str, str2, null, inputPeer, i, false, richMessage);
        this.P1 = oo1Var;
    }

    @Override // xdc, vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        this.P1.run();
    }
}
