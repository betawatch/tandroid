// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class iga implements kb1 {
    public TLObject a = null;
    public TLRPC.TL_error b = null;
    public final /* synthetic */ SessionsActivity c;

    public iga(SessionsActivity sessionsActivity) {
        this.c = sessionsActivity;
    }

    @Override // kb1
    public final boolean I(String str, db1 db1Var) {
        this.a = null;
        this.b = null;
        ol.e3(new hs9((Object) this, (Object) str, (Object) db1Var, (byte) 18), 750L);
        return true;
    }

    @Override // kb1
    public final String V() {
        return null;
    }

    @Override // kb1
    public final void w(String str) {
        TLObject tLObject = this.a;
        byte b = 0;
        if (!(tLObject instanceof TLRPC.TL_authorization)) {
            if (this.b != null) {
                ol.d3(new hga(this, b));
                return;
            }
            return;
        }
        TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) tLObject;
        boolean z = tL_authorization.password_pending;
        SessionsActivity sessionsActivity = this.c;
        if (z) {
            sessionsActivity.e.add(0, tL_authorization);
            sessionsActivity.V = 4;
            sessionsActivity.p0(false);
        } else {
            sessionsActivity.d.add(0, tL_authorization);
        }
        sessionsActivity.r0();
        sessionsActivity.a.f();
        sessionsActivity.r.m(0L, this.a, 11);
    }

    @Override // kb1
    public final void onDismiss() {
    }

    @Override // kb1
    public final void v0(gm7 gm7Var) {
    }
}
