// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class tra extends d01 {
    public TLRPC.TL_authorization k1;
    public SessionsActivity l1;
    public tj9 m1;

    public final void A0() {
        hrc hrcVar = new hrc();
        TLRPC.TL_authorization tL_authorization = this.k1;
        hrcVar.encrypted_requests_disabled = tL_authorization.encrypted_requests_disabled;
        hrcVar.call_requests_disabled = tL_authorization.call_requests_disabled;
        hrcVar.flags = 3;
        hrcVar.hash = tL_authorization.hash;
        ConnectionsManager.getInstance(this.a).sendRequest(hrcVar, new cj2((byte) 0));
    }

    @Override // d01, android.app.Dialog
    public final void show() {
        super.show();
        this.m1.d();
    }

    public final void z0(String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        alertDialog$Builder.e(new CharSequence[]{qo6.M0(2131751690, null)}, new ij((Object) this, (Object) str, (byte) 11));
        alertDialog$Builder.o();
    }
}
