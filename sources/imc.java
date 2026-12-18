// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class imc extends rmc {
    public final /* synthetic */ jp1 S1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public imc(Activity activity, String str, String str2, TLRPC.InputPeer inputPeer, int i, TL_iv.RichMessage richMessage, jp1 jp1Var) {
        super(activity, str, str2, null, inputPeer, i, false, richMessage);
        this.S1 = jp1Var;
    }

    @Override // rmc, jz0, android.app.Dialog, android.content.DialogInterface, uh0
    public final void dismiss() {
        super.dismiss();
        this.S1.run();
    }
}
