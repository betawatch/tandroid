// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class g9c extends p9c {
    public final /* synthetic */ no1 P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g9c(Activity activity, String str, String str2, TLRPC.InputPeer inputPeer, int i, TL_iv.RichMessage richMessage, no1 no1Var) {
        super(activity, str, str2, null, inputPeer, i, false, richMessage);
        this.P1 = no1Var;
    }

    @Override // p9c, ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        super.dismiss();
        this.P1.run();
    }
}
