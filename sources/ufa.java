// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ufa implements ya1 {
    public TLObject a = null;
    public TLRPC.TL_error b = null;
    public final /* synthetic */ SessionsActivity c;

    public ufa(SessionsActivity sessionsActivity) {
        this.c = sessionsActivity;
    }

    @Override // ya1
    public final boolean I(String str, ra1 ra1Var) {
        this.a = null;
        this.b = null;
        gl.e3(new sr9((Object) this, (Object) str, (Object) ra1Var, (byte) 18), 750L);
        return true;
    }

    @Override // ya1
    public final String V() {
        return null;
    }

    @Override // ya1
    public final void v(String str) {
        TLObject tLObject = this.a;
        byte b = 0;
        if (!(tLObject instanceof TLRPC.TL_authorization)) {
            if (this.b != null) {
                gl.d3(new tfa(this, b));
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

    @Override // ya1
    public final void onDismiss() {
    }

    @Override // ya1
    public final void u0(rl7 rl7Var) {
    }
}
