// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class g7c extends p7c {
    public final /* synthetic */ in1 T1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g7c(Activity activity, String str, String str2, TLRPC.InputPeer inputPeer, int i, TL_iv.RichMessage richMessage, in1 in1Var) {
        super(activity, str, str2, null, inputPeer, i, false, richMessage);
        this.T1 = in1Var;
    }

    @Override // p7c, nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        super.dismiss();
        this.T1.run();
    }
}
