// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class qdc extends zdc {
    public final /* synthetic */ oo1 P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qdc(Activity activity, String str, String str2, TLRPC.InputPeer inputPeer, int i, TL_iv.RichMessage richMessage, oo1 oo1Var) {
        super(activity, str, str2, null, inputPeer, i, false, richMessage);
        this.P1 = oo1Var;
    }

    @Override // zdc, vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        this.P1.run();
    }
}
