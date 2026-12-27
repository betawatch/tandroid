// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class f6e extends o6e {
    public final /* synthetic */ aq1 S1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f6e(Activity activity, String str, String str2, TLRPC.InputPeer inputPeer, int i, j6c j6cVar, aq1 aq1Var) {
        super(activity, str, str2, null, inputPeer, i, false, j6cVar);
        this.S1 = aq1Var;
    }

    @Override // o6e, d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        super.dismiss();
        this.S1.run();
    }
}
