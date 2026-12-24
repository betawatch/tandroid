// default package

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_resetAuthorization;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class pta extends UndoView {
    public final /* synthetic */ SessionsActivity n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pta(SessionsActivity sessionsActivity, Context context) {
        super(context);
        this.n0 = sessionsActivity;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void d(int i, boolean z) {
        int i2;
        if (!z && getCurrentInfoObject() != null) {
            TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) getCurrentInfoObject();
            TLMethod_account_resetAuthorization tLMethod_account_resetAuthorization = new TLMethod_account_resetAuthorization();
            tLMethod_account_resetAuthorization.hash = tL_authorization.hash;
            i2 = ((e) this.n0).currentAccount;
            ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_resetAuthorization, new al7(this, tL_authorization, (byte) 24));
        }
        super.d(i, z);
    }
}
