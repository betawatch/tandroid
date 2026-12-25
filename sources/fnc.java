// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class fnc extends onc {
    public final /* synthetic */ fq1 S1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fnc(Activity activity, String str, String str2, TLRPC.InputPeer inputPeer, int i, TL_iv.RichMessage richMessage, fq1 fq1Var) {
        super(activity, str, str2, null, inputPeer, i, false, richMessage);
        this.S1 = fq1Var;
    }

    @Override // onc, h01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        super.dismiss();
        this.S1.run();
    }
}
