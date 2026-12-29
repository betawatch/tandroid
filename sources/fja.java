// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fja extends dz0 {
    public isb k1;
    public SessionsActivity l1;
    public lc9 m1;

    public final void A0() {
        mmd mmdVar = new mmd();
        isb isbVar = this.k1;
        mmdVar.encrypted_requests_disabled = isbVar.encrypted_requests_disabled;
        mmdVar.call_requests_disabled = isbVar.call_requests_disabled;
        mmdVar.flags = 3;
        mmdVar.hash = isbVar.hash;
        ConnectionsManager.getInstance(this.a).sendRequest(mmdVar, new bg1((byte) 2));
    }

    @Override // dz0, android.app.Dialog
    public final void show() {
        super.show();
        this.m1.d();
    }

    public final void z0(String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        alertDialog$Builder.e(new CharSequence[]{fj6.M0(2131751690, null)}, new zi((Object) this, (Object) str, (byte) 11));
        alertDialog$Builder.o();
    }
}
