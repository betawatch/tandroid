// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class obc extends xbc {
    public final /* synthetic */ po1 P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public obc(Activity activity, String str, String str2, TLRPC.InputPeer inputPeer, int i, TL_iv.RichMessage richMessage, po1 po1Var) {
        super(activity, str, str2, null, inputPeer, i, false, richMessage);
        this.P1 = po1Var;
    }

    @Override // xbc, vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        this.P1.run();
    }
}
