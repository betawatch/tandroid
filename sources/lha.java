// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class lha extends dz0 {
    public aqb k1;
    public SessionsActivity l1;
    public sa9 m1;

    public final void A0() {
        rjd rjdVar = new rjd();
        aqb aqbVar = this.k1;
        rjdVar.encrypted_requests_disabled = aqbVar.encrypted_requests_disabled;
        rjdVar.call_requests_disabled = aqbVar.call_requests_disabled;
        rjdVar.flags = 3;
        rjdVar.hash = aqbVar.hash;
        ConnectionsManager.getInstance(this.a).sendRequest(rjdVar, new ag1((byte) 2));
    }

    @Override // dz0, android.app.Dialog
    public final void show() {
        super.show();
        this.m1.d();
    }

    public final void z0(String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        alertDialog$Builder.e(new CharSequence[]{ki6.M0(2131751690, null)}, new zi((Object) this, (Object) str, (byte) 11));
        alertDialog$Builder.o();
    }
}
