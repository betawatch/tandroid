// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class moc extends voc {
    public final /* synthetic */ hq1 S1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public moc(Activity activity, String str, String str2, TLRPC.InputPeer inputPeer, int i, TL_iv.RichMessage richMessage, hq1 hq1Var) {
        super(activity, str, str2, null, inputPeer, i, false, richMessage);
        this.S1 = hq1Var;
    }

    @Override // voc, i01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        super.dismiss();
        this.S1.run();
    }
}
