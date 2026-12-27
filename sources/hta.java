// default package

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class hta extends UndoView {
    public final /* synthetic */ SessionsActivity n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hta(SessionsActivity sessionsActivity, Context context) {
        super(context);
        this.n0 = sessionsActivity;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void d(int i, boolean z) {
        int i2;
        if (!z && getCurrentInfoObject() != null) {
            TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) getCurrentInfoObject();
            ptc ptcVar = new ptc();
            ptcVar.hash = tL_authorization.hash;
            i2 = ((e) this.n0).currentAccount;
            ConnectionsManager.getInstance(i2).sendRequest(ptcVar, new pk7(this, tL_authorization, (byte) 24));
        }
        super.d(i, z);
    }
}
