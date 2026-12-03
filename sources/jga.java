// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class jga implements kb1 {
    public TLObject a = null;
    public TLRPC.TL_error b = null;
    public final /* synthetic */ SessionsActivity c;

    public jga(SessionsActivity sessionsActivity) {
        this.c = sessionsActivity;
    }

    @Override // kb1
    public final boolean I(String str, db1 db1Var) {
        this.a = null;
        this.b = null;
        ol.e3(new is9((Object) this, (Object) str, (Object) db1Var, (byte) 18), 750L);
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
                ol.d3(new iga(this, b));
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
    public final void v0(hm7 hm7Var) {
    }
}
