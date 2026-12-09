// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class tbc extends dcc {
    public final /* synthetic */ Runnable P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tbc(Activity activity, String str, String str2, CharSequence charSequence, TLRPC.InputPeer inputPeer, int i, boolean z, Runnable runnable) {
        super(activity, str, str2, charSequence, inputPeer, i, z, null);
        this.P1 = runnable;
    }

    @Override // dcc, vy0, android.app.Dialog, android.content.DialogInterface, ih0
    public final void dismiss() {
        super.dismiss();
        this.P1.run();
    }
}
