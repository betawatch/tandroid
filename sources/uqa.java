// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class uqa extends d01 {
    public TLRPC.TL_authorization k1;
    public SessionsActivity l1;
    public ti9 m1;

    public final void A0() {
        zpc zpcVar = new zpc();
        TLRPC.TL_authorization tL_authorization = this.k1;
        zpcVar.encrypted_requests_disabled = tL_authorization.encrypted_requests_disabled;
        zpcVar.call_requests_disabled = tL_authorization.call_requests_disabled;
        zpcVar.flags = 3;
        zpcVar.hash = tL_authorization.hash;
        ConnectionsManager.getInstance(this.a).sendRequest(zpcVar, new bj2((byte) 0));
    }

    @Override // d01, android.app.Dialog
    public final void show() {
        super.show();
        this.m1.d();
    }

    public final void z0(String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        alertDialog$Builder.e(new CharSequence[]{oo6.M0(2131751690, null)}, new ij((Object) this, (Object) str, (byte) 11));
        alertDialog$Builder.o();
    }
}
