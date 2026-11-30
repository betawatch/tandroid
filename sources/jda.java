// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class jda implements ma1 {
    public TLObject a = null;
    public TLRPC.TL_error b = null;
    public final /* synthetic */ SessionsActivity c;

    public jda(SessionsActivity sessionsActivity) {
        this.c = sessionsActivity;
    }

    @Override // ma1
    public final boolean B(String str, fa1 fa1Var) {
        this.a = null;
        this.b = null;
        gl.e3(new hp9((Object) this, (Object) str, (Object) fa1Var, (byte) 18), 750L);
        return true;
    }

    @Override // ma1
    public final String I() {
        return null;
    }

    @Override // ma1
    public final void q(String str) {
        TLObject tLObject = this.a;
        byte b = 0;
        if (!(tLObject instanceof TLRPC.TL_authorization)) {
            if (this.b != null) {
                gl.d3(new ida(this, b));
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
            sessionsActivity.n0(false);
        } else {
            sessionsActivity.d.add(0, tL_authorization);
        }
        sessionsActivity.p0();
        sessionsActivity.a.f();
        sessionsActivity.r.m(0L, this.a, 11);
    }

    @Override // ma1
    public final void onDismiss() {
    }

    @Override // ma1
    public final void p0(oj7 oj7Var) {
    }
}
