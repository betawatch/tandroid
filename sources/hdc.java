// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class hdc extends qdc {
    public final /* synthetic */ oo1 P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hdc(Activity activity, String str, String str2, TLRPC.InputPeer inputPeer, int i, TL_iv.RichMessage richMessage, oo1 oo1Var) {
        super(activity, str, str2, null, inputPeer, i, false, richMessage);
        this.P1 = oo1Var;
    }

    @Override // qdc, vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        this.P1.run();
    }
}
