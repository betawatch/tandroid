// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_changeAuthorizationSettings;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class bsa extends i01 {
    public TLRPC.TL_authorization k1;
    public SessionsActivity l1;
    public yj9 m1;

    public final void A0() {
        TLMethod_account_changeAuthorizationSettings tLMethod_account_changeAuthorizationSettings = new TLMethod_account_changeAuthorizationSettings();
        TLRPC.TL_authorization tL_authorization = this.k1;
        tLMethod_account_changeAuthorizationSettings.encrypted_requests_disabled = tL_authorization.encrypted_requests_disabled;
        tLMethod_account_changeAuthorizationSettings.call_requests_disabled = tL_authorization.call_requests_disabled;
        tLMethod_account_changeAuthorizationSettings.flags = 3;
        tLMethod_account_changeAuthorizationSettings.hash = tL_authorization.hash;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_account_changeAuthorizationSettings, new lj2((byte) 0));
    }

    @Override // i01, android.app.Dialog
    public final void show() {
        super.show();
        this.m1.d();
    }

    public final void z0(String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        alertDialog$Builder.e(new CharSequence[]{xo6.M0(2131751690, null)}, new jj((Object) this, (Object) str, (byte) 11));
        alertDialog$Builder.o();
    }
}
