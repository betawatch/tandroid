// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class abc extends jbc {
    public final /* synthetic */ no1 P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public abc(Activity activity, String str, String str2, TLRPC.InputPeer inputPeer, int i, TL_iv.RichMessage richMessage, no1 no1Var) {
        super(activity, str, str2, null, inputPeer, i, false, richMessage);
        this.P1 = no1Var;
    }

    @Override // jbc, qy0, android.app.Dialog, android.content.DialogInterface, dh0
    public final void dismiss() {
        super.dismiss();
        this.P1.run();
    }
}
