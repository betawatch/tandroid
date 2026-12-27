// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class lta implements id1 {
    public TLObject a = null;
    public TLRPC.TL_error b = null;
    public final /* synthetic */ SessionsActivity c;

    public lta(SessionsActivity sessionsActivity) {
        this.c = sessionsActivity;
    }

    @Override // id1
    public final boolean C(String str, bd1 bd1Var) {
        this.a = null;
        this.b = null;
        an.i3(new kta((Object) this, (Object) str, (Object) bd1Var, (byte) 0), 750L);
        return true;
    }

    @Override // id1
    public final String Y() {
        return null;
    }

    @Override // id1
    public final void t(String str) {
        TLObject tLObject = this.a;
        byte b = 0;
        if (!(tLObject instanceof TLRPC.TL_authorization)) {
            if (this.b != null) {
                an.h3(new jta(this, b));
                return;
            }
            return;
        }
        TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) tLObject;
        boolean z = tL_authorization.password_pending;
        SessionsActivity sessionsActivity = this.c;
        if (z) {
            sessionsActivity.e.add(0, tL_authorization);
            sessionsActivity.Y = 4;
            sessionsActivity.x0(false);
        } else {
            sessionsActivity.d.add(0, tL_authorization);
        }
        sessionsActivity.z0();
        sessionsActivity.a.f();
        sessionsActivity.r.m(0L, this.a, 11);
    }

    @Override // id1
    public final void onDismiss() {
    }

    @Override // id1
    public final void C0(xv7 xv7Var) {
    }
}
