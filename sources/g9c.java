// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
